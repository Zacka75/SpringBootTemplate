package my.maven.project.controller;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.ResponseSpec;

import my.maven.project.bean.dto.CreateUserRequest;
import my.maven.project.bean.dto.DetailsRequest;
import my.maven.project.bean.dto.DownloadFileRequest;
import my.maven.project.bean.dto.UpdateUserRequest;
import my.maven.project.bean.dto.UploadMultiFileResponse;
import my.maven.project.bean.dto.UserByIdRequest;
import my.maven.project.bean.dto.UsersDto;
import my.maven.project.config.DataSourceH2ConfigTest;
import my.maven.project.config.DatasourceConfig;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 31 Maggio 2024
 * 
 * CON @SpringBootTest
 * java.lang.IllegalStateException: Failed to load ApplicationContext Caused by: org.springframework.beans.factory.support.BeanDefinitionOverrideException: Invalid bean definition with name 'usersService' defined in class path resource [my/maven/project/config/TestConfig.class]: Cannot register bean definition [Root bean: class [null]; scope=; abstract=false; lazyInit=null; autowireMode=3; dependencyCheck=0; autowireCandidate=true; primary=false; factoryBeanName=testConfig; factoryMethodName=usersService; initMethodName=null; destroyMethodName=(inferred); defined in class path resource [my/maven/project/config/TestConfig.class]] for bean 'usersService': There is already [Root bean: class [null]; scope=; abstract=false; lazyInit=null; autowireMode=3; dependencyCheck=0; autowireCandidate=true; primary=false; factoryBeanName=springJUnit4TestConfig; factoryMethodName=usersService; initMethodName=null; destroyMethodName=(inferred); defined in class path resource [my/maven/project/config/SpringJUnit4TestConfig.class]] bound.
 *
 * java.lang.IllegalStateException: The @PropertyMapping annotation @AutoConfigureWebTestClient cannot be used in combination with the @Component annotation @TestConfiguration
 *
 * org.springframework.beans.factory.NoSuchBeanDefinitionException: No bean named 'webHandler' available
 * 
 * webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT:
 * Caused by: org.springframework.context.ApplicationContextException: Unable to start web server; nested exception is org.springframework.boot.web.context.MissingWebServerFactoryBeanException: No qualifying bean of type 'org.springframework.boot.web.servlet.server.ServletWebServerFactory' available: Unable to start AnnotationConfigServletWebServerApplicationContext due to missing ServletWebServerFactory bean
 *
 * org.springframework.beans.factory.NoSuchBeanDefinitionException: No bean named 'webHandler' available
 * java.lang.IllegalStateException: To use WebTestClient, please add spring-webflux to the test classpath.
 * 
 * java.lang.IllegalArgumentException: 'producer' type is unknown to ReactiveAdapterRegistry:
 * .body(createUserRequest, CreateUserRequest.class) -> .bodyValue(createUserRequest)
 * 
 * 
 * 	@Autowired
 * 	ApplicationContext context;
 * 	
 * 	@Autowired
 * 	WebApplicationContext wac;
 * 	
 * 	@BeforeEach
 *	public void setup() {
 *		this.client = WebTestClient // org.springframework.beans.factory.NoSuchBeanDefinitionException: No bean named 'webHandler' available
 *			.bindToApplicationContext(this.context) // is for application running on Netty
 *			// add Spring Security test Support
 *			.apply(springSecurity())
 *			.configureClient()
 *			.filter(basicAuthentication("user", "password"))
 *			.build();
 *		
 *		this.client = MockMvcWebTestClient.bindToApplicationContext(this.wac).build(); // NOK
 *		
 *		this.client = WebTestClient.bindToServer().baseUrl("http://localhost:8082").build(); // OK
 *		
 *		this.client = WebTestClient.bindToController(new TemplateController()).build(); // No qualifying bean of type 'my.maven.project.facade.TemplateFacade' available: expected at least 1 bean which qualifies as autowire candidate. Dependency annotations: {@org.springframework.beans.factory.annotation.Autowired(required=true)}
 *		this.client = WebTestClient.bindToController(new TemplateController()).configureClient().baseUrl("/test").build();
 *		
 *		this.client = MockMvcWebTestClient.bindToController(new TemplateController()).build(); // java.lang.AssertionError: Status expected:<200 OK> but was:<404 NOT_FOUND>
 *		
 *
 *		this.webClient = WebClient.create("http://localhost:8082");
 *
 *		this.webClient = WebClient.builder()
 *		  .baseUrl("http://" + URL + CONTEXT)
 *		  .defaultCookie("cookieKey", "cookieValue")
 *		  .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE) 
 *		  .defaultUriVariables(Collections.singletonMap("url", "http://localhost:8082"))
 *		  .build();
 *
 *      WebClient.builder()
 *        .baseUrl(_baseUrl(configuration.getEndpoint()))
 *        .filters( filters -> {
 *            filters.add(authentication(configuration));
 *
 *          if (configuration.capturePackets()) {
 *                filters.add(captureRequest());
 *                filters.add(captureResponse());
 *            }
 *        })
 *        .build();
 *		
 *		HttpClient httpClient = HttpClient.create().baseUrl("http://" + URL + CONTEXT)
 *				  .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)
 *				  .responseTimeout(Duration.ofMillis(5000))
 *				  .doOnConnected(conn -> 
 *				     conn.addHandlerLast(new ReadTimeoutHandler(5000, TimeUnit.MILLISECONDS))
 *				         .addHandlerLast(new WriteTimeoutHandler(5000, TimeUnit.MILLISECONDS)));
 *
 *		this.webClient = WebClient.builder()
 *				 .clientConnector(new ReactorClientHttpConnector(httpClient))
 *				 .build();
 *
 *		ResponseEntity<UsersDto> / UsersDto result3 = webClient.get()
 *				.uri("/findUserById?user_id={user_id}", USER_ID).accept(MediaType.APPLICATION_JSON)
 *				.retrieve()
 *  //				.onStatus(HttpStatus::is4xxClientError, response -> {})
 *  //				.onStatus(HttpStatus::is5xxServerError, response -> {})
 *				.toEntity(UsersDto.class) / .bodyToMono(UsersDto.class) / .bodyToFlux(UsersDto.class) / .exchangeToMono(handleResponse())
 *  //				.onErrorResume(e -> Mono.empty())
 *                 .onStatus(httpStatus -> !httpStatus.is2xxSuccessful(), clientResponse -> handleErrorResponse(clientResponse.statusCode()))
 *                  .onErrorResume(Exception.class, e -> Flux.empty()); // Return an empty collection on error
 *				.block() / .blockFirst()
 *				;
 *
 *  webClient.post()
 *      .uri("/employees")
 *      .body(Mono.just(newEmployee), Employee.class)
 *      .retrieve()
 *      .onStatus(HttpStatus::is4xxClientError, response -> {
 *        //logError("Client error occurred");
 *        return Mono.error(new WebClientResponseException
 *          ("Bad Request", response.statusCode().value(), null, null, null));
 *      })
 *      .onStatus(HttpStatus::is5xxServerError, response -> {
 *        //logError("Server error occurred");
 *        return Mono.error(new WebClientResponseException
 *         ("Server Error", response.statusCode().value(), null, null, null));
 *      })
 *      .toEntity(Employee.class);
 *
 *		this.webTestClient.get().uri("/findUserById/user_id/" + USER_ID)
 *		.accept(MediaType.APPLICATION_JSON)
 *		.exchange()
 *		.expectStatus().isOk()
 *		.expectBody(UsersDto.class)
 * //		.expectBody().json("{\"username\":\"username\"}")
 * //		.expectBody().jsonPath("$[0].username").isEqualTo("username")
 *		.returnResult()
 *		;
 *
 *		Mono<UsersDto> response = webClient.get()
 *			    .uri("/findUserById/user_id/{user_id}", USER_ID)
 *			    .exchangeToMono(this::handleResponse)
 *			    ;
 *		
 *		UsersDto usersDto = webClient.get()
 *			    .uri("/findUserById?user_id={user_id}", USER_ID)
 *			    .exchangeToMono(this::handleResponse)
 *			    .block()
 *			    ;
 *		
 *		Mono<ClientResponse> responseMono = webClient.get()
 *			    .uri("/findUserById/user_id/{user_id}", USER_ID)
 *			    .exchange(); // DEPRECATA
 *
 *			responseMono.subscribe(clientResponse2 -> {
 *
 *			  HttpStatus statusCode = clientResponse2.statusCode();  // HTTP Status
 *			  Headers headers = clientResponse2.headers();  // HTTP Headers
 *			  Mono<UsersDto> usersDto2 = clientResponse2.bodyToMono(UsersDto.class);  // Response Body
 *			  // Handle the response, including error handling based on status code
 *			});
 *		
 *	}
 *    
 *    private Mono<UsersDto> handleResponse(ClientResponse response) {
 *
 *        if (response.statusCode().is2xxSuccessful()) {
 *          return response.bodyToMono(UsersDto.class);
 *        } 
 *        else if (response.statusCode().is4xxClientError()) {
 *          // Handle client errors (e.g., 404 Not Found)
 *          return Mono.error(new RuntimeException("User not found"));
 *        } 
 *        else if (response.statusCode().is5xxServerError()) {
 *          // Handle server errors (e.g., 500 Internal Server Error)
 *          return Mono.error(new RuntimeException("Server error"));
 *        } 
 *        else {
 *          // Handle other status codes as needed
 *          return Mono.error(new RuntimeException("Unexpected error"));
 *        }
 *      }
 *      
 *      webClient.post()
 *				.uri("/uploadFile")
 *				.accept(MediaType.APPLICATION_JSON)
 *				.contentType(MediaType.MULTIPART_FORM_DATA)
 *				.header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
 * //			    .body(BodyInserters.fromResource( new FileSystemResource(uploadFile))) // NOK: the request was rejected because no multipart boundary was found
 * 				.body(BodyInserters.fromMultipartData(mimeMultipartData))
 * //			    .body(Mono.just(mimeMultipartData), MultiValueMap.class) // OK
 * //				.retrieve()
 * //				.bodyToMono(UploadMultiFileResponse.class)
 * 			    .exchangeToMono(response -> {
 * 			        if (response.statusCode().equals(HttpStatus.OK)) {
 * //			            return response.bodyToMono(HttpStatus.class).thenReturn(response.statusCode());
 * 			        	return response.bodyToMono(UploadMultiFileResponse.class).thenReturn(response.bodyToMono(UploadMultiFileResponse.class));
 * 			        } else {
 * //			            throw new ServiceException("Error uploading file");
 * 			        	throw new FileNotFoundException("Error uploading file");
 * 			        }
 * 			      })
 * 			    .block();
 * //				;
 * //		} catch(Exception e) {
 * //			
 * //		}
 * 
 * //      java.net.URL url = ClassLoader.getSystemResource("src/main/resources/file.txt");
 *        File file = new File("file.txt");
 *        
 *    	DownloadFileRequest downloadFileRequest = new DownloadFileRequest();
 * //    	downloadFileRequest.setFilename( url.getFile() );
 *    	downloadFileRequest.setFilename( file.getAbsoluteFile().getAbsolutePath() );
 * 
 */
