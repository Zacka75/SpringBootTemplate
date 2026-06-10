package my.maven.project.config;

import org.springframework.beans.factory.config.CustomScopeConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.SimpleThreadScope;

import my.maven.project.service.UsersService;

/**
 * In order to test our implementation using the scoped proxy, we first configure a SimpleThreadScope. This will ensure that our unit tests accurately simulate runtime 
 * conditions of the code we are testing.
 * 
 * @author andrea
 *
 */
@Configuration
public class TestConfig {

//    @Bean
//    public CustomScopeConfigurer customScopeConfigurer() {
//        CustomScopeConfigurer configurer = new CustomScopeConfigurer();
//        configurer.addScope("session", new SimpleThreadScope());
//        return configurer;
//    }
    
    @Bean
    public UsersService usersService() {
        return new UsersService();
    }
    
}