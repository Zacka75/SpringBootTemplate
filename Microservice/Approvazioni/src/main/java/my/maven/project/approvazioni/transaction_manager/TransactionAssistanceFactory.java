package my.maven.project.approvazioni.transaction_manager;

import javax.resource.ResourceException;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 */
public interface TransactionAssistanceFactory {

    public TransactionAssistant getTransactionAssistant() throws ResourceException;   
    
}