@SpringBootTest(classes = {DatasourceConfig.class, DataSourceH2ConfigTest.class})
@ActiveProfiles("SpringBootTest")
public class UserControllerJUnit5JupiterWebClientTest {
	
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
	
	private static final String URL_CONTEXT = "http://127.0.0.1:8082/Template/template";
	
	private static final String URL_CONTEXT_APIG = "http://127.0.0.1:8080/TemplateAPI/Template/template";
	
    private WebClient webClient;
    
    private WebTestClient webTestClient;
    
    @BeforeEach
    void init() {
    	
    }
    
    @BeforeAll
    static void initAll() {
    	
    }
    
	@BeforeEach
	public void setup() {
		
		this.webClient = WebClient.create(URL_CONTEXT);
		
		this.webTestClient = WebTestClient.bindToServer().baseUrl(URL_CONTEXT).build();
		
	}
    
    @AfterEach
    void tearDown() {
    }

    @AfterAll
    static void tearDownAll() {
    }
    
    @Test
    @DisplayName("FIND ALL USERS TEST 200")
	public void findAllUsersOKTest() throws Exception {
			
		this.webTestClient.get().uri("/findAllUsers")
			.exchange()
			.expectStatus().isOk()
			.expectHeader().contentType(MediaType.APPLICATION_JSON)
		    .expectBody(List.class)
		    .returnResult();
		
		List<UsersDto> users = this.webClient.get()
		    .uri("/findAllUsers")
		    .retrieve()
		    .bodyToMono(List.class)
		    .block()
		    ;
		
		assertEquals(users.size(), 2);
		
		ClientResponse clientResponse = this.webClient.get()
			    .uri("/findAllUsers")
			    .exchange()
			    .block()
			    ;
		
		ResponseSpec responseSpec = this.webClient.get()
			    .uri("/findAllUsers")
			    .retrieve()
			    ;
		
		List<UsersDto> users2 = clientResponse.bodyToMono(List.class).block();
		
		assertEquals(users2.size(), 2);
		
		//Cannot deserialize value of type `java.util.ArrayList<java.lang.Object>` from Object value (token `JsonToken.START_OBJECT`)
//		List<UsersDto> users3 = responseSpec.bodyToFlux(List.class).blockLast();
		
		List<UsersDto> users3 = webClient.get()
//			    .uri("/findUserById?user_id={user_id}", USER_ID)
				.uri("/findAllUsers")
			    .exchangeToMono(this::handleListResponse)
			    .block()
			    ;
		
		assertEquals(users3.size(), 2);
		
	}
    
