package my.maven.project.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * curl -X POST --user 'system:system' -d "grant_type=password&username=user1&password=user1" http://localhost:8081/security-server/oauth/token
 * 
 * curl -X POST --user 'system:system' -d 'grant_type=password&username=user1&password=user1' http://localhost:8081/security-server/oauth/token
 * 
 * @author by Andrea Zaccanti
 * @Created 15 Settembre 2023
 * 
 * https://www.toptal.com/spring/spring-security-tutorial
 * https://sultanov.dev/blog/custom-jwt-claims-in-spring-security-oauth/
 *
 */
@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(
		  prePostEnabled = true, // (1)
		  securedEnabled = true, // (2)
		  jsr250Enabled = true) // (3)
//@EnableGlobalMethodSecurity(prePostEnabled = true, /*jsr250Enabled = true,*/ securedEnabled = true) //<global-method-security pre-post-annotations="enabled" />
//public class WebSecurityConfiguration extends WebSecurityConfigurerAdapter /* DEPRECATA IN SPRING BOOT 2.7.0 */ {
public class WebSecurityConfiguration {

//    @Override
//    protected void configure(HttpSecurity http) throws Exception {
//    Found WebSecurityConfigurerAdapter as well as SecurityFilterChain. Please select just one. -> https://spring.io/blog/2022/02/21/spring-security-without-the-websecurityconfigureradapter#ldap-authentication
//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {   
	public WebSecurityCustomizer webSecurityCustomizer() {
//	return (web) -> web.ignoring().antMatchers("/**");
	      
//		http
		return (web) -> web.ignoring()
//			.requestMatchers()
//      		.antMatchers("/login", "/oauth/authorize")
//			.authorizeRequests()
//				.antMatchers("/login").permitAll()
				.antMatchers("/oauth/**")//.permitAll()
				
////				.antMatchers("/findById/**").permitAll()
//				.antMatchers("/api/user/me/**").permitAll()
//				.antMatchers("/users/extra/**").permitAll()
//				.antMatchers("/oauth/token/revoke/**").permitAll()
				.antMatchers("/oauth/token/revokeById/**")//.permitAll()
				.antMatchers("/tokens/**")//.permitAll()
				.antMatchers("/tokens/revokeRefreshToken/**")//.permitAll()
		    	
//				.antMatchers("/**").authenticated()
//			    .anyRequest().authenticated()
//		.and().formLogin().permitAll()
//			.and().csrf().disable() // tokens at position 4 of 11 in additional filter chain; firing Filter: 'CsrfFilter'
									// Invalid CSRF token found for http://localhost:8081/security-server/tokens
									// Not injecting HSTS header since it did not match the requestMatcher org.springframework.security.web.header.writers.HstsHeaderWriter$SecureRequestMatcher@3d5a8196
		        // Enable CORS and disable CSRF
//		        http = http.cors().and().csrf().disable();
			       // Set session management to stateless
//		        http = http
//		            .sessionManagement()
//		            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
//		            .and();
//				 .and()
//	              .oauth2ResourceServer()
//	                .jwt();
		;

//        http
//        	.antMatcher("/**").authorizeRequests()
//        	.antMatchers("/oauth/authorize**", "/login**", "/error**").permitAll();
		
//		return http.build();

    }
	
	// Used by Spring Security if CORS is enabled.
    @Bean
//    public CorsFilter corsFilter() {
    public FilterRegistrationBean<CorsFilter> corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.addAllowedOrigin("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        config.setMaxAge(3600L);
        source.registerCorsConfiguration("/**", config); // Global for all paths
        
//      return new CorsFilter(source)        

        FilterRegistrationBean<CorsFilter> bean = new FilterRegistrationBean<CorsFilter>(new CorsFilter(source));
        bean.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return bean;
    }
	
}
