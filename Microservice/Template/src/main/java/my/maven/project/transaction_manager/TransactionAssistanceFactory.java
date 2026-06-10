package my.maven.project.transaction_manager;

import javax.resource.ResourceException;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 * The resource injected into say a Servlet or EJB.  Used to bind a call to a resource, e.g. a microservice, into the active XA transaction.
 */
public interface TransactionAssistanceFactory {

    /**
     * Get transaction assistant from factory so that a callback can be bound into the transaction as well as recovery which is controlled
     * by the app server's transaction manager.
     * @exception ResourceException Thrown if an assistant can't be obtained
     */
    public TransactionAssistant getTransactionAssistant() throws ResourceException;   
    
}
