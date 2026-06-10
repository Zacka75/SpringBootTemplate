package my.maven.project.approvazioni.transaction_manager;

import java.io.File;
import java.io.Serializable;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 *
 */
abstract class XAConnectionCallbackImpl implements XAConnectionCallback, Serializable {

	private static final long serialVersionUID = 1L;

	private Boolean wasExecuteSuccessful = null;
    private String currentTxId = null;

    protected <O> O execute(ExecuteCallback<O> c, File recoveryStatePersistenceDirectory) throws Exception {
        if(currentTxId == null) throw new IllegalStateException("XID not yet set - was transaction started?");
        if(wasExecuteSuccessful != null) throw new IllegalStateException("not closed?");
        
        try{
            O o = c.execute(currentTxId);
            wasExecuteSuccessful = true;
            return o;
        }catch(Exception e) {
            wasExecuteSuccessful = false;
            throw e;
        }
    }

	@Override
	public boolean wasExecuteSuccessful() {
		return wasExecuteSuccessful;
	}

	@Override
	public void cleanup() {
		currentTxId = null;
		wasExecuteSuccessful = null;
	}

	@Override
	public void setCurrentTxId(String txid) {
		this.currentTxId = txid;
	}

	public String getCurrentTxId() {
		return currentTxId;
	}

	@Override
	public String[] getTransactionsInNeedOfRecovery() {
		throw new UnsupportedOperationException("should never be called, because the MicroserviceXAResource handles this internally");
	}

}
