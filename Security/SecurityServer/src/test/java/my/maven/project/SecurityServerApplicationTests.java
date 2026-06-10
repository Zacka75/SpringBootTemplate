package my.maven.project;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.message.BasicNameValuePair;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.condition.DisabledForJreRange;
import org.junit.jupiter.api.condition.DisabledIf;
import org.junit.jupiter.api.condition.DisabledIfEnvironmentVariable;
import org.junit.jupiter.api.condition.DisabledIfSystemProperty;
import org.junit.jupiter.api.condition.DisabledOnJre;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.EnabledForJreRange;
import org.junit.jupiter.api.condition.EnabledIf;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.junit.jupiter.api.condition.EnabledOnJre;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.JRE;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.oauth2.common.DefaultOAuth2AccessToken;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.provider.ClientDetails;
import org.springframework.security.oauth2.provider.ClientDetailsService;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.OAuth2Request;
import org.springframework.security.oauth2.provider.TokenRequest;
import org.springframework.security.oauth2.provider.client.BaseClientDetails;
import org.springframework.security.oauth2.provider.token.AuthorizationServerTokenServices;
import org.springframework.security.oauth2.provider.token.TokenStore;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.context.WebApplicationContext;

import com.fasterxml.jackson.annotation.JsonProperty;

import my.maven.project.config.DataSourceConfiguration;
import my.maven.project.config.DataSourceH2ConfigTest;
import my.maven.project.config.JWTTokenStoreConfiguration;
import my.maven.project.config.RestTemplateConfig;

//import my.maven.project.service.FilesStorageService;

/**
 * 
 * https://junit.org/junit5/docs/current/user-guide/
 * JUnit 5 = JUnit Platform + JUnit Jupiter + JUnit Vintage
 * - JUnit Platform
 *   To be able to launch junit tests, IDEs, build tools or plugins need to include and extend platform APIs. It defines the TestEngine API for developing new 
 *   testing frameworks that runs on the platform.
 *   It also provides a Console Launcher to launch the platform from the command line and build plugins for Gradle and Maven.
 * - JUnit Jupiter
 *   It includes new programming and extension models for writing tests. It has all new junit annotations and TestEngine implementation to run tests written with 
 *   these annotations.
 * - JUnit Vintage
 *   It primary purpose is to support running JUnit 3 and JUnit 4 written tests on the JUnit 5 platform. It’s there are backward compatibility.
 * 
 * JUnit Jupiter
 * This module includes new programming and extension models for writing tests in JUnit 5. New annotations in comparison to JUnit 4 are:
 * 
 * @TestFactory – denotes a method that is a test factory for dynamic tests
 * @DisplayName – defines custom display name for a test class or a test method
 * @Nested – denotes that the annotated class is a nested, non-static test class
 * @Tag – declares tags for filtering tests
 * @ExtendWith – it is used to register custom extensions
 * @BeforeEach – denotes that the annotated method will be executed before each test method (previously @Before)
 * @AfterEach – denotes that the annotated method will be executed after each test method (previously @After)
 * @BeforeAll – denotes that the annotated method will be executed before all test methods in the current class (previously @BeforeClass)
 * @AfterAll – denotes that the annotated method will be executed after all test methods in the current class (previously @AfterClass)
 * @Disable – it is used to disable a test class or method (previously @Ignore)
 * 
 * https://www.petrikainulainen.net/programming/spring-framework/integration-testing-of-spring-mvc-applications-forms/
 * 
 * IN FASE DI TEST HA DATO L'ECCEZIONE java.lang.NoClassDefFoundError: javax/servlet/jsp/jstl/core/Config
 * 
 * <dependency>
   <groupId>javax.servlet</groupId>
   <artifactId>jstl</artifactId>
   <version>1.2</version>
</dependency>
 * 
 * @author andrea
 * 
 * //@RunWith(SpringJUnit4ClassRunner.class) // (SpringRunner.class)
 * //@RunWith no longer exists; superseded by @ExtendWith.
 * //@ExtendWith(SpringJUnit4ClassRunner.class) // NOK
 * //@ExtendWith(RandomParametersExtension.class) // NOK
 * //@ExtendWith({ DatabaseExtension.class, WebServerExtension.class }) // NOK
 * //@Rule and @ClassRule no longer exist; superseded by @ExtendWith and @RegisterExtension
 * 
 * //@SuiteDisplayName("JUnit Platform Suite Demo") // NOK
 * //@SelectPackages("example") // NOK
 * //@SelectClasses({AssertionTest.class, AssumptionTest.class, ExceptionTest.class}) // NOK
 * //@IncludePackages("com.howtodoinjava.junit5.examples.packageC") // NOK
 * //@ExcludeTags("PROD") // NOK
 * //@DatabaseSetup("toDoData.xml") // import com.github.springtestdbunit.annotation.DatabaseSetup;
 * //@EnableJUnit4MigrationSupport // NOK
 * 
 */
