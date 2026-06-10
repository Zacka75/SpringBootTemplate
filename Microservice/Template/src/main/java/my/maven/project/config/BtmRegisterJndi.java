package my.maven.project.config;

import javax.naming.Context;
import javax.naming.NamingException;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import bitronix.tm.jndi.BitronixContext;
import my.maven.project.transaction_manager.XAResourceFactoryImpl;
import my.maven.project.transaction_manager.XAResourceProducerImpl;
import my.maven.project.transaction_manager.request.ModifyUserToApprovazioniCommitCallback;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 20 Febbraio 2023
 * 
 */
@Configuration
public class BtmRegisterJndi {
    
    @Bean
    public ModifyUserToApprovazioniCommitCallback modifyUserToApprovazioniBean() {
        return new ModifyUserToApprovazioniCommitCallback();
    }
    
    @Bean(name="xa/modifyUserToApprovazioni")
    public XAResourceProducerImpl modifyUserToApprovazioni() throws NamingException {
    	
		XAResourceFactoryImpl msrFactory = new XAResourceFactoryImpl("xa/modifyUserToApprovazioni", modifyUserToApprovazioniBean());
        
        XAResourceProducerImpl.registerMicroserviceResourceFactory(msrFactory);
    	
        Context ctx = new BitronixContext();
        XAResourceProducerImpl microserviceFactory = (XAResourceProducerImpl) ctx.lookup("xa/modifyUserToApprovazioni");
        return microserviceFactory;
        
    }
	
}
