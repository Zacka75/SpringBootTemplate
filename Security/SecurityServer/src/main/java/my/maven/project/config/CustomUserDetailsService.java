package my.maven.project.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import my.maven.project.service.UsersService;
 
/**
 * 
 * @author by Andrea Zaccanti
 * @Created 15 Settembre 2023
 *
 */
@Configuration
public class CustomUserDetailsService {
    
	@Autowired
	DataSource dataSource;
	
    @Autowired
    BCryptPasswordEncoder passwordEncoder;
	
	private UserDetailsService userDetailsService;
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//		
//		UserDetails user = User.withUsername("user1").password(passwordEncoder.encode("user1")).roles("USER").build();
//		
//		return new InMemoryUserDetailsManager(user);
//		
////		return new InMemoryUserDetailsManager(
////
////			User.builder()//.withDefaultPasswordEncoder()
////				.username("user1")
////				.password("{noop}user1")
//////				.passwordEncoder( passwordEncoder.encode("user1") )
////				.roles("USER")
//////				.authorities("USER")
////				.build()
////
////		);
//		
//	}
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//		if (userDetailsService == null) {
//			userDetailsService = new JdbcDaoImpl();
//			((JdbcDaoImpl) userDetailsService).setDataSource(dataSource);
//		}
//		return userDetailsService;
//	}
	
	@Bean
	public UserDetailsService userDetailsService() {
		if (userDetailsService == null) {
			userDetailsService = new UsersService();
		}
		return userDetailsService;
	}
	
}
