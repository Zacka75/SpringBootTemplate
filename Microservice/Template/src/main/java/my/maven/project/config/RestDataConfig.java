package my.maven.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.data.rest.webmvc.config.RepositoryRestMvcConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 15 Maggio 2020
 * @Modify DALLA VERSIONE 2.2.6 A 2.7.0 E' STATO AGGIUNTO CorsRegistry 
 * 
 *   @Override
 *   public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config) {
 *       config.setBasePath("/rest");
 *   }
 * 
 */
@Configuration
@Import(RepositoryRestMvcConfiguration.class)
public class RestDataConfig {

    @Bean
    public RepositoryRestConfigurer repositoryRestConfigurer(){
        return new RepositoryRestConfigurer() {
        	
            @Override
            public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
              config.setBasePath("/rest");
            }
            
        };
    }

}