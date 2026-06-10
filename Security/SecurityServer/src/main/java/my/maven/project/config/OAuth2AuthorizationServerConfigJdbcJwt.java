package my.maven.project.config;

import java.util.Arrays;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.config.annotation.builders.ClientDetailsServiceBuilder;
import org.springframework.security.oauth2.config.annotation.configurers.ClientDetailsServiceConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configuration.AuthorizationServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableAuthorizationServer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerEndpointsConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerSecurityConfigurer;
import org.springframework.security.oauth2.provider.error.OAuth2AccessDeniedHandler;
import org.springframework.security.oauth2.provider.token.TokenEnhancer;
import org.springframework.security.oauth2.provider.token.TokenEnhancerChain;
import org.springframework.security.oauth2.provider.token.TokenStore;
import org.springframework.security.oauth2.provider.token.store.JwtAccessTokenConverter;

/**
 * curl -X GET http://localhost:8081/security-server/tokens
 * 
 * @author by Andrea Zaccanti
 * @Created 15 Settembre 2023
 * 
 * https://www.baeldung.com/spring-security-oauth-jwt-legacy
 * https://docs.spring.io/spring-security-oauth2-boot/docs/2.2.0.M3/reference/html/boot-features-security-oauth2-authorization-server.html
 * https://docs.spring.io/spring-security-oauth2-boot/docs/current/reference/html5/
 *
 */
@Configuration
@EnableAuthorizationServer
public class OAuth2AuthorizationServerConfigJdbcJwt extends AuthorizationServerConfigurerAdapter /*implements AuthorizationServerConfigurer*/ {
	
    @Autowired
    BCryptPasswordEncoder passwordEncoder;

    @Autowired
    AuthenticationManager authenticationManager;
    
	@Autowired
	DataSource dataSource;
	
	@Autowired
	TokenEnhancer tokenEnhancer;
	
	@Autowired
	TokenStore tokenStore;
	
	@Autowired
	JwtAccessTokenConverter jwtAccessTokenConverter;
	
    @Autowired
    UserDetailsService userDetailsService;
//    private UsersService userDetailsService;
//private CustomUserDetailsService userDetailsService;
//
//    @Value("classpath:schema_oauth2.sql")
//    private Resource schemaScript;
//
//    @Value("classpath:data_oauth2.sql")
//    private Resource dataScript;
	
    @Override
    public void configure(final AuthorizationServerSecurityConfigurer oauthServer) throws Exception {
        oauthServer
        	.tokenKeyAccess("permitAll()")
        	.checkTokenAccess("isAuthenticated()")
//        	.passwordEncoder( passwordEncoder() ) //(NoOpPasswordEncoder.getInstance())
//        	.allowFormAuthenticationForClients() // DA PROVARE
        ;
    }
    
    /** 
     * 
     * curl -X POST --user 'system:system' -d 'grant_type=password&username=user1&password=user1' http://localhost:8081/security-server/oauth/token
     * curl -X POST --user 'system:system' -d "grant_type=password&username=user1&password=user1" http://localhost:8080/SecurityAPI/security-server/oauth/token
     * 
     * IN CASO DI LOGIN FAILURE RESTITUISCE: {"timestamp":"2023-09-18T08:52:56.988+00:00","status":401,"error":"Unauthorized","message":"Unauthorized","path":"/security-server/oauth/token"}
     * 
    */ 
//    @Override
//    public void configure(final ClientDetailsServiceConfigurer clients) throws Exception { // @formatter:off
//        clients
//        	.inMemory()
//		        .withClient("system")
//		        .secret(passwordEncoder.encode("system"))
//		        .authorizedGrantTypes("password", "authorization_code", "refresh_token", "client_credentials")
//		        .authorities("ROLE_ADMIN", "ROLE_USER", "ROLE_ANONYMOUS") // (Authorities.ROLE_ADMIN.name(), Authorities.ROLE_USER.name())
//		        .scopes("read", "write")
//		        .autoApprove(true)
//		        .accessTokenValiditySeconds(3600) // 1 hour //(10*60) //(expiration)
//		        .refreshTokenValiditySeconds(2592000) // 30 days
//		        .redirectUris("http://localhost:8089/","http://localhost:8080/login/oauth2/code/custom")
//		        .resourceIds("resource")  // .resourceIds()
//		    ;    
//        
//    } // @formatter:on

    @Override
    public void configure(final ClientDetailsServiceConfigurer clients) throws Exception { // @formatter:off  
        
		clients
    		.jdbc( dataSource )
    			.passwordEncoder( passwordEncoder );
        
    } // @formatter:on
    
    @Override
    public void configure(final AuthorizationServerEndpointsConfigurer endpoints) throws Exception {
    	
        final TokenEnhancerChain tokenEnhancerChain = new TokenEnhancerChain();
//        tokenEnhancerChain.setTokenEnhancers(Arrays.asList(tokenEnhancer())); // VALIDO PER JDBC E INMEMORY - ANCHE SENZA SI HA OAUTH2 TOKEN
		tokenEnhancerChain.setTokenEnhancers( Arrays.asList( tokenEnhancer/*()*/, jwtAccessTokenConverter/*()*/ ) ); // tokenEnhancer OPZIONALE - VALIDO SOLO PER JWT - ABILITA JWT
		
        endpoints
        	.tokenStore(tokenStore/*()*/) // OPZIONALE
//        	.accessTokenConverter(accessTokenConverter()) // VALIDO SOLO PER INMEMORY, INIZIALMENTE DISABILITATO - NON FUNZIONA PER ABILITARE JWT
        	.tokenEnhancer(tokenEnhancerChain) // ABILITA JWT
        	.authenticationManager(authenticationManager) // OBBLIGATORIO SENZA DA: unsupported_grant_type
//			.reuseRefreshTokens(false) // OPZIONALE
//          .approvalStore(approvalStore()) // OPZIONALE
//          .authorizationCodeServices(authorizationCodeServices()) // OPZIONALE
        	
//        endpoints.userDetailsService(userDetailsService)
        	.userDetailsService(userDetailsService)
        	
        ;
        
    }
        
    // OPZIONALE
//	@Bean
//	public OAuth2AccessDeniedHandler oauthAccessDeniedHandler() {
//	    return new OAuth2AccessDeniedHandler();
//	}
    
}
