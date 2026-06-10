package my.maven.project.approvazioni.transaction_manager;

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

	private static long minAgeOfTransactionInMSBeforeRelevantForRecovery = 30000L;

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

		log.debug("isSameRM " + xares);
		
        if(xares instanceof XAResourceImpl){
        	XAResourceImpl other = (XAResourceImpl) xares;
            if(this.jndiName.equals(other.jndiName)){
                return true;
            }
        }
        
        return false;

	}

	public <O> O executeInActiveTransaction(ExecuteCallback<O> c) throws Exception {
		return underlyingConnection.execute(c, recoveryStatePersistenceDirectory);
	}

	public static void configure(long minAgeOfTransactionInMSBeforeRelevantForRecovery, File recoveryStatePersistenceDirectory){
		XAResourceImpl.minAgeOfTransactionInMSBeforeRelevantForRecovery = minAgeOfTransactionInMSBeforeRelevantForRecovery;
		XAResourceImpl.recoveryStatePersistenceDirectory = recoveryStatePersistenceDirectory;
	}

	public String getJndiName() {
		return jndiName;
	}
	
}