@SpringBootTest
@ExtendWith(SpringExtension.class)
//@ExtendWith(MockitoExtension.class)
@DisplayName("TEST WITH JUNIT 5 JUPITER")
@ActiveProfiles({"test","mysql"}) // OPPURE @TestPropertySource(locations = "classpath:application-mysql.properties")
@ContextConfiguration(classes = { RestTemplateConfig.class, DataSourceH2ConfigTest.class, JWTTokenStoreConfiguration.class, DataSourceConfiguration.class }) //@Import(TestConfig.class) 
//@AutoConfigureMockMvc // GENERA LA SECURITY PASSWORD DI DEFAULT
//@WebMvcTest(controllers = UserControllerMvc.class) // -> https://reflectoring.io/spring-boot-web-controller-test/
@WebAppConfiguration
//@WebAppConfiguration("src/test/webapp")
//@WebAppConfiguration("classpath:test-web-resources")
@TestInstance(Lifecycle.PER_CLASS)
public class SecurityServerApplicationTests {
	
	private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;
    
    @Autowired
    private TokenStore tokenStore;
    
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Test
    @EnabledOnOs( OS.MAC )
    @interface TestOnMac { }
    
//  
//  boolean customCondition() {
//      return true;
//  }    
	
	private static final String URL = "127.0.0.1:8081";
	private static final String CONTEXT = "/security-server";

	@Autowired
	private RestTemplate restTemplate;
//    private TestRestTemplate restTemplate;
	
//  @Autowired
//  DataSource dataSource;
  
	@Autowired
	ClientDetailsService                clientDetailsService;// = new JdbcClientDetailsService(null);

	@Autowired
	AuthorizationServerTokenServices    tokenservice;
    
    @BeforeEach
    void init() {
    	
//        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
//        viewResolver.setPrefix("/WEB-INF/");
//        viewResolver.setSuffix(".html");
        
//        MockitoAnnotations.initMocks(this); // DEPRECATO
      
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build(); // webApplicationContext E' NULL
//        mockMvc = MockMvcBuilders.standaloneSetup(UserControllerMvc.class).build(); // NON VALORIZZA I @ModelAttribute
//        mockMvc = MockMvcBuilders.standaloneSetup(qrc).setViewResolvers(viewResolver).build();
//        mockMvc = MockMvcBuilders.standaloneSetup(qrc).build();

//        WebDataBinder webDataBinder = new WebDataBinder(ExampleEntity.class);
//        webDataBinder.registerCustomEditor(ExampleEntity.class, idEditorFactory.createEditor(ExampleEntity.class));
        
        final OAuth2AccessToken token = new DefaultOAuth2AccessToken("FOO");
        final ClientDetails client = new BaseClientDetails("system", null, "read", "client_credentials", "ROLE_CLIENT");
        final OAuth2Authentication authentication = new OAuth2Authentication( new TokenRequest(null, "client", null, "client_credentials").createOAuth2Request(client), null );
        		
        tokenStore.storeAccessToken(token, authentication);
        
    }
    
    @BeforeAll // VUOLE I METODI STATICI A MENO CHE NON SI DIACHIARA L'ANNOTATION @TestInstance(Lifecycle.PER_CLASS)
    static void initAll() {
    	
    }    
    
