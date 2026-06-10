package my.maven.project.transaction_manager;

import java.io.Serializable;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 * WARNING: the implementation of this class must be thread safe, as multiple threads will call it concurrently!
 * 
 */
public interface CommitRollbackCallback extends Serializable {

    /** 
     * The container will call this function to commit a transaction that was successful.
     * The implementation of this method should call the EIS in order to commit the transaction. 
     */
    public void commit(String txid) throws Exception;
    
    /** 
     * The container will call this function to rollback an unsuccessful transaction.
     * The implementation of this method should call the EIS in order to rollback the transaction.
     */
    public void rollback(String txid) throws Exception;
	
}
