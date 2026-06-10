package my.maven.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.security.oauth2.provider.token.DefaultTokenServices;
import org.springframework.security.oauth2.provider.token.TokenStore;
import org.springframework.security.oauth2.provider.token.store.JwtAccessTokenConverter;
import org.springframework.security.oauth2.provider.token.store.JwtTokenStore;

/**
 * curl -X POST --user 'system:system' -d 'grant_type=password&username=user1&password=user1' http://localhost:8081/security-server/oauth/token
 * curl -X POST --user 'system:system' -d "grant_type=password&username=user1&password=user1" http://localhost:8080/SecurityAPI/security-server/oauth/token
 * curl -X GET http://localhost:8081/security-server/tokens
 * 
 * @author andrea
 *
 */
@Configuration
public class JWTTokenStoreConfiguration {
    
    @Bean
    @Primary
    public DefaultTokenServices tokenServices() {
        final DefaultTokenServices defaultTokenServices = new DefaultTokenServices();
        defaultTokenServices.setTokenStore(tokenStore()); // OBBLIGATORIO
//        defaultTokenServices.setSupportRefreshToken(true); // OPZIONALE
        return defaultTokenServices;
    }
    
    
    // JDBC TOKEN STORE CONFIGURATION
	// NECESSARIO PER H2, COMMENTATO PER MYSQL ALTRIMENTI DA ERRORE DROPPANDO LE TABELLE IN FASE DI RICHIESTA TOKEN
//    @Bean
//    public DataSourceInitializer dataSourceInitializer(final DataSource dataSource) {
//        final DataSourceInitializer initializer = new DataSourceInitializer();
//        initializer.setDataSource(dataSource);
//        initializer.setDatabasePopulator(databasePopulator());
//        return initializer;
//    }
//
//    private DatabasePopulator databasePopulator() {
//        final ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
//        populator.addScript(schemaScript);
//        populator.addScript(dataScript);
//        return populator;
//    }

//    @Bean
//    @Qualifier("dataSourceOAuth2")
//    public DataSource dataSource() {
//        final DriverManagerDataSource dataSource = new DriverManagerDataSource();
//        dataSource.setDriverClassName(env.getProperty("jdbc.driverClassName"));
//        dataSource.setUrl(env.getProperty("jdbc.url"));
//        dataSource.setUsername(env.getProperty("jdbc.user"));
//        dataSource.setPassword(env.getProperty("jdbc.pass"));
//        return dataSource;
//    }
//
//    @Bean
//    public TokenStore tokenStore() {
//        return new JdbcTokenStore(dataSource());
//    }
    
    
    // JWT TOKEN STORE CONFIGURATION
    @Bean
    public TokenStore tokenStore() {
//        return new JdbcTokenStore(dataSource()); JdbcTokenStore(ds); // VALIDO PER JDBC E INMEMORY - implements token services that stores tokens in a database
        return new JwtTokenStore(jwtAccessTokenConverter()); // VALIDO PER JWT, ANCHE INMEMORY MA INIZIALMENTE DISABILITATO - NON ABILITA JWT
//        return new InMemoryTokenStore();
//        return new JwkTokenStore(); // DA STUDIARE IL COSTRUTTORE
//        return new RedisTokenStore(); // DA VEDERE LE DIPENDENZE E STUDIARE IL COSTRUTTORE
    }
    
