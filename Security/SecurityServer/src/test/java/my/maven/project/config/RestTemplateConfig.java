package my.maven.project.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.provider.ClientDetailsService;
import org.springframework.security.oauth2.provider.client.JdbcClientDetailsService;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig  {
	
	@Autowired
	DataSource datasource;
	
    @Bean
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }
    
    @Bean
    public ClientDetailsService clientDetailsService() {
    	return new JdbcClientDetailsService(datasource);
    }

}
