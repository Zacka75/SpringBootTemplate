package my.maven.project;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.hystrix.EnableHystrix;

import my.maven.project.transaction_manager.XAResourceProducerImpl;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2020
 * @Updated 15 Giugno 2023
 * 
 * 
 * @SpringCloudApplication  DEPRECATA IN SPRING BOOT 2.7.0
 * @EnableCircuitBreaker    DEPRECATA IN SPRING BOOT 2.7.0
 * 
 * @EnableEurekaClient -> @EnableDiscoveryClient
 * 
 * healthEndpointWebMvcHandlerMapping defined in class path resource [org/springframework/boot/actuate/autoconfigure/health/HealthEndpointWebExtensionConfiguration$MvcAdditionalHealthEndpointPathsConfiguration.class]
 *	   org.springframework.cloud.client.CommonsClientAutoConfiguration$ActuatorConfiguration (field private java.util.List org.springframework.cloud.client.CommonsClientAutoConfiguration$ActuatorConfiguration.hasFeatures)
 *	|  org.springframework.cloud.netflix.hystrix.stream.HystrixStreamAutoConfiguration (field private org.springframework.cloud.netflix.hystrix.stream.HystrixStreamProperties org.springframework.cloud.netflix.hystrix.stream.HystrixStreamAutoConfiguration.properties)
 *
 * @EntityScan( "my.maven.project.entity" )                 SPOSTATA NELLA PersistenceConfig DEI TEST, SPRING BOOT RUNTIME RISOLVE AUTOMATICAMENTE
 * @EnableJpaRepositories( "my.maven.project.repository" )  SPOSTATA NELLA PersistenceConfig DEI TEST, SPRING BOOT RUNTIME RISOLVE AUTOMATICAMENTE
 * 
 * 
 * ALTERNATIVA: public class TemplateApplication extends SpringBootServletInitializer
 * 
 * 
 * ADD ON DI SICUREZZA NEL main: Security.addProvider(new BouncyCastleProvider());
 *
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableHystrix
public class TemplateApplication implements CommandLineRunner {	

	public static void main(String[] args) {
		SpringApplication.run(TemplateApplication.class, args);
	}
	
    @Override
    public void run(String... arg0) throws Exception {

		Runtime.getRuntime().addShutdownHook(new Thread(){
    		@Override
    		public void run() {
    			XAResourceProducerImpl.unregisterMicroserviceResourceFactory("xa/modifyUserToApprovazioni");
    		}
    	});
        
    }

}
