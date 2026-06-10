package my.maven.project.controller;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Order;
//import org.junit.jupiter.api.RepeatedTest;
//import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import my.maven.project.bean.dto.CreateUserRequest;
import my.maven.project.bean.dto.DetailsRequest;
import my.maven.project.bean.dto.DownloadFileRequest;
import my.maven.project.bean.dto.UpdateUserRequest;
import my.maven.project.bean.dto.UploadMultiFileResponse;
import my.maven.project.bean.dto.UserByIdRequest;
import my.maven.project.bean.dto.UsersDto;
import my.maven.project.utils.StreamUtils;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 17 Maggio 2024
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
public class UserControllerJUnit5JupiterRestTemplateTest {
	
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
	
	@Autowired
	private RestTemplate restTemplate;
	
    private TestRestTemplate testRestTemplate;
    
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
	public void findAllUsersOKTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes); 
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<String>(headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			ResponseEntity<List> response1 = restTemplate.getForEntity(URL_CONTEXT + "/findAllUsers", List.class);
			
			List<UsersDto> response2 = restTemplate.getForObject(URL_CONTEXT + "/findAllUsers", List.class, entity);
			
			ResponseEntity<List> response3 = restTemplate.exchange(URL_CONTEXT + "/findAllUsers", HttpMethod.GET, entity, List.class);
			
			ResponseEntity<List> response4 = testRestTemplate.getForEntity(URL_CONTEXT + "/findAllUsers", List.class, entity);
			
			List<UsersDto> response5 = testRestTemplate.getForObject(URL_CONTEXT + "/findAllUsers", List.class, entity);
			
			ResponseEntity<List> response6 = testRestTemplate.exchange(URL_CONTEXT + "/findAllUsers", HttpMethod.GET, entity, List.class);
			
			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals(false, response2.isEmpty());
			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.OK, response4.getStatusCode());
			assertEquals(false, response5.isEmpty());
			assertEquals(HttpStatus.OK, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("findAllUsersOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    /**
     * Resolved [org.springframework.web.HttpMediaTypeNotSupportedException: Content type '' not supported]
     * 
     * @throws Exception
     */
    @Test
    @DisplayName("FIND USER TEST")
	public void findUserTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( USER_ID );

  	    HttpEntity<UserByIdRequest> entity = new HttpEntity<UserByIdRequest>(userByIdRequest, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
//			ResponseEntity<UsersDto> response1 = restTemplate.getForEntity(URL_CONTEXT + "/findUser", UsersDto.class, entity); // UnsupportedMediaType: 415 : [no body]
			
//			UsersDto response2 = restTemplate.getForObject(URL_CONTEXT + "/findUser", UsersDto.class, entity); // UnsupportedMediaType: 415 : [no body]
			
			// java.lang.IllegalArgumentException: The HTTP header line [content Type: application/json] does not conform to RFC 7230 and has been ignored.
			// org.springframework.web.client.HttpClientErrorException$BadRequest: 400 : "<!doctype html><html lang="en"><head><title>HTTP Status 400 – Bad Request</title><style type="text/css">body {font-family:Tahoma,Arial,sans-serif;} h1, h2, h3, b {color:white;background-color:#525D76;} h1 {font-size:22px;} h2 {font-size:16px;} h3 {font-size:14px;} p {font-size:12px;} a {color:black;} .line {height:1px;background-color:#525D76;border:none;}</style></head><body><h1>HTTP Status 400 – Bad Request</h1><hr class="line" /><p><b>Type</b> Exception Report</p><p><b>Message</b> The HTTP header line [content Type: application&#47;json] does not conform to RFC 7230 and has been ignored.</p><p><b>Description</b> The server cannot or will not process the request due to something that is perceived to be a client error (e.g., malformed request syntax, invalid request message framing, or deceptive request routing).</p><p><b>Exception</b></p><pre>java.lang.IllegalArgumentException: The HTTP header line [content Type: application&#47;json] does not conform to RFC 7230 and has been ignored.<EOL>?org.apache.coyote.http11.Http11InputBuffer.skipLine(Http11InputBuffer.java:1072)<EOL>?org.apache.coyote.http11.Http11InputBuffer.parseHeader(Http11InputBuffer.java:922)<EOL>?org.apache.coyote.http11.Http11InputBuffer.parseHeaders(Http11InputBuffer.java:604)<EOL>?org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:294)<EOL>?org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:65)<EOL>?org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:890)<EOL>?org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:1743)<EOL>?org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:49)<EOL>?org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1191)<EOL>?org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:659)<EOL>?org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:61)<EOL>?java.lang.Thread.run(Thread.java:750)<EOL></pre><p><b>Note</b> The full stack trace of the root cause is available in the server logs.</p><hr class="line" /><h3>Apache Tomcat/9.0.63</h3></body></html>"
//			ResponseEntity<UsersDto> response3 = restTemplate.exchange(URL_CONTEXT + "/findUser", HttpMethod.GET, entity, UsersDto.class); // HttpClientErrorException$BadRequest: 400 : [no body]
			
			ResponseEntity<UsersDto> response4 = testRestTemplate.getForEntity(URL_CONTEXT + "/findUser", UsersDto.class, entity);
			
			UsersDto response5 = testRestTemplate.getForObject(URL_CONTEXT + "/findUser", UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response6 = testRestTemplate.exchange(URL_CONTEXT + "/findUser", HttpMethod.GET, entity, UsersDto.class);
			
//			assertEquals(HttpStatus.OK, response1.getStatusCode());
//			assertEquals(Integer.getInteger("0"), response1.getBody().getResultCode());
//			assertEquals(null, response2.getResultCode());
//			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.UNSUPPORTED_MEDIA_TYPE, response4.getStatusCode());
			assertEquals(null, response5);
			assertEquals(HttpStatus.BAD_REQUEST, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("findUserTest: " + e);
			assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("FIND USER BAD-REQUEST TEST 400")
	public void findUserBadRequestTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
  	    HttpEntity<UserByIdRequest> entity = new HttpEntity<UserByIdRequest>(null, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
//			ResponseEntity<UsersDto> response1 = restTemplate.getForEntity(URL_CONTEXT + "/findUser", UsersDto.class, entity); // UnsupportedMediaType: 415 : [no body]
			
//			UsersDto response2 = restTemplate.getForObject(URL_CONTEXT + "/findUser", UsersDto.class, entity); // UnsupportedMediaType: 415 : [no body]
			
			// java.lang.IllegalArgumentException: The HTTP header line [content Type: application/json] does not conform to RFC 7230 and has been ignored.
			// org.springframework.web.client.HttpClientErrorException$BadRequest: 400 : "<!doctype html><html lang="en"><head><title>HTTP Status 400 – Bad Request</title><style type="text/css">body {font-family:Tahoma,Arial,sans-serif;} h1, h2, h3, b {color:white;background-color:#525D76;} h1 {font-size:22px;} h2 {font-size:16px;} h3 {font-size:14px;} p {font-size:12px;} a {color:black;} .line {height:1px;background-color:#525D76;border:none;}</style></head><body><h1>HTTP Status 400 – Bad Request</h1><hr class="line" /><p><b>Type</b> Exception Report</p><p><b>Message</b> The HTTP header line [content Type: application&#47;json] does not conform to RFC 7230 and has been ignored.</p><p><b>Description</b> The server cannot or will not process the request due to something that is perceived to be a client error (e.g., malformed request syntax, invalid request message framing, or deceptive request routing).</p><p><b>Exception</b></p><pre>java.lang.IllegalArgumentException: The HTTP header line [content Type: application&#47;json] does not conform to RFC 7230 and has been ignored.<EOL>?org.apache.coyote.http11.Http11InputBuffer.skipLine(Http11InputBuffer.java:1072)<EOL>?org.apache.coyote.http11.Http11InputBuffer.parseHeader(Http11InputBuffer.java:922)<EOL>?org.apache.coyote.http11.Http11InputBuffer.parseHeaders(Http11InputBuffer.java:604)<EOL>?org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:294)<EOL>?org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:65)<EOL>?org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:890)<EOL>?org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:1743)<EOL>?org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:49)<EOL>?org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1191)<EOL>?org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:659)<EOL>?org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:61)<EOL>?java.lang.Thread.run(Thread.java:750)<EOL></pre><p><b>Note</b> The full stack trace of the root cause is available in the server logs.</p><hr class="line" /><h3>Apache Tomcat/9.0.63</h3></body></html>"
//			ResponseEntity<UsersDto> response3 = restTemplate.exchange(URL_CONTEXT + "/findUser", HttpMethod.GET, entity, UsersDto.class); // HttpClientErrorException$BadRequest: 400 : [no body]
			
			ResponseEntity<UsersDto> response4 = testRestTemplate.getForEntity(URL_CONTEXT + "/findUser", UsersDto.class, entity);
			
			UsersDto response5 = testRestTemplate.getForObject(URL_CONTEXT + "/findUser", UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response6 = testRestTemplate.exchange(URL_CONTEXT + "/findUser", HttpMethod.GET, entity, UsersDto.class);
			
//			assertEquals(HttpStatus.OK, response1.getStatusCode());
//			assertEquals(Integer.getInteger("0"), response1.getBody().getResultCode());
//			assertEquals(null, response2.getResultCode());
//			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.UNSUPPORTED_MEDIA_TYPE, response4.getStatusCode());
			assertEquals(null, response5);
			assertEquals(HttpStatus.BAD_REQUEST, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("findUserBadRequestTest: " + e);
			assertEquals(true, false);
		}
	    
	}
    
    @Test
    @DisplayName("FIND USER NOT-FOUND TEST 404")
	public void findUserNotFoundTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( 123L );

  	    HttpEntity<UserByIdRequest> entity = new HttpEntity<UserByIdRequest>(userByIdRequest, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
//			ResponseEntity<UsersDto> response1 = restTemplate.getForEntity(URL_CONTEXT + "/findUser", UsersDto.class, entity); // UnsupportedMediaType: 415 : [no body]
//			
//			UsersDto response2 = restTemplate.getForObject(URL_CONTEXT + "/findUser", UsersDto.class, entity); // UnsupportedMediaType: 415 : [no body]
//			
//			ResponseEntity<UsersDto> response3 = restTemplate.exchange(URL_CONTEXT + "/findUser", HttpMethod.GET, entity, UsersDto.class); // HttpClientErrorException$BadRequest: 400 : [no body]
			
			ResponseEntity<UsersDto> response4 = testRestTemplate.getForEntity(URL_CONTEXT + "/findUser", UsersDto.class, entity);
			
			UsersDto response5 = testRestTemplate.getForObject(URL_CONTEXT + "/findUser", UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response6 = testRestTemplate.exchange(URL_CONTEXT + "/findUser", HttpMethod.GET, entity, UsersDto.class);
			
//			assertEquals(HttpStatus.OK, response1.getStatusCode());
//			assertEquals(Integer.getInteger("0"), response1.getBody().getResultCode());
//			assertEquals(null, response2);
//			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.UNSUPPORTED_MEDIA_TYPE, response4.getStatusCode());
			assertEquals(null, response5);
			assertEquals(HttpStatus.BAD_REQUEST, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("findUserNotFoundTest: " + e);
			assertEquals(true, false);
		}
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID REQUEST-PARAM TEST 200")
	public void findUserByIdRequestParamRestTemplateTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<String> entity = new HttpEntity<String>(headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			ResponseEntity<UsersDto> response1 = restTemplate.getForEntity(URL_CONTEXT + "/findUserById?user_id=" + USER_ID, UsersDto.class, entity);
			
			UsersDto response2 = restTemplate.getForObject(URL_CONTEXT + "/findUserById?user_id=" + USER_ID, UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response3 = restTemplate.exchange(URL_CONTEXT + "/findUserById?user_id=" + USER_ID, HttpMethod.GET, entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response4 = testRestTemplate.getForEntity(URL_CONTEXT + "/findUserById?user_id=" + USER_ID, UsersDto.class, entity);
			
			UsersDto response5 = testRestTemplate.getForObject(URL_CONTEXT + "/findUserById?user_id=" + USER_ID, UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response6 = testRestTemplate.exchange(URL_CONTEXT + "/findUserById?user_id=" + USER_ID, HttpMethod.GET, entity, UsersDto.class);
			
			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals("username", response1.getBody().getUsername());
			assertEquals("username", response2.getUsername());
			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.OK, response4.getStatusCode());
			assertEquals("username", response5.getUsername());
			assertEquals(HttpStatus.OK, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("findUserByIdRequestParamOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("FIND USER BY ID REQUEST-PARAM BAD-REQUEST 400")
	public void findUserByIdRequestParamBadRequestTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<String> entity = new HttpEntity<String>(headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
//			ResponseEntity<UsersDto> response1 = restTemplate.getForEntity(URL_CONTEXT + "/findUserById?user_id2=", UsersDto.class, entity);
//			
//			UsersDto response2 = restTemplate.getForObject(URL_CONTEXT + "/findUserById?user_id2=", UsersDto.class, entity);
//			
//			ResponseEntity<UsersDto> response3 = restTemplate.exchange(URL_CONTEXT + "/findUserById?user_id2=", HttpMethod.GET, entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response4 = testRestTemplate.getForEntity(URL_CONTEXT + "/findUserById?user_id2=", UsersDto.class, entity);
			
			UsersDto response5 = testRestTemplate.getForObject(URL_CONTEXT + "/findUserById?user_id2=", UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response6 = testRestTemplate.exchange(URL_CONTEXT + "/findUserById?user_id2=", HttpMethod.GET, entity, UsersDto.class);
			
//			assertEquals(HttpStatus.OK, response1.getStatusCode());
//			assertEquals("username", response1.getBody().getUsername());
//			assertEquals("username", response2.getUsername());
//			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.BAD_REQUEST, response4.getStatusCode());
			assertEquals(null, response5);
			assertEquals(HttpStatus.BAD_REQUEST, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("findUserByIdRequestParamBadRequestTest: " + e);
			assertEquals(true, false);
		}
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID REQUEST-PARAM NOT-FOUND 404")
	public void findUserByIdRequestParamNotFoundTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<String> entity = new HttpEntity<String>(headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
//			ResponseEntity<UsersDto> response1 = restTemplate.getForEntity(URL_CONTEXT + "/findUserById?user_id=123", UsersDto.class, entity);
//			
//			UsersDto response2 = restTemplate.getForObject(URL_CONTEXT + "/findUserById?user_id=123", UsersDto.class, entity);
//			
//			ResponseEntity<UsersDto> response3 = restTemplate.exchange(URL_CONTEXT + "/findUserById?user_id=123", HttpMethod.GET, entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response4 = testRestTemplate.getForEntity(URL_CONTEXT + "/findUserById?user_id=123", UsersDto.class, entity);
			
			UsersDto response5 = testRestTemplate.getForObject(URL_CONTEXT + "/findUserById?user_id=123", UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response6 = testRestTemplate.exchange(URL_CONTEXT + "/findUserById?user_id=123", HttpMethod.GET, entity, UsersDto.class);
			
//			assertEquals(HttpStatus.OK, response1.getStatusCode());
//			assertEquals("username", response1.getBody().getUsername());
//			assertEquals("username", response2.getUsername());
//			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.NOT_FOUND, response4.getStatusCode());
			assertEquals(null, response5.getUsername());
			assertEquals(HttpStatus.NOT_FOUND, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("findUserByIdRequestParamNotFoundTest: " + e);
			assertEquals(true, false);
		}
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID PATH-VARIABLE TEST 200")
	public void findUserByIdPathVariableOKTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<String> entity = new HttpEntity<String>(headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			ResponseEntity<UsersDto> response1 = restTemplate.getForEntity(URL_CONTEXT + "/findUserById/user_id/" + USER_ID, UsersDto.class, entity);
			
			UsersDto response2 = restTemplate.getForObject(URL_CONTEXT + "/findUserById/user_id/" + USER_ID, UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response3 = restTemplate.exchange(URL_CONTEXT + "/findUserById/user_id/" + USER_ID, HttpMethod.GET, entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response4 = testRestTemplate.getForEntity(URL_CONTEXT + "/findUserById/user_id/" + USER_ID, UsersDto.class, entity);
			
			UsersDto response5 = testRestTemplate.getForObject(URL_CONTEXT + "/findUserById/user_id/" + USER_ID, UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response6 = testRestTemplate.exchange(URL_CONTEXT + "/findUserById/user_id/" + USER_ID, HttpMethod.GET, entity, UsersDto.class);
			
			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals("username", response1.getBody().getUsername());
			assertEquals("username", response2.getUsername());
			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.OK, response4.getStatusCode());
			assertEquals("username", response5.getUsername());
			assertEquals(HttpStatus.OK, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("findUserByIdPathVariableOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("FIND USER BY ID PATH-VARIABLE BAD-REQUEST 400 - 404")
	public void findUserByIdPathVariableBadRequestTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<String> entity = new HttpEntity<String>(headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
//			ResponseEntity<UsersDto> response1 = restTemplate.getForEntity(URL_CONTEXT + "/findUserById/user_id2/", UsersDto.class, entity);
//			
//			UsersDto response2 = restTemplate.getForObject(URL_CONTEXT + "/findUserById/user_id2/", UsersDto.class, entity);
//			
//			ResponseEntity<UsersDto> response3 = restTemplate.exchange(URL_CONTEXT + "/findUserById/user_id2/", HttpMethod.GET, entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response4 = testRestTemplate.getForEntity(URL_CONTEXT + "/findUserById/user_id2/", UsersDto.class, entity);
			
			UsersDto response5 = testRestTemplate.getForObject(URL_CONTEXT + "/findUserById/user_id2/", UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response6 = testRestTemplate.exchange(URL_CONTEXT + "/findUserById/user_id2/", HttpMethod.GET, entity, UsersDto.class);
			
//			assertEquals(HttpStatus.OK, response1.getStatusCode());
//			assertEquals("username", response1.getBody().getUsername());
//			assertEquals("username", response2.getUsername());
//			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.NOT_FOUND, response4.getStatusCode());
			assertEquals(null, response5);
			assertEquals(HttpStatus.NOT_FOUND, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("findUserByIdPathVariableBadRequestTest: " + e);
			assertEquals(true, false);
		}
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID PATH-VARIABLE NOT-FOUND 404")
	public void findUserByIdPathVariableNotFoundTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<String> entity = new HttpEntity<String>(headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
//			ResponseEntity<UsersDto> response1 = restTemplate.getForEntity(URL_CONTEXT + "/findUserById/user_id/123", UsersDto.class, entity);
//			
//			UsersDto response2 = restTemplate.getForObject(URL_CONTEXT + "/findUserById/user_id/123", UsersDto.class, entity);
//			
//			ResponseEntity<UsersDto> response3 = restTemplate.exchange(URL_CONTEXT + "/findUserById/user_id/123", HttpMethod.GET, entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response4 = testRestTemplate.getForEntity(URL_CONTEXT + "/findUserById/user_id/123", UsersDto.class, entity);
			
			UsersDto response5 = testRestTemplate.getForObject(URL_CONTEXT + "/findUserById/user_id/123", UsersDto.class, entity);
			
			ResponseEntity<UsersDto> response6 = testRestTemplate.exchange(URL_CONTEXT + "/findUserById/user_id/123", HttpMethod.GET, entity, UsersDto.class);
			
//			assertEquals(HttpStatus.OK, response1.getStatusCode());
//			assertEquals("username", response1.getBody().getUsername());
//			assertEquals("username", response2.getUsername());
//			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.NOT_FOUND, response4.getStatusCode());
			assertEquals(null, response5.getUsername());
			assertEquals(HttpStatus.NOT_FOUND, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("findUserByIdPathVariableNotFoundTest: " + e);
			assertEquals(true, false);
		}
	    
	}
    
    @Test
    @DisplayName("CREATE USER TEST 200")
	public void createUserOKTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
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

        HttpEntity<CreateUserRequest> entity = new HttpEntity<CreateUserRequest>(createUserRequest, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			ResponseEntity<UsersDto> response1 = restTemplate.postForEntity(URL_CONTEXT + "/createUser", entity, UsersDto.class);
			
			UsersDto response2 = restTemplate.postForObject(URL_CONTEXT + "/createUser", entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response3 = restTemplate.exchange(URL_CONTEXT + "/createUser", HttpMethod.POST, entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response4 = testRestTemplate.postForEntity(URL_CONTEXT + "/createUser", entity, UsersDto.class);
			
			UsersDto response5 = testRestTemplate.postForObject(URL_CONTEXT + "/createUser", entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response6 = testRestTemplate.exchange(URL_CONTEXT + "/createUser", HttpMethod.POST, entity, UsersDto.class);

			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals(USER_USERNAME, response1.getBody().getUsername());
			assertEquals(USER_USERNAME, response2.getUsername());
			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.OK, response4.getStatusCode());
			assertEquals(USER_USERNAME, response5.getUsername());
			assertEquals(HttpStatus.OK, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("createUserOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("CREATE USER TO APPROVAZIONI TEST 200")
	public void createUserToApprovazioniOKTest() throws Exception {
    	
		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        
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

        HttpEntity<CreateUserRequest> entity = new HttpEntity<CreateUserRequest>(createUserRequest, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			ResponseEntity<Boolean> response1 = restTemplate.postForEntity(URL_CONTEXT + "/createUserToApprovazioni", entity, Boolean.class);
			
			Boolean response2 = restTemplate.postForObject(URL_CONTEXT + "/createUserToApprovazioni", entity, Boolean.class);
			
			ResponseEntity<Boolean> response3 = restTemplate.exchange(URL_CONTEXT + "/createUserToApprovazioni", HttpMethod.POST, entity, Boolean.class);
			
			ResponseEntity<Boolean> response4 = testRestTemplate.postForEntity(URL_CONTEXT + "/createUserToApprovazioni", entity, Boolean.class);
			
			Boolean response5 = testRestTemplate.postForObject(URL_CONTEXT + "/createUserToApprovazioni", entity, Boolean.class);
			
			ResponseEntity<Boolean> response6 = testRestTemplate.exchange(URL_CONTEXT + "/createUserToApprovazioni", HttpMethod.POST, entity, Boolean.class);

			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals(true, response1.getBody());
			assertEquals(true, response2);
			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.OK, response4.getStatusCode());
			assertEquals(true, response5);
			assertEquals(HttpStatus.OK, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("createUserToApprovazioniOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("UPDATE USER TEST 200")
	public void updateUserOKTest() throws Exception {
    	
		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        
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
        updateUserRequest.setId( USER_ID );
        updateUserRequest.setUsername(USER_USERNAME);
        updateUserRequest.setPassword(USER_PASSWORD);
        updateUserRequest.setGroupId(1L);
        updateUserRequest.setEnable(true);
		updateUserRequest.setDetails(details);

        HttpEntity<UpdateUserRequest> entity = new HttpEntity<UpdateUserRequest>(updateUserRequest, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			restTemplate.put(URL_CONTEXT + "/updateUser", entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response1 = restTemplate.exchange(URL_CONTEXT + "/updateUser", HttpMethod.PUT, entity, UsersDto.class);
			
			testRestTemplate.put(URL_CONTEXT + "/updateUser", entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response2 = testRestTemplate.exchange(URL_CONTEXT + "/updateUser", HttpMethod.PUT, entity, UsersDto.class);

			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals(USER_USERNAME, response1.getBody().getUsername());
			assertEquals(HttpStatus.OK, response2.getStatusCode());
			assertEquals(USER_USERNAME, response2.getBody().getUsername());

		} catch (Exception e) {
			System.err.println("updateUserOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    /**
     * 
     * Resolved [org.springframework.web.HttpMediaTypeNotSupportedException: Content type '' not supported]
     * 
     * @throws Exception
     */
    @Test
    @DisplayName("DELETE USER TEST 200")
	public void deleteUserOKTest() throws Exception {
    	
		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.add("Content-Type", "application/json");
        
        UserByIdRequest userByIdRequest = new UserByIdRequest();
        userByIdRequest.setUserId(10L);

        HttpEntity<UserByIdRequest> entity = new HttpEntity<UserByIdRequest>(userByIdRequest, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
//			restTemplate.delete(URL_CONTEXT + "/deleteUser", entity, UsersDto.class); 
			
//			ResponseEntity<UsersDto> response1 = restTemplate.exchange(URL_CONTEXT + "/deleteUser", HttpMethod.DELETE, entity, UsersDto.class);
			
			testRestTemplate.delete(URL_CONTEXT + "/deleteUser", entity, UsersDto.class); // 415 UNSUPPORTED_MEDIA_TYPE
			
			ResponseEntity<UsersDto> response2 = testRestTemplate.exchange(URL_CONTEXT + "/deleteUser", HttpMethod.DELETE, entity, UsersDto.class);

//			assertEquals(HttpStatus.NO_CONTENT, response1.getStatusCode());
			assertEquals(HttpStatus.NOT_FOUND, response2.getStatusCode());

		} catch (Exception e) {
			System.err.println("deleteUserOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    @ParameterizedTest(name = "DELETE USER BY ID {0} REQUEST-PARAM TEST")
    @ValueSource(ints = { 10 })
	public void deleteUserByIdRequestParamTest(long idUser) throws Exception {
    	
		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.add("Content-Type", "application/json");

        HttpEntity<String> entity = new HttpEntity<String>(headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			restTemplate.delete(URL_CONTEXT + "/deleteUserById?user_id=" + idUser, entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response1 = restTemplate.exchange(URL_CONTEXT + "/deleteUserById?user_id=" + idUser, HttpMethod.DELETE, entity, UsersDto.class);
			
			testRestTemplate.delete(URL_CONTEXT + "/deleteUserById?user_id=" + idUser, entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response2 = testRestTemplate.exchange(URL_CONTEXT + "/deleteUserById?user_id=" + idUser, HttpMethod.DELETE, entity, UsersDto.class);

			assertEquals(HttpStatus.NO_CONTENT, response1.getStatusCode());
			assertEquals(HttpStatus.NO_CONTENT, response2.getStatusCode());

		} catch (Exception e) {
			System.err.println("deleteUserByIdRequestParamTest: " + e);
			assertEquals(true, false);
		}

	} 
    
    @Test
    @DisplayName("DELETE UTENTE BY ID REQUEST-PARAM BAD REQUEST 400")
	public void deleteUserByIdRequestParamBadRequestTest() throws Exception {
    	
    	HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.add("Content-Type", "application/json");

        HttpEntity<String> entity = new HttpEntity<String>(headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
//			restTemplate.delete(URL_CONTEXT + "/deleteUserById?user_id2=", entity, UsersDto.class);
//			
//			ResponseEntity<UsersDto> response1 = restTemplate.exchange(URL_CONTEXT + "/deleteUserById?user_id2=", HttpMethod.DELETE, entity, UsersDto.class);
			
			testRestTemplate.delete(URL_CONTEXT + "/deleteUserById?user_id2=", entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response2 = testRestTemplate.exchange(URL_CONTEXT + "/deleteUserById?user_id2=", HttpMethod.DELETE, entity, UsersDto.class);

//			assertEquals(HttpStatus.NO_CONTENT, response1.getStatusCode());
			assertEquals(HttpStatus.BAD_REQUEST, response2.getStatusCode());

		} catch (Exception e) {
			System.err.println("deleteUserByIdRequestParamBadRequestTest: " + e);
			assertEquals(true, false);
		}
	    
	}
    
    @Test
    @DisplayName("DELETE UTENTE BY ID REQUEST-PARAM NOT FOUND 404 -> 204")
	public void deleteUserByIdRequestParamNotFoundTest() throws Exception {
    	
    	HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.add("Content-Type", "application/json");

        HttpEntity<String> entity = new HttpEntity<String>(headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
//			restTemplate.delete(URL_CONTEXT + "/deleteUserById?user_id=123", entity, UsersDto.class);
//			
//			ResponseEntity<UsersDto> response1 = restTemplate.exchange(URL_CONTEXT + "/deleteUserById?user_id=123", HttpMethod.DELETE, entity, UsersDto.class);
			
			testRestTemplate.delete(URL_CONTEXT + "/deleteUserById?user_id=123", entity, UsersDto.class);
			
			ResponseEntity<UsersDto> response2 = testRestTemplate.exchange(URL_CONTEXT + "/deleteUserById?user_id=123", HttpMethod.DELETE, entity, UsersDto.class);

//			assertEquals(HttpStatus.NO_CONTENT, response1.getStatusCode());
			assertEquals(HttpStatus.NOT_FOUND, response2.getStatusCode());

		} catch (Exception e) {
			System.err.println("deleteUserByIdRequestParamNotFoundTest: " + e);
			assertEquals(true, false);
		}
	    
	}
    
    @Test
    @DisplayName("UPLOAD FILE TEST 200")
	public void uploadFileOKTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON); // OK ALTRIMENTI 406

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        
        MultiValueMap<String, String> fileMap = new LinkedMultiValueMap<>();
        
        ContentDisposition contentDisposition = ContentDisposition.builder("form-data").name("file").filename("file.txt").build();
        fileMap.add(HttpHeaders.CONTENT_DISPOSITION, contentDisposition.toString()); // 400 BAD REQUEST: Il campo file e' obbligatorio
        
        InputStream inputStream = StreamUtils.convertFileToInputStream( "file.txt" );
        byte[] byteArray = StreamUtils.readBytes(inputStream);
        
        HttpEntity<?> fileEntity = new HttpEntity<>(byteArray, fileMap);
        
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", fileEntity);
        
        HttpEntity<MultiValueMap<String, Object>> entity = new HttpEntity<>(body, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			ResponseEntity<UploadMultiFileResponse> response1 = restTemplate.postForEntity(URL_CONTEXT + "/uploadFile", entity, UploadMultiFileResponse.class);
			
			UploadMultiFileResponse response2 = restTemplate.postForObject(URL_CONTEXT + "/uploadFile", entity, UploadMultiFileResponse.class);
			
			ResponseEntity<UploadMultiFileResponse> response3 = restTemplate.exchange(URL_CONTEXT + "/uploadFile", HttpMethod.POST, entity, UploadMultiFileResponse.class);
			
			ResponseEntity<UploadMultiFileResponse> response4 = testRestTemplate.postForEntity(URL_CONTEXT + "/uploadFile", entity, UploadMultiFileResponse.class);
			
			UploadMultiFileResponse response5 = testRestTemplate.postForObject(URL_CONTEXT + "/uploadFile", entity, UploadMultiFileResponse.class);
			
			ResponseEntity<UploadMultiFileResponse> response6 = testRestTemplate.exchange(URL_CONTEXT + "/uploadFile", HttpMethod.POST, entity, UploadMultiFileResponse.class);

			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals(Integer.getInteger("0"), response1.getBody().getResultCode());
			assertEquals(null, response2.getResultCode());
			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.OK, response4.getStatusCode());
			assertEquals(null, response5.getResultCode());
			assertEquals(HttpStatus.OK, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("uploadFileOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("UPLOAD MULTI FILE REST-TEMPLATE TEST 200")
	public void uploadMultiFileOKTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON); // OK ALTRIMENTI 406

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        
        MultiValueMap<String, String> fileMap = new LinkedMultiValueMap<>();
        
        ContentDisposition contentDisposition = ContentDisposition.builder("form-data").name("files").filename("file.txt").build();
        fileMap.add(HttpHeaders.CONTENT_DISPOSITION, contentDisposition.toString()); // 400 BAD REQUEST: Il campo file e' obbligatorio
        
        FileInputStream inputStream1 = StreamUtils.convertFileToFileInputStream( "file.txt" );
        byte[] byteArray1 = StreamUtils.getFileBytes(inputStream1);
        
        HttpEntity<?> fileEntity1 = new HttpEntity<>(byteArray1, fileMap);
        
        InputStream inputStream2 = StreamUtils.convertFileToInputStream( new File("file.txt") );
        byte[] byteArray2 = StreamUtils.copyToByteArray(inputStream2);
        
        HttpEntity<?> fileEntity2 = new HttpEntity<>(byteArray2, fileMap);
        
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", fileEntity1);
        body.add("file", fileEntity2);
        
        HttpEntity<MultiValueMap<String, Object>> entity = new HttpEntity<>(body, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			ResponseEntity<UploadMultiFileResponse> response1 = restTemplate.postForEntity(URL_CONTEXT + "/uploadMultiFile", entity, UploadMultiFileResponse.class);
			
			UploadMultiFileResponse response2 = restTemplate.postForObject(URL_CONTEXT + "/uploadMultiFile", entity, UploadMultiFileResponse.class);
			
			ResponseEntity<UploadMultiFileResponse> response3 = restTemplate.exchange(URL_CONTEXT + "/uploadMultiFile", HttpMethod.POST, entity, UploadMultiFileResponse.class);
			
			ResponseEntity<UploadMultiFileResponse> response4 = testRestTemplate.postForEntity(URL_CONTEXT + "/uploadMultiFile", entity, UploadMultiFileResponse.class);
			
			UploadMultiFileResponse response5 = testRestTemplate.postForObject(URL_CONTEXT + "/uploadMultiFile", entity, UploadMultiFileResponse.class);
			
			ResponseEntity<UploadMultiFileResponse> response6 = testRestTemplate.exchange(URL_CONTEXT + "/uploadMultiFile", HttpMethod.POST, entity, UploadMultiFileResponse.class);

			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals(Integer.getInteger("0"), response1.getBody().getResultCode());
			assertEquals(null, response2.getResultCode());
			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.OK, response4.getStatusCode());
			assertEquals(null, response5.getResultCode());
			assertEquals(HttpStatus.OK, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("uploadMultiFileOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("DOWNLOAD FILE TEST 200")
	public void downloadFileOKTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        
    	DownloadFileRequest downloadFileRequest = new DownloadFileRequest();
    	downloadFileRequest.setFilename( StreamUtils.getFilePath( "file.txt" ) );

        HttpEntity<DownloadFileRequest> entity = new HttpEntity<DownloadFileRequest>(downloadFileRequest, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			ResponseEntity<Resource> response1 = restTemplate.postForEntity(URL_CONTEXT + "/downloadFileByFilename", entity, Resource.class);
			
			Resource response2 = restTemplate.postForObject(URL_CONTEXT + "/downloadFileByFilename", entity, Resource.class);
			
			ResponseEntity<Resource> response3 = restTemplate.exchange(URL_CONTEXT + "/downloadFileByFilename", HttpMethod.POST, entity, Resource.class);
			
			ResponseEntity<Resource> response4 = testRestTemplate.postForEntity(URL_CONTEXT + "/downloadFileByFilename", entity, Resource.class);
			
			Resource response5 = testRestTemplate.postForObject(URL_CONTEXT + "/downloadFileByFilename", entity, Resource.class);
			
			ResponseEntity<Resource> response6 = testRestTemplate.exchange(URL_CONTEXT + "/downloadFileByFilename", HttpMethod.POST, entity, Resource.class);

			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals("file.txt", response2.getFilename());
			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.OK, response4.getStatusCode());
			assertEquals("file.txt", response5.getFilename());
			assertEquals(HttpStatus.OK, response6.getStatusCode());
			
			InputStream inputStream = response1.getBody().getInputStream();
			String filePath = "downloaded_file.txt";
			
			StreamUtils.writeFile(inputStream, filePath);


		} catch (Exception e) {
			System.err.println("downloadFileOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("EXPORT USER TEST 200")
	public void exportUserOKTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
          	
    	UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( USER_ID );

        HttpEntity<UserByIdRequest> entity = new HttpEntity<UserByIdRequest>(userByIdRequest, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			ResponseEntity<Resource> response1 = restTemplate.postForEntity(URL_CONTEXT + "/exportUser", entity, Resource.class);
			
			Resource response2 = restTemplate.postForObject(URL_CONTEXT + "/exportUser", entity, Resource.class);
			
			ResponseEntity<Resource> response3 = restTemplate.exchange(URL_CONTEXT + "/exportUser", HttpMethod.POST, entity, Resource.class);
			
			ResponseEntity<Resource> response4 = testRestTemplate.postForEntity(URL_CONTEXT + "/exportUser", entity, Resource.class);
			
			Resource response5 = testRestTemplate.postForObject(URL_CONTEXT + "/exportUser", entity, Resource.class);
			
			ResponseEntity<Resource> response6 = testRestTemplate.exchange(URL_CONTEXT + "/exportUser", HttpMethod.POST, entity, Resource.class);

			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals(null, response2.getFilename());
			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.OK, response4.getStatusCode());
			assertEquals(null, response5.getFilename());
			assertEquals(HttpStatus.OK, response6.getStatusCode());
			
			InputStream inputStream = response1.getBody().getInputStream();
			String filePath = "userExported.json";
			
			StreamUtils.writeFile(inputStream, filePath);

		} catch (Exception e) {
			System.err.println("exportUserOKTest: " + e);
			assertEquals(true, false);
		}

	}
    
    @Test
    @DisplayName("IMPORT USER TEST 200")
	public void importUserOKTest() throws Exception {
    	
		List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
		acceptableMediaTypes.add(MediaType.APPLICATION_JSON); // OK ALTRIMENTI 406

		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        
        MultiValueMap<String, String> fileMap = new LinkedMultiValueMap<>();
        
        ContentDisposition contentDisposition = ContentDisposition.builder("form-data").name("file").filename("userExported.json").build();
        fileMap.add(HttpHeaders.CONTENT_DISPOSITION, contentDisposition.toString()); // 400 BAD REQUEST: Il campo file e' obbligatorio
        
//        InputStream inputStream = ClassLoader.getSystemResourceAsStream("userExported.json");
//        byte[] byteArray = StreamUtils.readBytes(inputStream);
        
        FileInputStream inputStream = StreamUtils.convertFileToFileInputStream( "userExported.json" );
        byte[] byteArray = StreamUtils.getFileBytes(inputStream);
        
        HttpEntity<?> fileEntity = new HttpEntity<>(byteArray, fileMap);
        
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", fileEntity);
        
        HttpEntity<MultiValueMap<String, Object>> entity = new HttpEntity<>(body, headers);

		try {
			
			testRestTemplate = new TestRestTemplate();
			
			restTemplate = new RestTemplate();
			
			ResponseEntity<UploadMultiFileResponse> response1 = restTemplate.postForEntity(URL_CONTEXT + "/importUser", entity, UploadMultiFileResponse.class);
			
			UploadMultiFileResponse response2 = restTemplate.postForObject(URL_CONTEXT + "/importUser", entity, UploadMultiFileResponse.class);
			
			ResponseEntity<UploadMultiFileResponse> response3 = restTemplate.exchange(URL_CONTEXT + "/importUser", HttpMethod.POST, entity, UploadMultiFileResponse.class);
			
			ResponseEntity<UploadMultiFileResponse> response4 = testRestTemplate.postForEntity(URL_CONTEXT + "/importUser", entity, UploadMultiFileResponse.class);
			
			UploadMultiFileResponse response5 = testRestTemplate.postForObject(URL_CONTEXT + "/importUser", entity, UploadMultiFileResponse.class);
			
			ResponseEntity<UploadMultiFileResponse> response6 = testRestTemplate.exchange(URL_CONTEXT + "/importUser", HttpMethod.POST, entity, UploadMultiFileResponse.class);

			assertEquals(HttpStatus.OK, response1.getStatusCode());
			assertEquals(Integer.getInteger("0"), response1.getBody().getResultCode());
			assertEquals(null, response2.getResultCode());
			assertEquals(HttpStatus.OK, response3.getStatusCode());
			assertEquals(HttpStatus.OK, response4.getStatusCode());
			assertEquals(null, response5.getResultCode());
			assertEquals(HttpStatus.OK, response6.getStatusCode());

		} catch (Exception e) {
			System.err.println("importUserOKTest: " + e);
			assertEquals(true, false);
		}

	}

}