    @Test
    @DisplayName("GET TOKEN HTTPCLIENT TEST")
//    @Disabled("EQUIVALENTE AD @Ignore")
    @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
    @Order(1)
    @Timeout(5) // Poll at most 5 seconds
    @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")    
    @EnabledOnOs({ OS.LINUX, OS.MAC })
    @DisabledOnOs( OS.WINDOWS )
    @TestOnMac
//    @EnabledIf("customCondition")
//    @DisabledIf("customCondition")
    @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
    @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
    @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
    @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
//    @EnabledIfEnvironmentVariable(named = "ENV", matches = "staging-server") // onlyOnStagingServer
//    @DisabledIfEnvironmentVariable(named = "ENV", matches = ".*development.*") // notOnDeveloperWorkstation
	public void getTokenHttpClientTest() throws Exception {
    	
    	URI uri = new URI("http://" + URL + CONTEXT + "/oauth/token");
    	HttpPost request = new HttpPost(uri);

    	ArrayList<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
    	nameValuePairs.add((new BasicNameValuePair("grant_type", "password")));//grant_type=password&username=andrea.zaccanti@linearsystem.it&password=user1
    	nameValuePairs.add((new BasicNameValuePair("username", "andrea.zaccanti@linearsystem.it")));
    	nameValuePairs.add((new BasicNameValuePair("password", "user1")));
    	request.setEntity(new UrlEncodedFormEntity(nameValuePairs));
    	
    	CredentialsProvider credentialsProvider = new BasicCredentialsProvider();
    	credentialsProvider.setCredentials(
    			new AuthScope(AuthScope.ANY_HOST, AuthScope.ANY_PORT, AuthScope.ANY_REALM, "basic"),
                new UsernamePasswordCredentials("system", "system")
        );
    	
		HttpClient httpClient = HttpClientBuilder.create()
    			.setDefaultCredentialsProvider(credentialsProvider)
    			.build();
    	
    	HttpResponse response = httpClient.execute(request);
    	
    	System.out.println("getTokenHttpClientTest Response: " + response);

	}
    
    @Test
    @DisplayName("GET TOKEN CLOSEABLEHTTPRESPONSE TEST")
//    @Disabled("EQUIVALENTE AD @Ignore")
    @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
    @Order(2)
    @Timeout(5) // Poll at most 5 seconds
    @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")    
    @EnabledOnOs({ OS.LINUX, OS.MAC })
    @DisabledOnOs( OS.WINDOWS )
    @TestOnMac
//    @EnabledIf("customCondition")
//    @DisabledIf("customCondition")
    @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
    @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
    @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
    @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
//    @EnabledIfEnvironmentVariable(named = "ENV", matches = "staging-server") // onlyOnStagingServer
//    @DisabledIfEnvironmentVariable(named = "ENV", matches = ".*development.*") // notOnDeveloperWorkstation
	public void getTokenCloseableHttpResponseTest() throws Exception {
    	
    	URI uri = new URI("http://system:system@" + URL + CONTEXT + "/oauth/token"); // "https://XXX:YYY@api.browserstack.com/automate/sessions/"
    	HttpPost request = new HttpPost(uri);

    	ArrayList<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
    	nameValuePairs.add((new BasicNameValuePair("grant_type", "password")));//grant_type=password&username=andrea.zaccanti@linearsystem.it&password=user1
    	nameValuePairs.add((new BasicNameValuePair("username", "andrea.zaccanti@linearsystem.it")));
    	nameValuePairs.add((new BasicNameValuePair("password", "user1")));
    	request.setEntity(new UrlEncodedFormEntity(nameValuePairs));

    	CloseableHttpResponse response = HttpClientBuilder.create().build().execute(request);
    	
    	System.out.println("getTokenCloseableHttpResponseTest Response: " + response);

	}
    
    @Test
    @DisplayName("GET TOKEN REST TEMPLATE TEST")
//    @Disabled("EQUIVALENTE AD @Ignore")
    @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
    @Order(3)
    @Timeout(5) // Poll at most 5 seconds
    @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")    
    @EnabledOnOs({ OS.LINUX, OS.MAC })
    @DisabledOnOs( OS.WINDOWS )
    @TestOnMac
//    @EnabledIf("customCondition")
//    @DisabledIf("customCondition")
    @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
    @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
    @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
    @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
//    @EnabledIfEnvironmentVariable(named = "ENV", matches = "staging-server") // onlyOnStagingServer
//    @DisabledIfEnvironmentVariable(named = "ENV", matches = ".*development.*") // notOnDeveloperWorkstation
	public void getTokenRestTemplateTest() throws Exception {
    	
		// Prepare acceptable media type
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON); // OK