    private Mono<List<UsersDto>> handleListResponse(ClientResponse response) {

//        if (response.statusCode().is2xxSuccessful()) {
//          return response.bodyToMono(List.class);
//        } 
    	if (response.statusCode().is2xxSuccessful()) {
            return response.bodyToMono(new ParameterizedTypeReference<List<UsersDto>>() {});
        }
        else if (response.statusCode().is4xxClientError()) {
          // Handle client errors (e.g., 404 Not Found)
          return Mono.error(new RuntimeException("User not found"));
        } 
        else if (response.statusCode().is5xxServerError()) {
          // Handle server errors (e.g., 500 Internal Server Error)
          return Mono.error(new RuntimeException("Server error"));
        } 
        else {
          // Handle other status codes as needed
          return Mono.error(new RuntimeException("Unexpected error"));
        }
      }
    
    @Test
    @DisplayName("FIND USER BY ID REQUEST-PARAM TEST 200")
	public void findUserByIdRequestParamOKTest() throws Exception {
    	
		this.webTestClient.get().uri("/findUserById?user_id=" + USER_ID)
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isOk()
			.expectBody(UsersDto.class)
			.returnResult();
		
		UsersDto result = webClient.get()
			.uri("/findUserById?user_id={user_id}", USER_ID)
			.accept(MediaType.APPLICATION_JSON)
			.retrieve()
			.bodyToMono(UsersDto.class)
			.block()
			;
		
		assertEquals(USER_USERNAME, result.getUsername());

	}
    