    // VALIDO PER JWT, ANCHE INMEMORY MA INIZIALMENTE DISABILITATO
    @Bean
	public JwtAccessTokenConverter jwtAccessTokenConverter() {
    	
        final JwtAccessTokenConverter converter = new JwtAccessTokenConverter();
        
//        converter.setSigningKey("123");
        
		converter.setSigningKey(privateKey);
		converter.setVerifierKey(publicKey);
		
//		converter.setSigningKey(SecurityConfig.key("rsa"));
//		converter.setVerifierKey(SecurityConfig.key("rsa.pub"));
//		converter.afterPropertiesSet();
        
//        converter.setSigningKey( "private key" );
////        converter.setVerifierKey( "public key" );
////        Error creating bean with name 'accessTokenConverter' defined in class path resource [my/maven/project/config/OAuth2AuthorizationServerConfigJdbcJwt.class]: Invocation of 
////        init method failed; nested exception is java.lang.IllegalStateException: For MAC signing you do not need to specify the verifier key separately, and if you do it must 
////        match the signing key
        
        // IL TOKEN HA UNA LUNGHEZZA MAGGIORE ED E' PIU' SICURO
//        final KeyStoreKeyFactory keyStoreKeyFactory = new KeyStoreKeyFactory(new ClassPathResource("mytest.jks"), "mypass".toCharArray());
//        converter.setKeyPair(keyStoreKeyFactory.getKeyPair("mytest"));
        

//        private final SecurityProperties securityProperties;
//        private JwtAccessTokenConverter jwtAccessTokenConverter;
//        private final SecurityProperties securityProperties;
//        SecurityProperties.JwtProperties jwtProperties = securityProperties.getJwt();
//        KeyPair keyPair = keyPair(jwtProperties, keyStoreKeyFactory(jwtProperties));
//
//        jwtAccessTokenConverter = new JwtAccessTokenConverter();
//        jwtAccessTokenConverter.setKeyPair(keyPair);
		
        converter.setAccessTokenConverter(new CustomAccessTokenConverter());
        
        return converter;
        
    }
    
	private String publicKey = "-----BEGIN PUBLIC KEY-----\r\n"+
			"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAyjMsAVNpTLl69Kn7qQ5L\r\n"+
			"CiwbvBiASASHHvvoIMct/eXWcO+lVEnUjIDKSDtjr6Z1IBz/ZdN32ptvM93hxL48\r\n"+
			"QFiK+cr1QFLS/UjnqjrniCQYZJmbyXXbWi/8/AnrYERn6NdINx34nnpIEWvhvLX9\r\n"+
			"El+houbhNssBF61ktRzd0y4tL3msnW1EKK1cQ9SWWQzqvzcRntSRRiBaCWmixsHL\r\n"+
			"EleGNLg5KfmEM0YkOhWH5tuwPAnTi+FGNebnh0O58PA8kFTMymYyPIgZg9jLLsys\r\n"+
			"vwk0OVavoeLWQ47ZVIf/IIx3w9pj+CKbk7sGkBblY6iQpypAv8p83zUw0jPguC8y\r\n"+
			"TwIDAQAB\r\n"+
			"-----END PUBLIC KEY-----";

