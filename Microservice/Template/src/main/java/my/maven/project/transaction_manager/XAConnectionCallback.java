package my.maven.project.transaction_manager;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 */
import javax.resource.ResourceException;

public interface XAConnectionCallback extends CommitRollbackCallback {

	public void cleanup() throws ResourceException;

	public boolean wasExecuteSuccessful();

	/** 
	 * only needs to be implemented when recovery is not handled internally 
	 */
	public String[] getTransactionsInNeedOfRecovery();

	public void setCurrentTxId(String s);
	
	public String getCurrentTxId();

}