    @Test
    @DisplayName("FIND USER BY ID REQUEST-PARAM BAD-REQUEST TEST 400")
	public void findUserByIdRequestParamBadRequestTest() throws Exception {
    		    
		this.webTestClient.get().uri("/findUserById?user_id2=")
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isBadRequest()
			;
		
		UsersDto result = null;
		try {
			result = webClient.get()
				.uri("/findUserById?user_id2=", USER_ID)
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
				.bodyToFlux(UsersDto.class)
				.blockFirst()
				;
			
			assertEquals(USER_USERNAME, result.getUsername());
			
		} catch(Exception e) {
			
		}
		
	}
    
    @Test
    @DisplayName("FIND USER BY ID REQUEST-PARAM NOT-FOUND TEST 404")
	public void findUserByIdRequestParamNotFoundTest() throws Exception {
    	
		this.webTestClient.get().uri("/findUserById?user_id=123")
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isNotFound()
			;
		
		ResponseEntity<UsersDto> result = null;
		try {
			result = webClient.get()
				.uri("/findUserById?user_id={user_id}", 123)
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
				.toEntity(UsersDto.class)
				.block()
				;
			
			assertEquals(USER_USERNAME, result.getBody().getUsername());
			assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
			
		} catch(Exception e) {
			
		}
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID PATH-VARIABLE TEST 200")
	public void findUserByIdPathVariableOKTest() throws Exception {
    	
		this.webTestClient.get().uri("/findUserById/user_id/" + USER_ID)
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isOk()
			.expectBody(UsersDto.class)
			.returnResult()
			;
		
		ResponseEntity<UsersDto> result = webClient.get()
			.uri("/findUserById/user_id/{user_id}", USER_ID).accept(MediaType.APPLICATION_JSON)
			.retrieve()
			.toEntity(UsersDto.class)
			.block()
			;
		
		assertEquals(HttpStatus.OK, result.getStatusCode());
		assertEquals(USER_USERNAME, result.getBody().getUsername());

	}
    
    @Test
    @DisplayName("FIND USER BY ID PATH-VARIABLE BAD-REQUEST TEST 400 - 404")
	public void findUserByIdPathVariableBadRequestTest() throws Exception {
    	 	       	
		this.webTestClient.get().uri("/findUserById/user_id2/")
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isNotFound()
			;
		
		UsersDto result = null;
		try {
			result = webClient.get()
				.uri("/findUserById?user_id2=", USER_ID)
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
				.bodyToFlux(UsersDto.class)
				.blockFirst()
				;
		} catch(Exception e) {
			
		}
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID PATH-VARIABLE NOT-FOUND TEST 404")
	public void findUserByIdPathVariableNotFoundTest() throws Exception {
    	
		this.webTestClient.get().uri("/findUserById/user_id/123")
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isNotFound()
			;
		
		UsersDto result = null;
		try {
			result = webClient.get()
				.uri("/findUserById/user_id/{user_id}", 123)
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
				.bodyToMono(UsersDto.class)
				.block()
				;
		} catch(Exception e) {
			
		}
	    
	}
    
    @Test
    @DisplayName("CREATE USER TEST 200")
	public void createUserOKTest() throws Exception {
    	
    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}
        
        DetailsRequest details = DetailsRequest.builder()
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
        
        CreateUserRequest createUserRequest = new CreateUserRequest();
        createUserRequest.setUsername(USER_USERNAME);
        createUserRequest.setPassword(USER_PASSWORD);
        createUserRequest.setGroupId(1L);
        createUserRequest.setEnable(true);
		createUserRequest.setDetails(details);
		
		UsersDto result = null;
		try {
			result = webClient.post()
				.uri("/createUser")
				.bodyValue(createUserRequest)
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
				.bodyToMono(UsersDto.class)
				.block()
				;
		} catch(Exception e) {
			
		}
    	
		this.webTestClient.post().uri("/createUser")
		.accept(MediaType.APPLICATION_JSON)
		.bodyValue(createUserRequest)
		.exchange()
		.expectAll(
			spec -> spec.expectStatus().isOk(),
			spec -> spec.expectHeader().contentType(MediaType.APPLICATION_JSON)
		)
		.expectStatus().isCreated()
		.expectBody(UsersDto.class)
		.returnResult();
		
	}
    
    @Test
    @DisplayName("CREATE USER TO APPROVAZIONI 200")
	public void createUserToApprovazioniOKTest() throws Exception {
    	


	}
    
    @Test
    @DisplayName("UPDATE USER TEST 200")
	public void updateUserOKTest() throws Exception {
    	
    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}
        
        DetailsRequest details = DetailsRequest.builder()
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
        
        UpdateUserRequest updateUserRequest = new UpdateUserRequest();
        updateUserRequest.setId(USER_ID);
        updateUserRequest.setUsername(USER_USERNAME);
        updateUserRequest.setPassword(USER_PASSWORD);
        updateUserRequest.setGroupId(1L);
        updateUserRequest.setEnable(true);
		updateUserRequest.setDetails(details);
		
		UsersDto result = null;
		try {
			result = webClient.put()
				.uri("/updateUser")
				.bodyValue(updateUserRequest)
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
				.bodyToMono(UsersDto.class)
				.block()
				;
		} catch(Exception e) {
			
		}
    	
		this.webTestClient.put().uri("/updateUser")
		.accept(MediaType.APPLICATION_JSON)
		.bodyValue(updateUserRequest)
		.exchange()
		.expectAll(
			spec -> spec.expectStatus().isOk(),
			spec -> spec.expectHeader().contentType(MediaType.APPLICATION_JSON)
		)
		.expectBody(UsersDto.class)
		.returnResult();

	}
    
