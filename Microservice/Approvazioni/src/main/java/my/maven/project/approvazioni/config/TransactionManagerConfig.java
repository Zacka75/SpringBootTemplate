package my.maven.project.approvazioni.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.jta.JtaTransactionManager;

import bitronix.tm.BitronixTransactionManager;
import bitronix.tm.TransactionManagerServices;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 */
@Configuration
@EnableTransactionManagement
public class TransactionManagerConfig {
	
	@Autowired
    Environment environment;
	
    @Value("${spring.application.name}")
    private String applicationName;
     
    @Bean
    @Qualifier("transactionManager")
    public JtaTransactionManager jtaTransactionManager() throws Throwable {
        JtaTransactionManager jta = new JtaTransactionManager();
        jta.setTransactionManager(bitronixManager());
        jta.setUserTransaction(bitronixManager());
        jta.setDefaultTimeout(300); // 5 min
        return jta;
        
    }
    
    @Bean(destroyMethod = "shutdown")
    public BitronixTransactionManager bitronixManager() {
    	bitronix.tm.Configuration conf = TransactionManagerServices.getConfiguration();
        conf.setServerId(applicationName);
        conf.setLogPart1Filename("/tmp/" + applicationName + "-part1.btm");
        conf.setLogPart2Filename("/tmp/" + applicationName + "-part2.btm");
        return TransactionManagerServices.getTransactionManager();
    } 
    
	@Bean
	public bitronix.tm.resource.jdbc.PoolingDataSource setupPoolingDataSource() {
	    bitronix.tm.resource.jdbc.PoolingDataSource pds = new bitronix.tm.resource.jdbc.PoolingDataSource();
	    pds.setUniqueName("jdbc/"+applicationName);
	    pds.setClassName("bitronix.tm.resource.jdbc.lrc.LrcXADataSource");
	    pds.setMaxPoolSize(50);
	    pds.setAllowLocalTransactions(true);
	    pds.getDriverProperties().put("user", this.environment.getProperty("spring.datasource.username"));
	    pds.getDriverProperties().put("password", this.environment.getProperty("spring.datasource.password"));
	    pds.getDriverProperties().put("url", this.environment.getProperty("spring.datasource.url"));
	    pds.getDriverProperties().put("driverClassName", this.environment.getProperty("spring.datasource.driver-class-name"));
	    pds.init();
	    return pds;
	}
	
}
