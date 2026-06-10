package my.maven.project.approvazioni;

import java.security.Security;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

import my.maven.project.approvazioni.transaction_manager.XAResourceProducerImpl;

@SpringBootApplication
@EntityScan("my.maven.project.approvazioni.entity")
@EnableJpaRepositories("my.maven.project.approvazioni.repository")
@EnableScheduling
public class ApprovazioniApplication implements CommandLineRunner {

    public static void main(String[] args) {
        Security.addProvider(new BouncyCastleProvider());
        SpringApplication.run(ApprovazioniApplication.class, args);
    }
    
    @Override
    public void run(String... arg0) throws Exception {

		Runtime.getRuntime().addShutdownHook(new Thread(){
    		@Override
    		public void run() {
    			XAResourceProducerImpl.unregisterMicroserviceResourceFactory("xa/confermaCreateUserToTemplate");
    		}
    	});
        
    }

}
