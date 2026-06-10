package my.maven.project.config;

import java.sql.SQLException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;

import org.h2.tools.Server;
import org.h2.server.web.WebServlet;
import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2020
 * 
 * http://localhost:<port>/<context>/h2-console/
 * 
 */
@Configuration
public class DataSourceH2ConfigTest implements ServletContextInitializer {

	@Bean
	public ServletRegistrationBean h2servletRegistration() {
	    WebServlet webServlet = new WebServlet();
	    ServletRegistrationBean bean = new ServletRegistrationBean(webServlet);
	    bean.addUrlMappings("/h2-console/*");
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
	    ServletRegistration.Dynamic h2ConsoleServlet = servletContext.addServlet("H2Console", new org.h2.server.web.WebServlet());
	    h2ConsoleServlet.addMapping("/h2/*");
	    h2ConsoleServlet.setLoadOnStartup(1);
	}

}
