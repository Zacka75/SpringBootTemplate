package my.maven.project.transaction_manager;

import java.io.File;

import javax.transaction.xa.XAException;
import javax.transaction.xa.XAResource;

import lombok.extern.slf4j.Slf4j;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 *
 */
@Slf4j
public class XAResourceImpl extends XAResourceAbstract {

	private static final long serialVersionUID = 1L;

	private final XAConnectionCallbackImpl underlyingConnection;

	/** 
	 * how old do transactions have to be before we consider cleaning them up? 
	 * since recovery runs async, we need to be careful not to start recovering something thats still active!
	 * TODO could we ask BTM for the active transactions, and skip those ones? 
	 */
	private static long minAgeOfTransactionInMSBeforeRelevantForRecovery = 30000L;

	/** where should we store our information about transaction state? */
	private static File recoveryStatePersistenceDirectory = new File(".");

	private String jndiName;

	XAResourceImpl(String jndiName, final CommitRollbackCallback commitRollbackCallback) {
		this.jndiName = jndiName;
		this.underlyingConnection = new XAConnectionCallbackImpl() {
			private static final long serialVersionUID = 1L;
			@Override
			public void rollback(String txid) throws Exception {
				commitRollbackCallback.rollback(txid);
			}
			@Override
			public void commit(String txid) throws Exception {
				commitRollbackCallback.commit(txid);
			}
		};
	}

	@Override
	protected long getMinAgeOfTransactionBeforeRelevantForRecovery() {
		return minAgeOfTransactionInMSBeforeRelevantForRecovery;
	}
	
	@Override
	protected File getRecoveryStatePersistenceDirectory() {
		return recoveryStatePersistenceDirectory;
	}
	
	@Override
	protected XAConnectionCallback getUnderlyingConnection() {
		return underlyingConnection;
	}

	@Override
	public boolean isSameRM(XAResource xares) throws XAException {
//		log.log(Level.FINEST, "isSameRM " + xares);
		log.debug("isSameRM " + xares);
		
        if(xares instanceof XAResourceImpl){
        	XAResourceImpl other = (XAResourceImpl) xares;
            if(this.jndiName.equals(other.jndiName)){
                return true;
            }
        }
        return false;
		// TODO hmm not sure about this
	}

	/** 
	 * execute the given callback in the active transaction 
	 */
	public <O> O executeInActiveTransaction(ExecuteCallback<O> c) throws Exception {
		return underlyingConnection.execute(c, recoveryStatePersistenceDirectory);
	}

	/** 
	 * setup the location of where recovery state is stored, and how old it must be before recovery is attempted. 
	 * Defaults are the working directory and 30 seconds. 
	 */
	public static void configure(long minAgeOfTransactionInMSBeforeRelevantForRecovery, File recoveryStatePersistenceDirectory){
		XAResourceImpl.minAgeOfTransactionInMSBeforeRelevantForRecovery = minAgeOfTransactionInMSBeforeRelevantForRecovery;
		XAResourceImpl.recoveryStatePersistenceDirectory = recoveryStatePersistenceDirectory;
	}

	public String getJndiName() {
		return jndiName;
	}
	
}
