package my.maven.project.approvazioni.transaction_manager;

import java.io.Serializable;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 */
public interface CommitRollbackCallback extends Serializable {

    public void commit(String txid) throws Exception;
    
    public void rollback(String txid) throws Exception;
	
}
