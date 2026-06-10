package my.maven.project.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestTemplate;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 * 
 *  import org.springframework.security.oauth2.provider.ClientDetailsService; // DEPRECATA IN SPRING BOOT 2.7.0
 *  import org.springframework.security.oauth2.provider.client.JdbcClientDetailsService; // DEPRECATA IN SPRING BOOT 2.7.0
 *  @Bean
 *  public ClientDetailsService clientDetailsService() {
 *   	return new JdbcClientDetailsService(datasource);
 *   }
 *
 */
@Configuration
@Profile({ "!SpringBootTest" })
public class RestTemplateTestConfig  {
	
	@Autowired
	DataSource datasource;
	
    @Bean
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }
    
    @Bean
    public TestRestTemplate testRestTemplate(){
        return new TestRestTemplate();
    }
    
}
