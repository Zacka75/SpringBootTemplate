package my.maven.project.approvazioni.transaction_manager;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 */
public interface ExecuteCallback<O> {

    public O execute(String txid) throws Exception;
    
}