    @Test
    @DisplayName("DELETE USER BY ID TEST 200")
	public void deleteUserByIdOKTest() throws Exception {
    	
		this.webTestClient.delete().uri("/deleteUserById?user_id=" + 10)
		.accept(MediaType.APPLICATION_JSON)
		.exchange()
		.expectStatus().isOk()
		.expectBody(Void.class) // .expectBody().isEmpty()
		;
		
		webClient.delete()
		    .uri("/deleteUserById?user_id={user_id}", USER_ID + 10)
		    .exchangeToMono(this::handleListResponse)
		    .block()
		    ;

	} 
    
    @Test
    @DisplayName("DELETE UTENTE BY ID REQUEST-PARAM BAD REQUEST TEST 400")
	public void deleteUserByIdRequestParamBadRequestTest() throws Exception {
    	   	
		this.webTestClient.delete().uri("/deleteUserById?user_id2=")
		.accept(MediaType.APPLICATION_JSON)
		.exchange()
		.expectStatus().isBadRequest()
		.expectBody(Void.class)
		;
		
		try {
			this.webClient.delete()
			    .uri("/deleteUserById?user_id2=", USER_ID)
			    .exchangeToMono(this::handleListResponse)
			    .block()
			    ;
		} catch(Exception e) {
			
		}
	    
	}
    
