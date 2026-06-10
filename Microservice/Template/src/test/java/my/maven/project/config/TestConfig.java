package my.maven.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.fasterxml.jackson.databind.ObjectMapper;

import my.maven.project.converter.DateConverter;
import my.maven.project.facade.TemplateFacade;
import my.maven.project.service.FilesStorageService;
import my.maven.project.service.FilesStorageServiceImpl;
import my.maven.project.service.TemplateService;
import my.maven.project.utils.ListUtils;
import my.maven.project.utils.SecurityUtils;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2024
 * 
 * In order to test our implementation using the scoped proxy, we first configure a SimpleThreadScope. This will ensure that our unit tests accurately simulate runtime 
 * conditions of the code we are testing.
 * 
 *  @Bean
 *  public org.springframework.beans.factory.config.CustomScopeConfigurer customScopeConfigurer() {
 *      CustomScopeConfigurer configurer = new CustomScopeConfigurer();
 *      configurer.addScope("session", new org.springframework.context.support.SimpleThreadScope());
 *       return configurer;
 *   }
 *
 */
@Configuration
@Profile({ "!SpringBootTest" })
public class TestConfig {

    @Bean
    public TemplateService usersService() {
        return new TemplateService();
    }
    
    @Bean
    public TemplateFacade usersFacade() {
        return new TemplateFacade();
    }
    
    @Bean
    public SecurityUtils securityUtils() {
        return new SecurityUtils();
    }
    
    @Bean
    public DateConverter dateConverter() {
        return new DateConverter();
    }
    
    @Bean
    public ListUtils listUtils() {
        return new ListUtils();
    }
    
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
    
	@Bean
	public FilesStorageService filesStorageService() {
		return new FilesStorageServiceImpl( templateConfig() );
	}
	
	@Bean
	public FileUploadConfig templateConfig() {
		return new FileUploadConfig();
	}
    
}