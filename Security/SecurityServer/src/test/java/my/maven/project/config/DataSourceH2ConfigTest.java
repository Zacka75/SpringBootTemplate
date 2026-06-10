package my.maven.project.config;

//import java.sql.SQLException;
//
//import javax.servlet.ServletContext;
//import javax.servlet.ServletException;
//import javax.servlet.ServletRegistration;
//import javax.sql.DataSource;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Profile;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
//import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;
//import org.springframework.jdbc.datasource.init.DataSourceInitializer;
//import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
//import org.springframework.web.WebApplicationInitializer;
//
///*************************************** H2 CONSOLE FOR SPRING 5 ****************************************/
//
///**
// * http://localhost:8080/02Spring5MvcRestExtLog/h2-console/
// * 
// * @author andrea
// *
// */
//@Configuration
//public class DataSourceH2ConfigTest implements WebApplicationInitializer {
//
//	@Override
//	public void onStartup(ServletContext servletContext) throws ServletException {
//        
////    log.info("Starting H2 console");
//        ServletRegistration.Dynamic h2ConsoleServlet = servletContext.addServlet("H2Console", new org.h2.server.web.WebServlet());
//        h2ConsoleServlet.addMapping("/h2-console/*");
//        h2ConsoleServlet.setLoadOnStartup(1);
//        
//	}
//
//	@Profile("test")
//    @Bean//(name = "dbDataSource", destroyMethod = "")
//	public DataSource dataSource() throws SQLException {
//		EmbeddedDatabaseBuilder builder = new EmbeddedDatabaseBuilder();
//		builder
////			.setName("schemaDB")
////			.setName("schemaDB;MODE=MySQL;DB_CLOSE_ON_EXIT=false")
////			.setName("jdbc:h2:mem:schemaDB;DB_CLOSE_DELAY=-1;MODE=MySQL")
////			.setName("jdbc:h2:mem:schemaDB;MODE=MySQL;DB_CLOSE_ON_EXIT=false")
//			.setName("jdbc:h2:mem:schemaDB")
//			.setType(EmbeddedDatabaseType.H2)
//			.addScript("classpath:sql/schema.sql")
//			.addScript("classpath:sql/data.sql")
////			.addDefaultScripts()
//			.continueOnError(false)
////			.generateUniqueName(true)
//			.ignoreFailedDrops(true)
//			;
//		return builder.build();
//    	
////        DriverManagerDataSource dataSource = new DriverManagerDataSource();
////        dataSource.setDriverClassName("org.h2.Driver");
////        dataSource.setUrl("jdbc:h2:mem:schemaDB;DB_CLOSE_DELAY=-1");
////        /*dataSource.setDriverClassName("org.hsqldb.jdbcDriver");
////        dataSource.setUrl("jdbc:hsqldb:mem:schemaDB");*/
////        dataSource.setUsername("sa");
////        dataSource.setPassword("");
////        return dataSource;
//	}
//    
//    @Bean
//    public DataSourceInitializer dataSourceInitializer() throws SQLException {
//    	ResourceDatabasePopulator resourceDatabasePopulator = new ResourceDatabasePopulator();
//    	resourceDatabasePopulator.setContinueOnError(true);
//    	resourceDatabasePopulator.addScript(new ClassPathResource("sql/data.sql"));
//    	resourceDatabasePopulator.setSqlScriptEncoding("utf-8");
////    	resourceDatabasePopulator.populate(dataSource().getConnection()); // ALTERNATIVA SENZA DataSourceInitializer
//    	
////    	DatabasePopulatorUtils.execute(resourceDatabasePopulator, dataSource()); // ALTERNATIVA
//
//    	DataSourceInitializer dataSourceInitializer = new DataSourceInitializer();
//    	dataSourceInitializer.setDataSource(dataSource());
//    	dataSourceInitializer.setDatabasePopulator(resourceDatabasePopulator);
//    	dataSourceInitializer.afterPropertiesSet();
//    	return dataSourceInitializer;
//    }
//
//}

/*************************************** H2 CONSOLE FOR SPRING BOOT ****************************************/

import java.sql.SQLException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;

import org.h2.tools.Server;
import org.h2.server.web.WebServlet;
import org.springframework.boot.web.servlet.ServletContextInitializer;
//import org.springframework.boot.context.embedded.ServletRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSourceH2ConfigTest implements ServletContextInitializer {

	@Bean
	public ServletRegistrationBean h2servletRegistration() {
	    WebServlet webServlet = new WebServlet();
	    ServletRegistrationBean bean = new ServletRegistrationBean(webServlet);
	    bean.addUrlMappings("/h2console/*");
	    return bean;
	}
	
	@Bean(initMethod = "start", destroyMethod = "stop")
	public Server inMemoryH2DatabaseaServer() throws SQLException {
	    return Server.createTcpServer("-tcp", "-tcpAllowOthers", "-tcpPort", "9090");
	}
	
	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {
		 initH2Console(servletContext);
	}
		
	private void initH2Console(ServletContext servletContext) {
	//    log.info("Starting H2 console");
	    ServletRegistration.Dynamic h2ConsoleServlet = servletContext.addServlet("H2Console", new org.h2.server.web.WebServlet());
	    h2ConsoleServlet.addMapping("/h2/*");
	    h2ConsoleServlet.setLoadOnStartup(1);
	}

}