    @Test
    @DisplayName("DELETE UTENTE BY ID REQUEST-PARAM NOT FOUND TEST 404 -> 204")
	public void deleteUserByIdRequestParamNotFoundTest() throws Exception {
    	
		this.webTestClient.delete().uri("/deleteUserById?user_id=123")
		.accept(MediaType.APPLICATION_JSON)
		.exchange()
		.expectStatus().isNotFound()
		.expectBody(Void.class)
		;
		
		try {
			this.webClient.delete()
			    .uri("/deleteUserById?user_id={user_id}", 123)
			    .exchangeToMono(this::handleListResponse)
			    .block()
			    ;
		} catch(Exception e) {
			
		}
	    
	}
    
    @Test
    @DisplayName("UPLOAD FILE TEST 200")
    public void uploadFileOKTest() throws Exception {
    	
    	File uploadFile = new File("file.txt");

    	MultipartBodyBuilder multipartBodyBuilder = new MultipartBodyBuilder();
    	multipartBodyBuilder.part("file", new FileSystemResource(uploadFile));

    	MultiValueMap<String, HttpEntity<?>> mimeMultipartData = multipartBodyBuilder.build();
    	
		this.webTestClient.post().uri("/uploadFile")
		.accept(MediaType.APPLICATION_JSON)
		.contentType(MediaType.MULTIPART_FORM_DATA)
		.body( BodyInserters.fromMultipartData( mimeMultipartData ) )
		.exchange()
		.expectAll(
			spec -> spec.expectStatus().isOk(),
			spec -> spec.expectHeader().contentType(MediaType.APPLICATION_JSON)
		)
		.expectStatus().isOk()
		.expectBody(UploadMultiFileResponse.class)
		.returnResult();
		
		UploadMultiFileResponse result = webClient.post()
				.uri("/uploadFile")
				.accept(MediaType.APPLICATION_JSON)
				.contentType(MediaType.MULTIPART_FORM_DATA)
				.header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
				.body(BodyInserters.fromMultipartData(mimeMultipartData))
				.retrieve()
				.bodyToMono(UploadMultiFileResponse.class)
			    .block();
			
    }
    
    @Test
    @DisplayName("UPLOAD MULTI FILE TEST 200")
    public void uploadMultiFileOKTest() throws Exception {
    	
    	File uploadFile = new File("file.txt");

    	MultipartBodyBuilder multipartBodyBuilder = new MultipartBodyBuilder();
    	multipartBodyBuilder.part("files", new FileSystemResource(uploadFile));
    	multipartBodyBuilder.part("files", new FileSystemResource(uploadFile));

    	MultiValueMap<String, HttpEntity<?>> mimeMultipartData = multipartBodyBuilder.build();
    	
		this.webTestClient.post().uri("/uploadMultiFile")
		.accept(MediaType.APPLICATION_JSON)
		.contentType(MediaType.MULTIPART_FORM_DATA)
		.body( BodyInserters.fromMultipartData( mimeMultipartData ) )
		.exchange()
		.expectAll(
			spec -> spec.expectStatus().isOk(),
			spec -> spec.expectHeader().contentType(MediaType.APPLICATION_JSON)
		)
		.expectStatus().isOk()
		.expectBody(UploadMultiFileResponse.class)
		.returnResult();
		
		UploadMultiFileResponse result = webClient.post()
				.uri("/uploadMultiFile")
				.accept(MediaType.APPLICATION_JSON)
				.contentType(MediaType.MULTIPART_FORM_DATA)
				.header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
			    .body(Mono.just(mimeMultipartData), MultiValueMap.class)
				.retrieve()
				.bodyToMono(UploadMultiFileResponse.class)
			    .block();
    	
    }
    
