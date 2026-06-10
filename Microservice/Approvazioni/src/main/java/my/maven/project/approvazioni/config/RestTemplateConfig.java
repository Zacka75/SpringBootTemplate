package my.maven.project.approvazioni.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestTemplate;

@Configuration
@Profile({ "!discovery" })
public class RestTemplateConfig  {
	
    @Bean
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }

}
