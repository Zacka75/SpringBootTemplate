package my.maven.project.approvazioni.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import springfox.documentation.builders.PathSelectors;
//import springfox.documentation.builders.RequestHandlerSelectors;
//import springfox.documentation.service.ApiInfo;
//import springfox.documentation.service.Contact;
//import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spring.web.plugins.Docket;
//import springfox.documentation.swagger2.annotations.EnableSwagger2;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

/**
 * 
 * @author by Andrea Zaccanti
 * @created 23 Agosto 2022
 * 
 */
@Configuration
public class Swagger3Config {
	
    @Bean
    public OpenAPI openAPI() {
    	Contact contact = new Contact();
    	contact.email("------------------------------ Compilazione: Andrea Zaccanti ------------------------------ "
			        + "------------------------------ Ultima modifica: 25 Novembre 2022 -----------------------");
    	return new OpenAPI()
    			.info( new Info()
    					.title("Microservizio Approvazioni")
    					.description("Questo microservizio si occupera' di gestire le approvazioni di 2° livello")
    					.version("Versione 2.0.0")
    					.contact(contact)
    				);
    }

}