    @Test
    @DisplayName("DOWNLOAD FILE TEST 200")
    public void downloadFileOKTest() throws Exception {
    	
        File file = new File("file.txt");
        
    	DownloadFileRequest downloadFileRequest = new DownloadFileRequest();
    	downloadFileRequest.setFilename( file.getAbsoluteFile().getAbsolutePath() );
  	    
		this.webTestClient.post().uri("/downloadFileByFilename")
		.accept(MediaType.APPLICATION_JSON)
		.contentType(MediaType.APPLICATION_JSON)
		.bodyValue(downloadFileRequest)
		.exchange()
		.expectAll(
			spec -> spec.expectStatus().isOk(),
			spec -> spec.expectHeader().contentType(MediaType.TEXT_PLAIN)
		)
		.expectStatus().isOk()
		.expectBody(Resource.class)
		.returnResult();
		
		Flux<DataBuffer> dataBufferFlux = this.webClient.post().uri("/downloadFileByFilename")
		.accept(MediaType.APPLICATION_JSON)
		.contentType(MediaType.APPLICATION_JSON)
		.bodyValue(downloadFileRequest)
		.retrieve()
		.bodyToFlux(DataBuffer.class);
		
		Path path = Paths.get("downloaded_file.txt");
		
		DataBufferUtils.write(dataBufferFlux, path).block();
    	
    }
    
    @Test
    @DisplayName("EXPORT USER TEST 200")
    public void exportUserOKTest() throws Exception {
    	
    	UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( USER_ID );
  	    
		this.webTestClient.post().uri("/exportUser")
		.accept(MediaType.APPLICATION_JSON)
		.contentType(MediaType.APPLICATION_JSON)
		.bodyValue(userByIdRequest)
		.exchange()
		.expectAll(
			spec -> spec.expectStatus().isOk(),
			spec -> spec.expectHeader().contentType(MediaType.APPLICATION_OCTET_STREAM)
		)
		.expectStatus().isOk()
		.expectBody(Resource.class)
		.returnResult();
		
		Flux<DataBuffer> dataBufferFlux = this.webClient.post().uri("/exportUser")
		.accept(MediaType.APPLICATION_JSON)
		.contentType(MediaType.APPLICATION_JSON)
		.bodyValue(userByIdRequest)
		.retrieve()
		.bodyToFlux(DataBuffer.class);
		
		Path path = Paths.get("exported_user.json");
		
		DataBufferUtils.write(dataBufferFlux, path, StandardOpenOption.CREATE).block();
    	
    }
    
    @Test
    @DisplayName("IMPORT USER TEST 200")
    public void importUserOKTest() throws Exception {
    	
    	File uploadFile = new File("exported_user.json");
    	
    	MultipartBodyBuilder multipartBodyBuilder = new MultipartBodyBuilder();
    	multipartBodyBuilder.part("file", new FileSystemResource(uploadFile), MediaType.APPLICATION_JSON).filename("exported_user.json");

    	MultiValueMap<String, HttpEntity<?>> mimeMultipartData = multipartBodyBuilder.build();
    	
		UploadMultiFileResponse result = webClient.post()
			.uri("/importUser")
			.accept(MediaType.APPLICATION_JSON)
			.contentType(MediaType.MULTIPART_FORM_DATA)
			.header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
			.body(BodyInserters.fromMultipartData(mimeMultipartData))
			.retrieve()
			.bodyToMono(UploadMultiFileResponse.class)
		    .block();

		this.webTestClient.post().uri("/importUser")
		.accept(MediaType.APPLICATION_JSON)
		.contentType(MediaType.MULTIPART_FORM_DATA)
		.body( BodyInserters.fromMultipartData( mimeMultipartData ) )
		.exchange()
		.expectAll(
			spec -> spec.expectStatus().isOk(),
			spec -> spec.expectHeader().contentType(MediaType.APPLICATION_JSON)
		)
		.expectStatus().isOk()
		.expectBody(UploadMultiFileResponse.class)
		.returnResult();
		
    }
    
}
