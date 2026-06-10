package my.maven.project.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 15 Settembre 2023
 *
 */
@Configuration
public class AuthenticationManagerConfiguration {
	
	@Autowired
	DataSource dataSource;
	
    @Autowired
    BCryptPasswordEncoder passwordEncoder;
    
	@Autowired
    UserDetailsService userDetailsService;
    
//  @Bean
//  @Override
//  public AuthenticationManager authenticationManagerBean() throws Exception {
//      return super.authenticationManagerBean();
//  }
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
	}    
    
    /**
     * 
     * curl -X POST --user 'system:system' -d 'grant_type=password&username=user1&password=user1' http://localhost:8081/security-server/oauth/token
     * 
     * eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJhdWQiOlsicmVzb3VyY2UiXSwidXNlcl9uYW1lIjoidXNlcjEiLCJzY29wZSI6WyJXRUJBUFAiLCJyZWFkIiwid3JpdGUiXSwib3JnYW5pemF0aW9uIjoidXNlcjFKbWpJIiwiZXhwIjoxNjk1MjAwNTM4LCJhdXRob3JpdGllcyI6WyJST0xFX1VTRVIiXSwianRpIjoiNjMyMWQzYzQtMzg2Zi00M2NjLWE5YzctZTFhYzA4NTg2YjEwIiwiY2xpZW50X2lkIjoic3lzdGVtIn0.stdF6iqbwn7quvxLCeiOIZ8tbAKoxwD8p72KlrbZhCEMh0sGIJ6fAHdartPS380yYNPx4zdjE8-6HPEMTRtAi2bxUD-IKKfpsamzhSkhmHHf48MCuyeOuKrn1a2AnDyvnnIo71wyxn_3WcXN3UR9wt-2Qz0a6jRIVj-adVUiZ6da0mbUDNOL16m3AAjyXf9762r7wtXmyzztDqubDtyF1Og9LrURddXLnYpujwtvJ2fYaOfT9eqYSt6rvsSyh5LLit2766Oq1f9MMngt7ufnyLqcqZ2dLNLgnLrCgZna8XJPg1VR5cMopt-yTZX-pXar66UWv9Zt_7owVVM0J_ib7w
     * 
     * {
     *   "aud": [
     *     "resource"
     *   ],
     *   "user_name": "user1",
     *   "scope": [
     *     "read",
     *     "write"
     *   ],
     *   "organization": "user1JmjI",
     *   "exp": 1695200538,
     *   "authorities": [
     *     "ROLE_USER"
     *   ],
     *   "jti": "6321d3c4-386f-43cc-a9c7-e1ac08586b10",
     *   "client_id": "system"
     * }
     * 
     * IN CASO DI LOGIN FAILURE RESTITUISCE: {"error":"invalid_grant","error_description":"Bad credentials"}
     * 
     * @param auth
     * @throws Exception
     */
//	@Autowired
//	public void configure(AuthenticationManagerBuilder auth) throws Exception {	
//        
//		auth
//			.inMemoryAuthentication()
//				.withUser("user1").password(passwordEncoder.encode("user1")).roles("USER")
//			.and()
//				.withUser("admin").password(passwordEncoder.encode("admin")).roles("ADMIN")
//	        ;
//	
//    }	

	/**
	 * 
	 * curl -k -L -X POST --user 'fooClientIdPassword:secret' -d 'grant_type=password&username=andrea.zaccanti@linearsystem.it&password=user1' http://127.0.0.1:8081/security-server/oauth/token
	 * 
	 * eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyX25hbWUiOiJhbmRyZWEuemFjY2FudGlAbGluZWFyc3lzdGVtLml0Iiwic2NvcGUiOlsiZm9vIiwicmVhZCIsIndyaXRlIl0sIm9yZ2FuaXphdGlvbiI6ImFuZHJlYS56YWNjYW50aUBsaW5lYXJzeXN0ZW0uaXRSTUVVIiwiZXhwIjoxNjk1MjMzMTQ5LCJhdXRob3JpdGllcyI6WyJST0xFX1VTRVIiXSwianRpIjoiMTEyOTVlNGMtNTgyYi00YjRhLWE2NDgtM2UyZmZjZDMxY2JiIiwiY2xpZW50X2lkIjoiZm9vQ2xpZW50SWRQYXNzd29yZCJ9.DOdVSKxwNhQmEF19-j19SNs8i9YvoOhpaWE0G_dmQ2bKhJ_UkQLOYYzUq_Ecxxn3fDWVOqRZwNwCP45pjAGkclctOi4NFaJlDlsSFBRyqMfEr0PJYWeml7rWjK1z6wwLxzkC3Dhz0QJuZBuowzqE7z3sH73OHdSFdhIdIRRtlvcMcX-mlQvCxtIKGw4G3UAPy3kGzSZglzVRxl2WwZv5Ylr0fr9bKTF4Lim64LjhPa5aIihckY5b8fyPOI2c1pQEyPOtHCU1cDVc4qnKmX9ZMfUrWTUGfRG-wORAdABUlzZ6fGdBNvzZAc0d5AroVLiACTCBkSSzNoDBy71fDoC7ag
	 * 
	 * {
	 *   "user_name": "andrea.zaccanti@linearsystem.it",
	 *   "scope": [
	 *     "WEBAPP",
	 *     "read",
	 *     "write"
	 *   ],
	 *   "organization": "andrea.zaccanti@linearsystem.itRMEU",
	 *   "exp": 1695233149,
	 *   "authorities": [
	 *     "ROLE_USER"
	 *   ],
	 *   "jti": "11295e4c-582b-4b4a-a648-3e2ffcd31cbb",
	 *   "client_id": "system"
	 * }
	 * 
	 * IN CASO DI LOGIN FAILURE RESTITUISCE: {"error":"invalid_grant","error_description":"Bad credentials"}
	 * 
	 * @param auth
	 * @throws Exception
	 */
