package my.maven.project.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

/**
 * 
 * @author andrea
 *
 */
@Configuration
//@PropertySource({ "classpath:persistence.properties" })
public class DataSourceConfiguration {
	
//  @Value("classpath:schema_user.sql")
//  private Resource schemaScript; // VALIDO SOLO PER JDBC E INMEMORY, NON PER JWT
//
//  @Value("classpath:data_user.sql")
//  private Resource dataScript; // VALIDO SOLO PER JDBC, NON PER INMEMORY, NON PER JWT
	
    @Autowired
    Environment env; 
    
    // NECESSARIO PER H2, DISABILITATO AUTOMATICAMENTE PER MYSQL: DataSourceInitializer       : Initialization disabled (not running DDL scripts)
    @Bean
    public DataSource dataSource() {
        final DriverManagerDataSource dataSource = new DriverManagerDataSource();
//        dataSource.setDriverClassName(env.getProperty("jdbc.driverClassName"));
//        dataSource.setUrl(env.getProperty("jdbc.url"));
//        dataSource.setUsername(env.getProperty("jdbc.user"));
//        dataSource.setPassword(env.getProperty("jdbc.pass"));
        dataSource.setDriverClassName(env.getProperty("spring.datasource.driver-class-name"));
        dataSource.setUrl(env.getProperty("spring.datasource.url"));
        dataSource.setUsername(env.getProperty("spring.datasource.username"));
        dataSource.setPassword(env.getProperty("spring.datasource.password"));        
        return dataSource;
    }

}
