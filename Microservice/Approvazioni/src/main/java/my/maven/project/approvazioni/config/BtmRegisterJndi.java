package my.maven.project.approvazioni.config;

import javax.naming.Context;
import javax.naming.NamingException;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import bitronix.tm.jndi.BitronixContext;

import my.maven.project.approvazioni.transaction_manager.XAResourceFactoryImpl;
import my.maven.project.approvazioni.transaction_manager.XAResourceProducerImpl;
import my.maven.project.approvazioni.transaction_manager.request.ConfermaCreateUserToTemplateCommitCallback;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 23 Febbraio 2023
 * 
 */
@Configuration
public class BtmRegisterJndi {
    
    @Bean
    public ConfermaCreateUserToTemplateCommitCallback confermaCreateUserToTemplateBean() {
        return new ConfermaCreateUserToTemplateCommitCallback();
    }
    
    @Bean(name="xa/confermaCreateUserToTemplate")
    public XAResourceProducerImpl confermaCreateUserToTemplate() throws NamingException {
    	
		XAResourceFactoryImpl msrFactory = new XAResourceFactoryImpl("xa/confermaCreateUserToTemplate", confermaCreateUserToTemplateBean());
        
        XAResourceProducerImpl.registerMicroserviceResourceFactory(msrFactory);
    	
        Context ctx = new BitronixContext();
        return (XAResourceProducerImpl) ctx.lookup("xa/confermaCreateUserToTemplate");
        
    }
	
}
