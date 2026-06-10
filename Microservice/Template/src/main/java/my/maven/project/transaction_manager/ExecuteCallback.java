package my.maven.project.transaction_manager;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 * Client code should implement this interface in order to bind a resource into an XA transaction.
 */
public interface ExecuteCallback<O> {

    /** 
     * The container calls this method in order to call a business method on the EIS, within a global transaction. 
     */
    public O execute(String txid) throws Exception;
    
}