	private String privateKey = "-----BEGIN RSA PRIVATE KEY-----\r\n"+
			"MIIEpAIBAAKCAQEAyjMsAVNpTLl69Kn7qQ5LCiwbvBiASASHHvvoIMct/eXWcO+l\r\n"+
			"VEnUjIDKSDtjr6Z1IBz/ZdN32ptvM93hxL48QFiK+cr1QFLS/UjnqjrniCQYZJmb\r\n"+
			"yXXbWi/8/AnrYERn6NdINx34nnpIEWvhvLX9El+houbhNssBF61ktRzd0y4tL3ms\r\n"+
			"nW1EKK1cQ9SWWQzqvzcRntSRRiBaCWmixsHLEleGNLg5KfmEM0YkOhWH5tuwPAnT\r\n"+
			"i+FGNebnh0O58PA8kFTMymYyPIgZg9jLLsysvwk0OVavoeLWQ47ZVIf/IIx3w9pj\r\n"+
			"+CKbk7sGkBblY6iQpypAv8p83zUw0jPguC8yTwIDAQABAoIBACYwiA0wDeFZ3uk6\r\n"+
			"+bcyZeXj8tER55iykjq95Vfbhso/kML/4EANOcHXyVzfKrLQQ6rvDyXSTP7TAKvR\r\n"+
			"KoUYURTuJEGNnciqXANOs8KpIXXLK3hEsvHX+rgL/EI2NWiXQvDtSExwsrZr7hSs\r\n"+
			"RZR44vWHbmXwKXVJ3kj0jOLQMu1ho0rMqG0EUokL5y+8FS8aSuA3G0pChqGG/xIN\r\n"+
			"idfCFsDkTGXoAR+BGEA0P2jpn3eALfWUGuhIS2o9mUv4aBvbYPhip++dB/80h5bW\r\n"+
			"SthPRKstRIvGA6pfebmd1YCaJ5Ww9TX3dNS12d7qf4RgPOsWbzst9fy8hzxD/3uE\r\n"+
			"QDHd/6ECgYEA7iOxa6z1XPZRNrCaLh2E4Gqz8FKhZtc8P90ziI8VVD3X6+uJUWR3\r\n"+
			"p448edCRCkxJkbLV1IYefTr2SiYtGb4teH3fB5tAhHW1izyfGDZM5n+ObbHb8z/T\r\n"+
			"75/xpok01Oadg7upTd5t3T9n8dFT2Xt0o1Oe8eqzZyJ0G2vwY1mUCecCgYEA2V1v\r\n"+
			"a6Imwbv3yylaJ84C2YKsq2IAmdMU5iglJTwZ3FD7QOUIijeK4l4MHTa+L2c0UUtS\r\n"+
			"WNtBZ9jgaOXKD1ZNhifPusvasci23fU0Hx/Vax1Qge04+qs0/rCxsRGRShRdKzvC\r\n"+
			"LHmIGZptqz/niz0Nnh9xTrGhfQwlpNvdvbAMF1kCgYEAnd8txLth4mItTvtfC0lo\r\n"+
			"iLpUVfMBq0LvX0tO2a45rqJdHbsFSt827+68qukY7mHKt/t+BKlxVwYatud+KL3K\r\n"+
			"OUIA9HL5H5dFZmwm8I83Bev0SUaLEUT0RLydIBF/49CLBgUH5WabIPzi9Q4X72sH\r\n"+
			"1SsfiTNWAf52SKOTNtnw6WsCgYBq7ElY2uTRvBMCfw74MaC5OkyR6Z1+DZVkOi87\r\n"+
			"h7r442UU4RU4WGYbQEQZQsp/KvdTXgfd6czctpR9RTwGG1/7NC49JvYnKiK6QFop\r\n"+
			"TVGAZWUq5HR46ishde2Sup+Ln0TNdZHoqsfGQG7eJItTtO6z76efHEXh603BMN58\r\n"+
			"5tKr0QKBgQCKBGoLpZO9EwK2L887MaWNFIHJZWRsQpOs8++Y9MI345khJSW1Lir6\r\n"+
			"gK0ibkW9xW0Ut7K/nbeeryJDlouwTe+U+mfXAI/PAQfbbWYG9KXbH+NIIt8g2i6z\r\n"+
			"i4tmSFuYP5Sfcbx7QXcJ6jJhAviFT2qQtXtL8TXVmj6h34o4Auf7EQ==\r\n"+
			"-----END RSA PRIVATE KEY-----";
    
//	@Bean
//	public ApprovalStore approvalStore() {
//	    return new JdbcApprovalStore(/* oauthDdataSource() */dataSource);
//	}
	
//	@Bean
//	public AuthorizationCodeServices authorizationCodeServices() {
//		return new JdbcAuthorizationCodeServices(/* oauthDdataSource() */dataSource);
//	}
	
//    https://blog.marcosbarbero.com/centralized-authorization-jwt-spring-boot2/
//    private KeyPair keyPair(SecurityProperties.JwtProperties jwtProperties, KeyStoreKeyFactory keyStoreKeyFactory) {
//        return keyStoreKeyFactory.getKeyPair(jwtProperties.getKeyPairAlias(), jwtProperties.getKeyPairPassword().toCharArray());
//    }
//
//    private KeyStoreKeyFactory keyStoreKeyFactory(SecurityProperties.JwtProperties jwtProperties) {
//        return new KeyStoreKeyFactory(jwtProperties.getKeyStore(), jwtProperties.getKeyStorePassword().toCharArray());
//    }
    
}