//	@Autowired
//	public void configure(AuthenticationManagerBuilder auth) throws Exception {	
//		
////        JdbcUserDetailsManagerConfigurer<AuthenticationManagerBuilder> cfg = 
//        auth
//        	.jdbcAuthentication()
//        		.dataSource(dataSource)
////        		.usersByUsernameQuery("select username,password,enabled from users where username = ?") // OPZIONALE DI DEFAULT -> ALMENO UNA QUERY SU GROUPS O AUTHORITIES DEVE ESSERE EFFETTUTA:
////        		.groupAuthoritiesByUsername("select g.id, g.group_name, ga.authority from groups1 g, group_members gm, group_authorities ga where gm.username = ? and g.id = ga.group_id and g.id = gm.group_id") // OPZIONALE
////        		.authoritiesByUsernameQuery("select a.id, a.authority from users u, authorities a where u.username = ? and u.username = a.username") // OPZIONALE
//        		.passwordEncoder( passwordEncoder );
//        
////        cfg.getUserDetailsService().setEnableGroups(true); // DEFAULT:false - CON true AGGIUNGE UNA QUERY ANCHE SU GROUPS, GROUP_MEMBERS, GROUP_AUTHORITIES -> select g.id, g.group_name, ga.authority from groups g, group_members gm, group_authorities ga where gm.username = ? and g.id = ga.group_id and g.id = gm.group_id
////        cfg.getUserDetailsService().setEnableAuthorities(false); // DEFAULT:true - CON false NON EFFETTA LA QUERY SU AUTHORITIES -> select username,authority from authorities where username = ?      
//
//    }
	
	// ALTERNATIVA OK
//  @Bean
//  public DaoAuthenticationProvider authenticationProvider() {
//      DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
//      authProvider.setUserDetailsService( userDetailsService );
//      authProvider.setPasswordEncoder( passwordEncoder );
//      return authProvider;
//  }
    
	/**
	 * curl -k -L -X POST --user 'system:system' -d 'grant_type=password&username=andrea.zaccanti@linearsystem.it&password=user1' http://127.0.0.1:8081/security-server/oauth/token
	 * 
	 * eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyX25hbWUiOiJhbmRyZWEuemFjY2FudGlAbGluZWFyc3lzdGVtLml0Iiwic2NvcGUiOlsiV0VCQVBQIiwicmVhZCIsIndyaXRlIl0sIm9yZ2FuaXphdGlvbiI6ImFuZHJlYS56YWNjYW50aUBsaW5lYXJzeXN0ZW0uaXR1cVVqIiwiZXhwIjoxNjk1MjM0NTcxLCJhdXRob3JpdGllcyI6WyJST0xFX1VTRVIiXSwianRpIjoiMTU5YWU4MjQtYzllNS00YTkyLThjOWItYzEzNDdmNGFmMWRmIiwiY2xpZW50X2lkIjoic3lzdGVtIn0.TQx65WSp9dkbvKcLmv4GY8xRliV_9Wg8sLzs2Sqp0jF9mEmOFxj6ddG1V3XCesMIZu78FXHdfd0Cmu2s76jO2wQSAw_z1bGqxe0cOToH5A4t8YvwN2QDAtABZuiJc6MzQq6Hn2stHLOboGOQZDO0p3-Jvwq8JobtMeFCbY2H3SkDfTkd10toJbfRaNTRI4j78X8cAt9uK22rtoSlVCnV9I3Fp13G2f767z6jbAsEvI-arAIeZT9EWLt3KU6-cOQ7IeMQdAPFi8fDh-G9W0Pwi6JyTSYvoZkOzOhqK-UUxg5WwGdOURXi06mmwRh6rLHrtPsC7PvolNNPTBHq1EbtuQ
	 * 
	 * {
	 *   "user_name": "andrea.zaccanti@linearsystem.it",
	 *   "scope": [
	 *     "WEBAPP",
	 *     "read",
	 *     "write"
	 *   ],
	 *   "organization": "andrea.zaccanti@linearsystem.itvxIH",
	 *   "exp": 1695233474,
	 *   "authorities": [
	 *     "ROLE_USER"
	 *   ],
	 *   "jti": "5684ef3c-1398-4bd6-b154-775e9ffa2c52",
	 *   "client_id": "system"
	 * }
	 * 
	 * @param auth
	 * @throws Exception
	 */
	@Autowired
	public void configure(AuthenticationManagerBuilder auth) throws Exception {	
		
		auth.userDetailsService( userDetailsService );

    }
	
}
