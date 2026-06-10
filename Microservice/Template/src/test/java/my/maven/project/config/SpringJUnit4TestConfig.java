package my.maven.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import my.maven.project.service.TemplateService;

/**
 * 
 * @author andrea
 *
 */
@Configuration
public class SpringJUnit4TestConfig {
    
    @Bean
    public TemplateService usersService() {
        return new TemplateService();
    }
    
}