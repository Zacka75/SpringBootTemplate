package my.maven.project.controller;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;

import org.springframework.test.context.ContextConfiguration;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import my.maven.project.bean.dto.CreateUserRequest;
import my.maven.project.bean.dto.DetailsDto;
import my.maven.project.bean.dto.DetailsRequest;
import my.maven.project.bean.dto.DownloadFileRequest;
import my.maven.project.bean.dto.ExportUserDto;
import my.maven.project.bean.dto.GrantsDto;
import my.maven.project.bean.dto.GroupsDto;
import my.maven.project.bean.dto.RolesDto;
import my.maven.project.bean.dto.UserByIdRequest;
import my.maven.project.bean.dto.UsersDto;
import my.maven.project.config.BtmRegisterJndi;
import my.maven.project.config.DatasourceConfig;
import my.maven.project.config.PersistenceConfig;
import my.maven.project.config.RestTemplateTestConfig;
import my.maven.project.config.TestConfig;
import my.maven.project.facade.TemplateFacade;
import my.maven.project.utils.StreamUtils;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 03 Maggio 2024
 * 
 * 
 * @Autowired
 * WebApplicationContext context;
 * 
 * @Autowired
 * private TokenHelper tokenHelper;
 *
 * @Autowired
 * private JwtTokenAuthenticationFilter filter;
 * 
 * @Autowired
 * private Filter springSecurityFilterChain;
 *  
 * import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
 * @BeforeEach
 * void init() {
 *     mockMvc = MockMvcBuilders
 *     	          .webAppContextSetup(context)
 *     	          .apply(springSecurity())
 *                .addFilters(springSecurityFilterChain)
 *     	          .build();
 *     
 * List<GrantedAuthority> authorities = AuthorityUtils.createAuthorityList("ROLE_ADMIN");
 * Mockito.when(userDetailsService.loadUserByUsername(Mockito.anyString())).thenReturn(new User("test-user", "test-password", authorities));
 * token = tokenHelper.generateToken("test-user", authorities);
 * }
 * 
 * //    @Autowired
 * //    WithJwt.AuthenticationFactory authFactory;
 *     
 * //    @Autowired
 * //    private WebTestClient client; // org.springframework.beans.factory.UnsatisfiedDependencyException: Error creating bean with name 'my.maven.project.controller.UserControllerMvcJUnit5JupiterSpringMockTest': Unsatisfied dependency expressed through field 'client'; nested exception is org.springframework.beans.factory.NoSuchBeanDefinitionException: No qualifying bean of type 'org.springframework.test.web.reactive.server.WebTestClient' available: expected at least 1 bean which qualifies as autowire candidate. Dependency annotations: {@org.springframework.beans.factory.annotation.Autowired(required=true)}
 * IN CONGIUNZIONE CON L'ANNOTAZIONE A LIVELLO DI CLASSE: @AutoConfigureWebTestClient -> https://developer.okta.com/blog/2021/05/19/spring-security-testing
 * 
 * .andDo(MockMvcResultHandlers.print())  // .andDo(print()) 
 * 
 * .andExpect( status().isNoContent() )
 * .andExpect( status().is(302) ) // .is(200)
 * .andExpect( status().is2xxSuccessful() )
 * .andExpect( status().is3xxRedirection() )
 * .andExpect( status().isUnauthorized() )
 * .andExpect( status().isBadRequest() ) // = 400
 * .andExpect( status().isAccepted() ) // = 202
 * .andExpect( MockMvcResultMatchers.redirectedUrl("/findAllUsers") ) // .andExpect( redirectedUrl("/") 
 * 
 * .andExpect( MockMvcResultMatchers.content().contentType("application/json") ) // "application/json;charset=UTF-8" -> // java.lang.AssertionError: Content type not set
 * .andExpect( MockMvcResultMatchers.jsonPath("$.username").value("Hello World!!!") ) // (MockMvcResultMatchers.jsonPath("$.username").value("firstName2"))
 * .andExpect( MockMvcResultMatchers.flash().attribute("command", hasProperty("textField", equalTo("foobar") /*isEmptyOrNullString() )))
 * .andExpect( MockMvcResultMatchers.model().attribute("command", hasProperty("textField", isEmptyOrNullString() ))) // model().attributeHasFieldErrors
 * .andExpect( MockMvcResultMatchers.model().attributeExists("todo") )
 * .andExpect( MockMvcResultMatchers.model().attribute("readTerminalFilter", any(ReadTerminalFilter.class)))
 * 
 * .andExpect(view().name("index"))
 * .andExpect(MockMvcResultMatchers.view().name("index") )
 * .andExpect( MockMvcResultMatchers.redirectedUrl("/findAllUsers") ) // .andExpect( redirectedUrl("/") 
 * .andExpect( MockMvcResultMatchers.forwardedUrl("/WEB-INF/jsp/todo/add.jsp") )
 * 
 * //					.contentType(MediaType.APPLICATION_JSON)
//			        .contentType(MediaType.MULTIPART_MIXED)
//			        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
//			        .contentType("application/json;charset=UTF-8") // "application/json")
 * 
 * 
 * ANNOTATION FOR SECURED TEST:
 * - @WithAnonymousUser // 401 -> .with(anonymous())
 * - @WithMockUser("admin")
 * - @WithMockUser // run the test with the DEFAULT user with username "user", password "password", and role "ROLE_USER"
 * - @WithMockUser(roles="ADMIN") // run the test with the user with username "user", password "password", and role "ROLE_ADMIN"
 * - @WithMockUser(username = "admin", password = "secret", roles = "ADMIN") // OK ALTERNATIVA CON ANNOTATION DI .with(user("admin").roles("ADMIN"))
 * - @WithMockUser(username = "admin", authorities = { "admin", "ADMIN", "ROLE_AUTHORIZED_PERSONNEL" }) // NOK
 * - @WithMockUser(username = "other_user", password = "other_password", roles = {"OTHER_ROLE"}) // authorities = {"OTHER_AUTHORITY"} -> You cannot define roles attribute [OTHER_ROLE] with authorities attribute [OTHER_AUTHORITY]
 * - @WithMockUser(authorities = { "admin", "ROLE_AUTHORIZED_PERSONNEL" }, username = "admin") // OK ALTERNATIVA CON ANNOTATION DI .with(user("admin").roles("ADMIN"))
 * -     @AuthenticationSource({ // NOK
 *             @WithMockAuthentication(authorities = { "admin", "ROLE_AUTHORIZED_PERSONNEL" }, name = "ch4mpy"),
 *             @WithMockAuthentication(authorities = { "uncle", "PIRATE" }, name = "tonton-pirate") })
 * - @WithUserDetails("user") // SI RIESCE AD AUTENTICARE UN UTENTE REGISTRATO, SE NON LO TROVA REGISTRATO LANCIA UNA UsernameNotFoundException 
 * 
 * DIRETTIVE with FOR SECURED TEST:
 * .with(csrf()) // HA SBLOCCATO LA QUESTIONI DEI TEST NON 'GET' NON AUTORIZZATI
 * .with(user("admin").password("secret").roles("USER","ADMIN")) // OK
 * .with(SecurityMockMvcRequestPostProcessors.user("admin")) // OK
 * .with(SecurityMockMvcRequestPostProcessors.jwt()) // NOK: ClassNotFoundException: org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter -> AGGIUNTE DUE DIPENDENZE PER QUESTA ECCEZIONE
 * .with(jwt().authorities(new SimpleGrantedAuthority("ADMIN"))) // OK
 * .with(SecurityMockMvcRequestPostProcessors.jwt().jwt(builder -> builder
 *    .claim("email", "info@diffblue.com")
 *    .claim("custom_claim", "value42")
 *    .claim("preferred_username", "duke")        )
 * )
 * .with(SecurityMockMvcRequestPostProcessors.jwt().authorities(new SimpleGrantedAuthority("ROLE_USER"))) // OK
 * .with(SecurityMockMvcRequestPostProcessors.jwt().authorities(List.of(new SimpleGrantedAuthority("admin"), new SimpleGrantedAuthority("ROLE_AUTHORIZED_PERSONNEL"))).jwt(jwt -> jwt.claim(StandardClaimNames.PREFERRED_USERNAME, "ch4mpy")))
 * .with(SecurityMockMvcRequestPostProcessors.jwt().authorities(new SimpleGrantedAuthority("ROLE_AUTHORIZED_PERSONNEL"))) // OK
 * 
 * 
 * .with(user("admin").password("secret").roles("ADMIN")) // OK IL Principal E' CORRETTO
 * .with(csrf()) // OK IN COMBINAZIONE CON @WithMockUser(username = "admin", password = "secret", roles = "ADMIN") O CON .with(user("admin").password("secret").roles("ADMIN"))
 * .with(SecurityMockMvcRequestPostProcessors.jwt()) // OK MA IL Principal E' QUELLO DI DEFAULT
 * .with(jwt().authorities(new SimpleGrantedAuthority("ADMIN"))) // OK IL Principal E' QUELLO DI DEFAULT MA CON AUTHORITY ADMIN
 * 
 * .with(httpBasic("admin","secret")) // OK
 * .with(httpBasic("user","password")) // OK NOT AUTH
 *
 */
@WebMvcTest
//@WebMvcTest(TemplateController.class) // ALTERNATIVA ALL'IMPORT @WebMvcTest(value = TemplateController.class, secure = false)
//@WebMvcTest(controllers = TemplateController.class,
//			excludeAutoConfiguration = SecurityAutoConfiguration.class, // turn off websecurity (authorisation)
//			useDefaultFilters = false
//)
// ALTERNATIVA ( https://github.com/spring-projects/spring-boot/issues/15061 ):
//@SpringBootTest
//@SpringBootTest(classes = TemplateController.class) // ALTERNATIVA ALL'IMPORT
//////@SpringBootTest(webEnvironment = RANDOM_PORT) // No qualifying bean of type 'org.springframework.boot.web.servlet.server.ServletWebServerFactory' available: Unable to start AnnotationConfigServletWebServerApplicationContext due to missing ServletWebServerFactory bean
//////@SpringBootTest(webEnvironment = RANDOM_PORT, classes = SpringBootSecurityApplication.class)
//@AutoConfigureMockMvc // Factory method 'filesStorageService' threw exception; nested exception is java.lang.NullPointerException
//@EnableWebMvc // SENZA DA TUTTI ERRORI 500 e 400

@Import(TemplateController.class) // SENZA DA TUTTI ERRORI 404
@ContextConfiguration(classes = { TestConfig.class, PersistenceConfig.class, DatasourceConfig.class, BtmRegisterJndi.class, RestTemplateTestConfig.class })
public class UserControllerJUnit5JupiterSpringMockMvcTest {
	
	private Long USER_ID = 1L;
	
	private Long DETAILS_ID = null;
	private Long GRANT_ID = null;
	private Long ROLE_ID = null;
	private Long GROUP_ID = null;
	
	private String USER_PASSWORD = "password";
	private String USER_USERNAME = "username";
	private String DETAILS_PHONE_NUMBER = "phoneNumber";
	private String DETAILS_EMAIL = "qwerty@asdfgh.com";
	private String DETAILS_ADDRESS = "address";
	private String DETAILS_CF = "cf";
	private String DETAILS_SESSO = "M";
	private int    DETAILS_ETA = 45;
	private String DETAILS_DATA_NASCITA = "25/01/2000";
	private String DETAILS_SURNAME = "surname";
	private String DETAILS_NAME = "name";
	
	@Autowired
	private MockMvc mockMvc;
	
    @MockBean
    private TemplateFacade templateFacade;
    
    @BeforeEach
    void init() {
    	
    }
    
    @BeforeAll
    static void initAll() {
    	
    }
    
    @AfterEach
    void tearDown() {
    }

    @AfterAll
    static void tearDownAll() {
    }
    
    @Test
    @DisplayName("FIND ALL USERS TEST 200")
    public void findAllUsersAdminAndRolesAllTest() throws Exception {

        mockMvc.perform(
        				get("/template/findAllUsers")
        				.contentType(MediaType.APPLICATION_JSON)
        				.accept(MediaType.APPLICATION_JSON)
        			   )
               .andExpect(status().isOk() )
               .andExpect( status().is(200) )
               .andExpect( status().is2xxSuccessful() )
               .andExpect( MockMvcResultMatchers.content().contentType("application/json") )
            
               .andReturn();
        
    }
       
    @ParameterizedTest(name = "FIND USER {0} ")
    @ValueSource(ints = { 1, 2 })
    @Timeout(value = 1000, unit = TimeUnit.MILLISECONDS)
	public void findUserTest(long idUser) throws Exception {
    	
    	UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( idUser );
  	    
  	    UsersDto response = new UsersDto();
  	    
  	    given( templateFacade.getUserById( userByIdRequest.getUserId() )).willReturn( response );
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userByIdRequest);
  	    
  	    MockHttpServletRequestBuilder request = get("/template/findUser")

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isOk() )
           .andExpect( status().is(200) )
           .andExpect( status().is2xxSuccessful() )
           .andExpect( MockMvcResultMatchers.content().contentType("application/json") )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @Test
    @DisplayName("FIND USER BAD-REQUEST TEST 400")
	public void findUserBadRequestTest() throws Exception {
  	    
  	    MockHttpServletRequestBuilder request = get("/template/findUser")

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
//		        .content("")
//		        .content(new String())
//		        .content("{}")
//		        .content("{\"user_id\"}")
		        .content("{\"user_id2\":1}")
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isBadRequest() )
           .andExpect( status().is(400) )
           .andExpect( status().is4xxClientError() )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @Test
    @DisplayName("FIND USER NOT-FOUND TEST 404")
	public void findUserNotFoundTest() throws Exception {
    	
    	UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( 123L );
  	    
  	    given( templateFacade.getUserById( userByIdRequest.getUserId() )).willReturn( null );
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userByIdRequest);
  	    
  	    MockHttpServletRequestBuilder request = get("/template/findUser")

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isNotFound() )
           .andExpect( status().is(404) )
           .andExpect( status().is4xxClientError() )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @ParameterizedTest(name = "FIND USER BY ID REQUEST-PARAM {0} ")
    @ValueSource(ints = { 1, 2 })
    @Timeout(value = 1000, unit = TimeUnit.MILLISECONDS)
	public void findUserByIdRequestParamTest(long idUser) throws Exception {
    	
  	    UsersDto response = new UsersDto();
  	    
  	    when( templateFacade.getUserById( idUser ) ).thenReturn( response );
  	    
  	    MockHttpServletRequestBuilder request = get("/template/findUserById?user_id=" + idUser)

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isOk() )
           .andExpect( status().is(200) )
           .andExpect( status().is2xxSuccessful() )
           .andExpect( MockMvcResultMatchers.content().contentType("application/json") )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID REQUEST-PARAM BAD-REQUEST 400")
	public void findUserByIdRequestParamBadRequestTest() throws Exception {
    		    
  	    MockHttpServletRequestBuilder request = get("/template/findUserById")//?user_id2=") OK

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
		        .param("user_id2", "") // OK
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isBadRequest() )
           .andExpect( status().is(400) )
           .andExpect( status().is4xxClientError() )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID REQUEST-PARAM NOT-FOUND 404")
	public void findUserByIdRequestParamNotFoundTest() throws Exception {
    	
  	    when( templateFacade.getUserById( 123L ) ).thenReturn( null );
  	    
  	    MockHttpServletRequestBuilder request = get("/template/findUserById?user_id=123")

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
//		        .param("user_id", "123") // OK
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isNotFound() )
           .andExpect( status().is(404) )
           .andExpect( status().is4xxClientError() )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @ParameterizedTest(name = "FIND USER BY ID PATH-VARIABLE {0} ")
    @ValueSource(ints = { 1, 2 })
    @Timeout(value = 1000, unit = TimeUnit.MILLISECONDS)
	public void findUserByIdPathVariableTest(long idUser) throws Exception {
    	
  	    UsersDto response = new UsersDto();
  	    
  	    when( templateFacade.getUserById( idUser ) ).thenReturn( response );
  	    
  	    MockHttpServletRequestBuilder request = get("/template/findUserById/user_id/" + idUser)

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isOk() )
           .andExpect( status().is(200) )
           .andExpect( status().is2xxSuccessful() )
           .andExpect( MockMvcResultMatchers.content().contentType("application/json") )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID PATH-VARIABLE BAD-REQUEST 400 - 404")
	public void findUserByIdPathVariableBadRequestTest() throws Exception {
    	 	    
  	    MockHttpServletRequestBuilder request = get("/template/findUserById/user_id2/")

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isNotFound() )
           .andExpect( status().is(404) )
           .andExpect( status().is4xxClientError() )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID PATH-VARIABLE NOT-FOUND 404")
	public void findUserByIdPathVariableNotFoundTest() throws Exception {
    	
  	    when( templateFacade.getUserById( 123L ) ).thenReturn( null );
  	    
  	    MockHttpServletRequestBuilder request = get("/template/findUserById/user_id/123")

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isNotFound() )
           .andExpect( status().is(404) )
           .andExpect( status().is4xxClientError() )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @Test
    @DisplayName("CREATE USER TEST 200")
    public void createUserOKTest() throws Exception {
    	
    	RequestBuilder request = buildRequest();

    	MvcResult result = mockMvc.perform( request )

    	       .andDo(MockMvcResultHandlers.print())
    	       
               .andExpect( status().is(200) )
               .andExpect( status().is2xxSuccessful() )
    	
    	       .andReturn()
    		   ;
    	
    }
    
    @Test
    @DisplayName("CREATE USER TEST 200")
    public void createUserRoleAllTest() throws Exception {
    	
  	    RequestBuilder request = buildRequest();

    	MvcResult result = mockMvc.perform( request )

    	       .andDo(MockMvcResultHandlers.print())
    	       
               .andExpect( status().is(200) )
               .andExpect( status().is2xxSuccessful() )
    	
    	       .andReturn()
    		   ;
    	
    }

	private RequestBuilder buildRequest() throws JsonProcessingException {
		
		UsersDto userDto = buildUsersDto();
  	    
  	    DetailsRequest details = DetailsRequest.builder()
  	    		.id(1L)
  	    		.name("name")
  	    		.surname("surname")
  	    		.eta(48)
  	    		.dataNascita(userDto.getDetails().getDataNascita())
  	    		.address("address")
  	    		.cf("cf")
  	    		.sesso("M")
  	    		.email("qwerty@asdfgh.com")
  	    		.phoneNumber("phoneNumber")
  	    		.build();
  	    
	    CreateUserRequest createUserRequest = CreateUserRequest.builder()
  			  .username("username")
  			  .password("password")
  			  .enable(true)
  			  .groupId(1L)
  			  .details(details)
  			  .build();
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(createUserRequest);

    	RequestBuilder request = post("/template/createUser")

    					.accept(MediaType.APPLICATION_JSON) 
    	  	    		.contentType(MediaType.APPLICATION_JSON)
    			        .content(requestJson)
    			           			        
    			       ;
		return request;
	}
    
    @Test
    public void updateUserTest() throws Exception {
    	
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;

    	DETAILS_ADDRESS = "New Address";
  	
  	    UsersDto userDto = buildUsersDto();
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userDto);

  	    MockHttpServletRequestBuilder request = put("/template/updateUser")
  	    
  	    		.contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson)
		        
		;

  	    MvcResult result = mockMvc.perform( request )

  	       .andDo(MockMvcResultHandlers.print())
  	
           .andExpect( status().is(200) )
           .andExpect( status().is2xxSuccessful() )
  	
  	       .andReturn()
  		   ;
  	
  }
    
    @Test
    public void deleteUserTest() throws Exception {
  	    
    	UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( USER_ID + 10 );
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userByIdRequest);

  	    MockHttpServletRequestBuilder request = delete("/template/deleteUser")

		        .accept(MediaType.APPLICATION_JSON)  
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson)
		        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isNoContent() )
           .andExpect( status().is(204) )
           .andExpect( status().is2xxSuccessful() )
  	       
  	       .andReturn()
  		   ;
  	
    }
    
    @ParameterizedTest(name = "DELETE UTENTE BY ID REQUEST-PARAM {0} ")
    @ValueSource(ints = { 10 })
    @Timeout(value = 1000, unit = TimeUnit.MILLISECONDS)
	public void deleteUserByIdRequestParamTest(long idUser) throws Exception {
    	
  	    UsersDto response = new UsersDto();
  	    
  	    when( templateFacade.getUserById( idUser ) ).thenReturn( response );
  	    
  	    MockHttpServletRequestBuilder request = delete("/template/deleteUserById?user_id=" + idUser)

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isNoContent() )
           .andExpect( status().is(204) )
           .andExpect( status().is2xxSuccessful() )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @Test
    @DisplayName("DELETE UTENTE BY ID REQUEST-PARAM BAD REQUEST 400")
	public void deleteUserByIdRequestParamBadRequestTest() throws Exception {
    	
  	    MockHttpServletRequestBuilder request = delete("/template/deleteUserById?user_id2=")

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isBadRequest() )
           .andExpect( status().is(400) )
           .andExpect( status().is4xxClientError() )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @Test
    @DisplayName("DELETE UTENTE BY ID REQUEST-PARAM NOT FOUND 404 -> 204")
	public void deleteUserByIdRequestParamNotFoundTest() throws Exception {
    	
  	    MockHttpServletRequestBuilder request = delete("/template/deleteUserById?user_id=123")

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isNoContent() )
           .andExpect( status().is(204) )
           .andExpect( status().is2xxSuccessful() )
  	       
  	       .andReturn()
  		   ;
	    
	}
    
    @Test
    @DisplayName("UPLOAD FILE TEST 200")
    public void uploadFileOKTest() throws Exception {
    	
    	InputStream fileInputStream = StreamUtils.convertFileToInputStream( new File("file.txt") );
    	final MockMultipartFile file = new MockMultipartFile("file", "file.txt", MediaType.MULTIPART_FORM_DATA_VALUE, fileInputStream);

        mockMvc.perform(multipart("/template/uploadFile")
				.file(file)
				
		)

       .andDo(MockMvcResultHandlers.print())
       
       .andExpect( status().is(200) )
       .andExpect( status().is2xxSuccessful() )

       .andReturn()
	   ;
    	
    }
    
    @Test
    @DisplayName("UPLOAD MULTI FILE TEST 200")
    public void uploadMultiFileOKTest() throws Exception {
    	
    	FileInputStream fileInputStream = StreamUtils.convertFileToFileInputStream( new File("file.txt") );
    	final MockMultipartFile file = new MockMultipartFile("files", "file.txt", MediaType.MULTIPART_FORM_DATA_VALUE, fileInputStream);

        mockMvc.perform(multipart("/template/uploadMultiFile")
				.file(file)
				
		)

       .andDo(MockMvcResultHandlers.print())
       
       .andExpect( status().is(200) )
       .andExpect( status().is2xxSuccessful() )

       .andReturn()
	   ;
    	
    }
    
    @Test
    @DisplayName("DOWNLOAD FILE TEST 200")
    public void downloadFileOKTest() throws Exception {
    	
    	DownloadFileRequest downloadFileRequest = new DownloadFileRequest();
  	    downloadFileRequest.setFilename("file.txt");
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(downloadFileRequest);
    	
        mockMvc.perform(post("/template/downloadFileByFilename")
        		
  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson)
				
		)
        
       .andDo(MockMvcResultHandlers.print())
       
       .andExpect( status().is(200) )
       .andExpect( status().is2xxSuccessful() )
       
       .andReturn()
	   ;
    	
    }
    
    @Test
    @DisplayName("EXPORT USER TEST 200")
    public void exportUserOKTest() throws Exception {
    	
    	UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( USER_ID );
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userByIdRequest);
  	    
  	    ExportUserDto response = new ExportUserDto();
  	    response.setConfigurazione("{\"checksum\":\"oqVbRkGfXtLXPk/T2AdRNaWxSwtVqJNPkDhTisbCyf91uCeH6cMj95k7uCADY3nj\",\"id\":7,\"username\":\"username\",\"password\":\"password\",\"enable\":true,\"groupId\":1,\"details\":{\"id\":272,\"name\":\"name\",\"surname\":\"surname\",\"dataNascita\":\"2000-01-25\",\"eta\":45,\"sesso\":\"M\",\"cf\":\"cf\",\"address\":\"address\",\"phoneNumber\":\"phoneNumber\",\"email\":\"qwerty@asdfgh.com\"}}");
  	    response.setDetail("username_mock-date");
  	    
  	    when( templateFacade.exportUser( userByIdRequest ) ).thenReturn( response );
    	
        mockMvc.perform(post("/template/exportUser")
        		
  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson)
				
		)
        
       .andDo(MockMvcResultHandlers.print())
       
       .andExpect( status().is(200) )
       .andExpect( status().is2xxSuccessful() )
       
       .andReturn()
	   ;
    	
    }
    
    @Test
    @DisplayName("IMPORT USER TEST 200")
    public void importUserOKTest() throws Exception {
    	
		FileInputStream fileInputStream = StreamUtils.convertFileToFileInputStream( new File("file.txt") );
    	final MockMultipartFile file = new MockMultipartFile("file", "userExported.json", MediaType.MULTIPART_FORM_DATA_VALUE, fileInputStream);

        mockMvc.perform(multipart("/template/importUser")
				.file(file)
				
		)

       .andDo(MockMvcResultHandlers.print())
       
       .andExpect( status().is(200) )
       .andExpect( status().is2xxSuccessful() )

       .andReturn()
	   ;
    	
    }
    
    private UsersDto buildUsersDto() {

    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}

    	DetailsDto details = DetailsDto.builder()
    			.id(DETAILS_ID)
    			.name(DETAILS_NAME)
    			.surname(DETAILS_SURNAME)
    			.dataNascita(dataNascita)
    			.eta(DETAILS_ETA)
    			.sesso(DETAILS_SESSO) // org.springframework.dao.DataIntegrityViolationException
    			.cf(DETAILS_CF)
    			.address(DETAILS_ADDRESS)
    			.email(DETAILS_EMAIL)
    			.phoneNumber(DETAILS_PHONE_NUMBER)
    			.build();

    	GrantsDto grant = GrantsDto.builder()
    			.id(GRANT_ID)
    			.code("code")
    			.description("description")
    			.enable(true)
    			.build();

    	List<GrantsDto> grants = new ArrayList<GrantsDto>();

    	grants.add(grant);

    	RolesDto role = RolesDto.builder()
    			.id(ROLE_ID)
    			.code("code")
    			.description("description")
    			.enable(true)
    			.grantList(grants)
    			.build();

    	List<RolesDto> roles = new ArrayList<RolesDto>();

    	roles.add(role);

    	GroupsDto group = GroupsDto.builder()
    			.id(GROUP_ID)
    			.code("code")
    			.description("description")
    			.enable(true)
    			.roleList(roles)
    			.build();

    	UsersDto user = UsersDto.builder()
    			.id(USER_ID)
    			.username(USER_USERNAME)
    			.password(USER_PASSWORD)
    			.enable(true)
    			.details(details)
    			.groupId(GROUP_ID)
    			.build();

    	return user;

    }   

}
