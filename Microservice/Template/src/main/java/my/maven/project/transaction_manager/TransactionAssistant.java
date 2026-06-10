package my.maven.project.transaction_manager;

/** 
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 * An interface capable of binding something into a transaction. (The factory creates these.) 
 */
public interface TransactionAssistant extends AutoCloseable {

    /** 
     * Submit some work (a function) to be bound into the currently active transaction. 
     */
    public <O> O executeInActiveTransaction(ExecuteCallback<O> tc) throws Exception;

    /** 
     * Call before completing the transaction in order to free up resources used by the app server. 
     */
    @Override
    public void close();
    
}