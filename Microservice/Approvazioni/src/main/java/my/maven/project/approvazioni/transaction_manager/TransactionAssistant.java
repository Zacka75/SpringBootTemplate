package my.maven.project.approvazioni.transaction_manager;

/** 
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 */
public interface TransactionAssistant extends AutoCloseable {

    public <O> O executeInActiveTransaction(ExecuteCallback<O> tc) throws Exception;

    @Override
    public void close();
    
}