		// Prepare header
		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes); // OK
		headers.set("USER", "system:system");
//		headers.set("Authorization", "Bearer " + createAccessToken("system").getValue() );
//		headers.add(HttpHeaders.AUTHORIZATION, "Bearer FOO");
        headers.setContentType(MediaType.APPLICATION_JSON);
				
		GrantRequest request1 = new GrantRequest();
		request1.setGrantType("password");
		request1.setUsername("andrea.zaccanti@linearsystem.it");
		request1.setPassword("user1");
		
		HttpEntity<GrantRequest> entity = new HttpEntity<GrantRequest>(request1, headers);

		try {
			
			ResponseEntity<String> response1 = restTemplate.exchange("http://system:system@" + URL + CONTEXT + "/oauth/token", HttpMethod.POST, entity, String.class);
			
			ResponseEntity<String> response2 = restTemplate.postForEntity("http://system:system@" + URL + CONTEXT + "/oauth/token", entity, String.class);
			
			String response3 = restTemplate.postForObject("http://system:system@" + URL + CONTEXT + "/oauth/token", entity, String.class);	

//			assertEquals("0", response1.getBody().getReturnCode());
//			assertEquals(request.getUsername(), response1.getBody().getUser().getUsername());
			
			// Then Status Code Is Ok
//	        assertThat(response1.getStatusCode(), is(HttpStatus.OK));
			
			System.out.println("getTokenRestTemplateTest Response1: " + response1);
			System.out.println("getTokenRestTemplateTest Response2: " + response2);
			System.out.println("getTokenRestTemplateTest Response3: " + response3);

		} catch (Exception e) {
			System.err.println(e);
			Assertions.assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("GET TOKEN MOCKMVC TEST")
    @Disabled("EQUIVALENTE AD @Ignore")
    @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
    @Order(4)
    @Timeout(5) // Poll at most 5 seconds
    @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")    
    @EnabledOnOs({ OS.LINUX, OS.MAC })
    @DisabledOnOs( OS.WINDOWS )
    @TestOnMac
//    @EnabledIf("customCondition")
//    @DisabledIf("customCondition")
    @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
    @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
    @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
    @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
//    @EnabledIfEnvironmentVariable(named = "ENV", matches = "staging-server") // onlyOnStagingServer
//    @DisabledIfEnvironmentVariable(named = "ENV", matches = ".*development.*") // notOnDeveloperWorkstation
	public void getTokenMockMvcTest() throws Exception {
    	
    	mockMvc.perform(
    				post("http://system:system@" + URL + CONTEXT + "/oauth/token")
//    				.header(name, values)
//    	            .content(json.write(new Booking("myguid", "aes")).getJson())
//    	            .contentType(MediaType.APPLICATION_JSON_UTF8)
    			)
    	.andExpect(status().isOk()
    //	.andExpect(MockMvcResultMatchers.view().name("index")	   
    			);
    	
	}
    
    private OAuth2AccessToken createAccessToken(final String clientId) {
        // Look up authorities, resourceIds and scopes based on clientId
        ClientDetails client = clientDetailsService.loadClientByClientId(clientId);
        Collection<GrantedAuthority> authorities = client.getAuthorities();
        Set<String> resourceIds = client.getResourceIds();
        Set<String> scopes = client.getScope();

        // Default values for other parameters
        Map<String, String> requestParameters = Collections.emptyMap();
        boolean approved = true;
        String redirectUrl = null;
        Set<String> responseTypes = Collections.emptySet();
        Map<String, Serializable> extensionProperties = Collections.emptyMap();

        // Create request
        OAuth2Request oAuth2Request = new OAuth2Request(requestParameters, clientId, authorities, approved, scopes,
                resourceIds, redirectUrl, responseTypes, extensionProperties);

        // Create OAuth2AccessToken
        User userPrincipal = new User("user", "", true, true, true, true, authorities);
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userPrincipal, null, authorities);
        OAuth2Authentication auth = new OAuth2Authentication(oAuth2Request, authenticationToken);
        return tokenservice.createAccessToken(auth);
    }
    
    @Test
    @DisplayName("GET TOKENS HTTPCLIENT TEST")
//    @Disabled("EQUIVALENTE AD @Ignore")
    @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
    @Order(5)
    @Timeout(5) // Poll at most 5 seconds
    @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")    
    @EnabledOnOs({ OS.LINUX, OS.MAC })
    @DisabledOnOs( OS.WINDOWS )
    @TestOnMac
//    @EnabledIf("customCondition")
//    @DisabledIf("customCondition")
    @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
    @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
    @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
    @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
//    @EnabledIfEnvironmentVariable(named = "ENV", matches = "staging-server") // onlyOnStagingServer
//    @DisabledIfEnvironmentVariable(named = "ENV", matches = ".*development.*") // notOnDeveloperWorkstation
	public void getTokensHttpClientTest() throws Exception {
    	
    	URI uri = new URI("http://system:system@" + URL + CONTEXT + "/token/tokens"); // "https://XXX:YYY@api.browserstack.com/automate/sessions/"
    	HttpGet request = new HttpGet(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
    	HttpResponse response = httpClient.execute(request);
    	
    	System.out.println("getTokensHttpClientTest Response: " + response);
    	
	}
    
    @Test
    @DisplayName("GET TOKENS CLOSEABLEHTTPRESPONSE TEST")
//    @Disabled("EQUIVALENTE AD @Ignore")
    @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
    @Order(6)
    @Timeout(5) // Poll at most 5 seconds
    @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")    
    @EnabledOnOs({ OS.LINUX, OS.MAC })
    @DisabledOnOs( OS.WINDOWS )
    @TestOnMac
//    @EnabledIf("customCondition")
//    @DisabledIf("customCondition")
    @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
    @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
    @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
    @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
//    @EnabledIfEnvironmentVariable(named = "ENV", matches = "staging-server") // onlyOnStagingServer
//    @DisabledIfEnvironmentVariable(named = "ENV", matches = ".*development.*") // notOnDeveloperWorkstation
	public void getTokensCloseableHttpResponseTest() throws Exception {
    	  	
    	URI uri = new URI("http://system:system@" + URL + CONTEXT + "/token/tokens"); // "https://XXX:YYY@api.browserstack.com/automate/sessions/"
    	HttpGet request = new HttpGet(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");

    	CloseableHttpResponse response = HttpClientBuilder.create().build().execute(request);
    	
    	System.out.println("getTokensCloseableHttpResponseTest Response: " + response);
    	
	}
    
    @Test
    @DisplayName("GET TOKENS RESTTEMPLATE TEST")
//    @Disabled("EQUIVALENTE AD @Ignore")
    @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
    @Order(7)
    @Timeout(5) // Poll at most 5 seconds
    @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")    
    @EnabledOnOs({ OS.LINUX, OS.MAC })
    @DisabledOnOs( OS.WINDOWS )
    @TestOnMac
//    @EnabledIf("customCondition")
//    @DisabledIf("customCondition")
    @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
    @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
    @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
    @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
//    @EnabledIfEnvironmentVariable(named = "ENV", matches = "staging-server") // onlyOnStagingServer
//    @DisabledIfEnvironmentVariable(named = "ENV", matches = ".*development.*") // notOnDeveloperWorkstation
	public void getTokensRestTemplateTest() throws Exception {

		try {
			
			ResponseEntity<List> response1 = restTemplate.exchange("http://" + URL + CONTEXT + "/token/tokens", HttpMethod.GET, null, List.class);
			
			ResponseEntity<List<?>> response2 = restTemplate.getForEntity("http://" + URL + CONTEXT + "/token/tokens", null, List.class);
			
			List<?> response3 = restTemplate.getForObject("http://" + URL + CONTEXT + "/token/tokens", List.class);	

//			assertEquals("0", response1.getBody().getReturnCode());
//			assertEquals(request.getUsername(), response1.getBody().getUser().getUsername());
			
			System.out.println("getTokensRestTemplateTest Response1: " + response1);
			System.out.println("getTokensRestTemplateTest Response2: " + response2);
			System.out.println("getTokensRestTemplateTest Response3: " + response3);

		} catch (Exception e) {
			System.err.println(e);
			Assertions.assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("GET TOKENS MOCKMVC TEST")
    @Disabled("EQUIVALENTE AD @Ignore")
    @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
    @Order(8)
    @Timeout(5) // Poll at most 5 seconds
    @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")    
    @EnabledOnOs({ OS.LINUX, OS.MAC })
    @DisabledOnOs( OS.WINDOWS )
    @TestOnMac
//    @EnabledIf("customCondition")
//    @DisabledIf("customCondition")
    @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
    @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
    @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
    @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
//    @EnabledIfEnvironmentVariable(named = "ENV", matches = "staging-server") // onlyOnStagingServer
//    @DisabledIfEnvironmentVariable(named = "ENV", matches = ".*development.*") // notOnDeveloperWorkstation
	public void getTokensMockMvcTest() throws Exception {
    	
    	mockMvc.perform(
    				get("http://" + URL + CONTEXT + "/token/tokens")
    			)
    	.andExpect(status().isOk()
//    	.andExpect(MockMvcResultMatchers.view().name("index")	   
    			);
    	
	}
    
//  @Test
//  @DisplayName("FIND ALL USERS TEST")
////  @Disabled("EQUIVALENTE AD @Ignore")
//  @EnabledOnOs({ OS.LINUX, OS.MAC })
//  @DisabledOnOs( OS.WINDOWS )
//  @TestOnMac
//  @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
//  @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
//  @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
//  @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
//  @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
//  @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
////  @EnabledIfEnvironmentVariable(named = "ENV", matches = "staging-server") // onlyOnStagingServer
////  @DisabledIfEnvironmentVariable(named = "ENV", matches = ".*development.*") // notOnDeveloperWorkstation
//  @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
//  @Order(1)
//  @Timeout(5) // Poll at most 5 seconds
//  @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")
////  @EnabledIf("customCondition")
////  @DisabledIf("customCondition")
//  public void findAllUsersTest() throws Exception {
//
//      mockMvc.perform(
//      				get("/findAllUsers")
//      			   )
////           .andExpect(status().isOk()
//             .andExpect(MockMvcResultMatchers.view().name("index")	   
//          );
//      
////  	assertAll("person",
////              () -> assertEquals("Jane", "FirstName"),
////              () -> assertEquals("Doe", "LastName(")
////          );
//      
////      assertThat(calculator.subtract(4, 1), is(equalTo(3)));
//      
////      assertTimeout(ofMinutes(2), () -> {
////          // Perform task that takes less than 2 minutes.
////      });
//      
//      // The following assertion fails with an error message similar to:
//      // execution exceeded timeout of 10 ms by 91 ms
////      assertTimeout(ofMillis(10), () -> {
////          // Simulate task that takes more than 10 ms.
////          Thread.sleep(100);
////      });
//      
//      // The following assertion fails with an error message similar to:
//      // execution timed out after 10 ms
////      assertTimeoutPreemptively(ofMillis(10), () -> {
////          // Simulate task that takes more than 10 ms.
////          new CountDownLatch(1).await();
////      });
//      
////      fail("a failing test");
//      
//      // abortedTest
////      assumeTrue("abc".contains("Z"));
////      fail("test should have been aborted");
//      
//  }    
    
//  @ParameterizedTest(name = "RICERCA UTENTE {0} ")
////@NullSource // INSERISCE INOLTRE UN VALUE NULLO
////@EmptySource // INSERISCE INOLTRE UN VALUE VUOTO
////@NullAndEmptySource // INSERISCE INOLTRE UN VALUE NULLO ED UNO VUOTO
//@ValueSource(ints = { 1, 2 })
//@Order(2)
//@Timeout(value = 1000, unit = TimeUnit.MILLISECONDS) // fails if execution time exceeds 100 milliseconds
//public void findUserByIdTest(long idUser) throws Exception {
//
//    mockMvc.perform(
//    				get("/findUserById/id/{id}", idUser)
//    			   )
//           .andExpect( status().isOk() )
//           .andExpect( MockMvcResultMatchers.view().name("index") )
//	           .andExpect( status().is2xxSuccessful() )
//	           .andExpect( status().is(200) )
//           ;
//    
//}
//
////@ParameterizedTest
////@NullSource
////@EmptySource
////@NullAndEmptySource
////@MethodSource("stringProvider")
////@CsvSource({
////    "Jane, Doe, F, 1990-05-20",
////    "John, Doe, M, 1990-10-22"
////})
////@CsvFileSource(resources = "/two-column.csv", numLinesToSkip = 1)
////@EnumSource(ChronoUnit.class)
////@ValueSource(strings = { "racecar", "radar", "able was I ere I saw elba" })
////@Disabled
////void palindromes(String candidate) {
//////    assertTrue(StringUtils.isPalindrome(candidate));
////}
////
////@ParameterizedTest
////@ValueSource(strings = { "01.01.2017", "31.12.2017" })
////@Disabled
////void testWithExplicitJavaTimeConverter(
////        @JavaTimeConversionPattern("dd.MM.yyyy") LocalDate argument) {
////
////    assertEquals(2017, argument.getYear());
////}
////
////@ParameterizedTest(name = "{0} + {1} = {2}")
////@CsvSource({
////		"0,    1,   1",
////		"1,    2,   3",
////		"49,  51, 100",
////		"1,  100, 101"
////})
////@Disabled
////void add(int first, int second, int expectedResult) {
////	
////}    
	
//	@Autowired
//	private MockMvc mockMvc;

//	@MockBean
//	private FilesStorageService storageService;
	
//	  @Mock
//	  ConfigurationService configurationService;
	//  @Mock
	//  AuthenticationService authService;
//	  @InjectMocks
//	  ConfigurationController controller;
	
//	  @BeforeEach
//	  public void setUp(RestDocumentationContextProvider documentationContextProvider) {
//	    mockMvc = MockMvcBuilders.standaloneSetup(controller)
//	        .setControllerAdvice(new ExceptionConfig())
//	        .apply(documentationConfiguration(documentationContextProvider)
//	            .uris()
//	            .withHost("www.package-manager.com")
//	            .withPort(8080)
//	            .withScheme("https")
//	        )
//	        .build();
//	  }
	  
//    @Autowired
//    private WebApplicationContext webApplicationContext;

//    @Before
//    public void setUp() {
//        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
//        
////        mockMvc = MockMvcBuilders.standaloneSetup(UserControllerMvc.class).build();
//
////        WebDataBinder webDataBinder = new WebDataBinder(ExampleEntity.class);
////        webDataBinder.registerCustomEditor(ExampleEntity.class, idEditorFactory.createEditor(ExampleEntity.class));
//    }
    
//    @BeforeAll
//    public void setUp() {
//    
//        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
//        viewResolver.setPrefix("/WEB-INF/");
//        viewResolver.setSuffix(".html");
//        
//        qrmcMockMvc = MockMvcBuilders.standaloneSetup(qrmc).setViewResolvers(viewResolver).build();
//        qrcMockMvc  = MockMvcBuilders.standaloneSetup(qrc).build();

//    }//BeforeAll
    
//    @Test
////    @Ignore
//    public void findAllUsersTest() throws Exception {
//
//        mockMvc.perform(
//        				get("/findAllUsers")
//        			   )
//               .andExpect( status().isOk() )
////               .andExpect(MockMvcResultMatchers.view().name("index")	   
//        ;
//        
//    }
//    
//    @Test
////    @Ignore
//	public void findUserByIdTest() throws Exception {
//	
//	    mockMvc.perform(
//	    				get("/findUserById/id/{id}", 1)
//	    			   )
//        		.andExpect( status().isOk() )
//        		.andExpect( MockMvcResultMatchers.view().name("index") )
//        		.andExpect( status().is2xxSuccessful() )
//        		.andExpect( status().is(200) )
//        ;
//	    
//	}
//
//    @Test
//    public void whenSpringContextIsBootstrapped_thenNoExceptions() {
//    	
//    }

}

class GrantRequest implements Serializable {

	private static final long serialVersionUID = -803085660301320020L;
	
	@JsonProperty("grant_type")
	private String grantType;
	private String username;
	private String password;
	
	public String getGrantType() {
		return grantType;
	}
	public void setGrantType(String grantType) {
		this.grantType = grantType;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
}
