package my.maven.project.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URI;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
//import org.apache.http.entity.mime.HttpMultipartMode;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
//import org.apache.http.entity.mime.content.StringBody;
import org.apache.http.impl.client.BasicResponseHandler;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
//import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.runner.RunWith;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.fasterxml.jackson.databind.ObjectMapper;

import my.maven.project.bean.dto.CreateUserRequest;
import my.maven.project.bean.dto.DetailsRequest;
import my.maven.project.bean.dto.DownloadFileRequest;
import my.maven.project.bean.dto.UpdateUserRequest;
import my.maven.project.bean.dto.UserByIdRequest;
import my.maven.project.utils.StreamUtils;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 24 Maggio 2024
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
public class UserControllerJUnit5JupiterHttpClientTest {
	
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
    @DisplayName("FIND ALL USERS CLOSEABLE TEST 200")
	public void findAllUsersOKTest() throws Exception {
    	
    	URI uri = new URI(URL_CONTEXT + "/findAllUsers");

    	HttpGet request = new HttpGet(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
    	CloseableHttpClient httpClient = HttpClientBuilder.create().build();
    	
    	CloseableHttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = httpClient.execute(request, handler);
    	
		assertEquals(HttpStatus.SC_OK, response.getStatusLine().getStatusCode());
		assertNotEquals(null, body);

	}
    
    @Test
    @DisplayName("FIND USER TEST 200")
	public void findUserOKTest() throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/findUser").build();

    	HttpGet request = new HttpGet(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
        UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( 1L );
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userByIdRequest);
    	
    	StringEntity params = new StringEntity(requestJson);
        request.addHeader("content-type", "application/x-www-form-urlencoded");
//        request.setEntity(params);
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
    	HttpResponse response = httpClient.execute(request);
    	
		assertEquals(HttpStatus.SC_BAD_REQUEST, response.getStatusLine().getStatusCode());

	}
    
    @Test
    @DisplayName("FIND USER BY ID REQUEST-PARAM TEST 200")
	public void findUserByIdRequestParamOKTest() throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/findUserById")
    		.addParameter("user_id", USER_ID+"")
		    .build();
    	
    	HttpGet request = new HttpGet(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
    	HttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = httpClient.execute(request, handler);
    	
		assertEquals(HttpStatus.SC_OK, response.getStatusLine().getStatusCode());
		assertNotEquals(null, body);

	}
    
    @Test
    @DisplayName("RICERCA UTENTE BY ID REQUEST-PARAM BAD-REQUEST 400")
	public void findUserByIdRequestParamBadRequestTest() throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/findUserById")
        		.addParameter("user_id2", "")
    		    .build();
        	
        	HttpGet request = new HttpGet(uri);
        	request.addHeader("Content-Type", "application/json");
        	request.addHeader("Accept", "application/json");
        	
    		HttpClient httpClient = HttpClientBuilder.create().build();
        	
        	HttpResponse response = httpClient.execute(request);
        	
        	ResponseHandler<String> handler = new BasicResponseHandler();

        	String body = null;
        	try {
        		body = httpClient.execute(request, handler);
        	} catch (Exception e) {}
        	
    		assertEquals(HttpStatus.SC_BAD_REQUEST, response.getStatusLine().getStatusCode());
    		assertEquals(null, body);
	    
	}
    
    @Test
    @DisplayName("RICERCA UTENTE BY ID REQUEST-PARAM NOT-FOUND 404")
	public void findUserByIdRequestParamNotFoundTest() throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/findUserById")
        		.addParameter("user_id", "123")
    		    .build();
        	
        	HttpGet request = new HttpGet(uri);
        	request.addHeader("Content-Type", "application/json");
        	request.addHeader("Accept", "application/json");
        	
    		HttpClient httpClient = HttpClientBuilder.create().build();
        	
    		HttpResponse response = httpClient.execute(request);
        	
        	ResponseHandler<String> handler = new BasicResponseHandler();

        	String body = null;
        	try {
        		body = httpClient.execute(request, handler);
        	} catch (Exception e) {}

    		assertEquals(HttpStatus.SC_NOT_FOUND, response.getStatusLine().getStatusCode());
    		assertEquals(null, body);
	    
	}
    
    @Test
    @DisplayName("FIND USER BY ID PATH-VARIABLE TEST 200")
	public void findUserByIdPathVariableOKTest() throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/findUserById/user_id/" + USER_ID).build();
        	
    	HttpGet request = new HttpGet(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
    	HttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = httpClient.execute(request, handler);
    	
		assertEquals(HttpStatus.SC_OK, response.getStatusLine().getStatusCode());
		assertNotEquals(null, body);

	}
    
    @Test
    @DisplayName("RICERCA UTENTE BY ID PATH-VARIABLE BAD-REQUEST 400 - 404")
	public void findUserByIdPathVariableBadRequestTest() throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/findUserById/user_id2/").build();
    	
    	HttpGet request = new HttpGet(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
		HttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = null;
    	try {
    		body = httpClient.execute(request, handler);
    	} catch (Exception e) {}
    	
		assertEquals(HttpStatus.SC_NOT_FOUND, response.getStatusLine().getStatusCode());
		assertEquals(null, body);
	    
	}
    
    @Test
    @DisplayName("RICERCA UTENTE BY ID PATH-VARIABLE NOT-FOUND 404")
	public void findUserByIdPathVariableNotFoundTest() throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/findUserById/user_id/123").build();
    	
    	HttpGet request = new HttpGet(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
		HttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = null;
    	try {
    		body = httpClient.execute(request, handler);
    	} catch (Exception e) {}
    	
		assertEquals(HttpStatus.SC_NOT_FOUND, response.getStatusLine().getStatusCode());
		assertEquals(null, body);
	    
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
        createUserRequest.setUsername(USER_USERNAME+"19");
        createUserRequest.setPassword(USER_PASSWORD);
        createUserRequest.setGroupId(1L);
        createUserRequest.setEnable(true);
		createUserRequest.setDetails(details);
    	
       	URI uri = new URI(URL_CONTEXT + "/createUser");

    	HttpPost request = new HttpPost(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(createUserRequest);
  	    
    	StringEntity params = new StringEntity(requestJson);
        request.addHeader("content-type", "application/x-www-form-urlencoded");
        request.setEntity(params);
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
		
		HttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = null;
    	try {
    		body = httpClient.execute(request, handler);
    	} catch (Exception e) {}
    	
		assertEquals(HttpStatus.SC_OK, response.getStatusLine().getStatusCode());
		assertNotEquals(null, body);

	}
    
    @Test
    @DisplayName("CREATE USER TO APPROVAZIONI TEST 200")
	public void createUserToApprovazioniRestTemplateTest() throws Exception {
    	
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
        createUserRequest.setUsername(USER_USERNAME+"19");
        createUserRequest.setPassword(USER_PASSWORD);
        createUserRequest.setGroupId(1L);
        createUserRequest.setEnable(true);
		createUserRequest.setDetails(details);
    	
       	URI uri = new URI(URL_CONTEXT + "/createUserToApprovazioni");

    	HttpPost request = new HttpPost(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(createUserRequest);
  	    
    	StringEntity params = new StringEntity(requestJson);
        request.addHeader("content-type", "application/x-www-form-urlencoded");
        request.setEntity(params);
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
		HttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = null;
    	try {
    		body = httpClient.execute(request, handler);
    	} catch (Exception e) {}
    	
		assertEquals(null, body);

	}
    
    @Test
    @DisplayName("UPDATE USER TEST")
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
    	
       	URI uri = new URI(URL_CONTEXT + "/updateUser");

    	HttpPut request = new HttpPut(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(updateUserRequest);
  	    
    	StringEntity params = new StringEntity(requestJson);
        request.addHeader("content-type", "application/x-www-form-urlencoded");
        request.setEntity(params);
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = httpClient.execute(request, handler);
    	
		assertNotEquals(null, body);

	}
    
    @Test
    @DisplayName("DELETE USER TEST")
	public void deleteUserOKTest() throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/deleteUser").build();

    	HttpDelete request = new HttpDelete(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
        UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( 10L );
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userByIdRequest);
    	
    	StringEntity params = new StringEntity(requestJson);
        request.addHeader("content-type", "application/x-www-form-urlencoded");
//        request.setEntity(params);
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
    	HttpResponse response = httpClient.execute(request);
    	
		assertEquals(HttpStatus.SC_BAD_REQUEST, response.getStatusLine().getStatusCode());
    	
	}
    
    @ParameterizedTest(name = "DELETE USER BY ID {0} REQUEST-PARAM TEST 200")
    @ValueSource(ints = { 8 })
	public void deleteUserByIdRequestParamOKTest(long idUser) throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/deleteUserById")
        		.addParameter("user_id", "10")
    		    .build();
        	
    	HttpDelete request = new HttpDelete(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
		HttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = null;
    	try {
    		body = httpClient.execute(request, handler);
    	} catch (Exception e) {}

		assertEquals(HttpStatus.SC_OK, response.getStatusLine().getStatusCode());
		assertNotEquals(null, body);

	} 
    
    @Test
    @DisplayName("DELETE UTENTE BY ID REQUEST-PARAM BAD REQUEST 400")
	public void deleteUserByIdRequestParamBadRequestTest() throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/deleteUserById")
        		.addParameter("user_id2", "")
    		    .build();
        	
    	HttpDelete request = new HttpDelete(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
		HttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = null;
    	try {
    		body = httpClient.execute(request, handler);
    	} catch (Exception e) {}
    	
		assertEquals(HttpStatus.SC_BAD_REQUEST, response.getStatusLine().getStatusCode());
		assertEquals(null, body);
	    
	}
    
    @Test
    @DisplayName("DELETE UTENTE BY ID REQUEST-PARAM NOT FOUND 404 -> 204")
	public void deleteUserByIdRequestParamNotFoundTest() throws Exception {
    	
    	URI uri = new URIBuilder(URL_CONTEXT + "/deleteUserById")
        		.addParameter("user_id", "123")
    		    .build();
        	
    	HttpDelete request = new HttpDelete(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
		HttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = null;
    	try {
    		body = httpClient.execute(request, handler);
    	} catch (Exception e) {}
    	
		assertEquals(HttpStatus.SC_NOT_FOUND, response.getStatusLine().getStatusCode());
		assertEquals(null, body);
	    
	}
    
    @Test
    @DisplayName("UPLOAD FILE TEST 200")
	public void uploadFileOKTest() throws Exception {
    	
        HttpPost request = new HttpPost(URL_CONTEXT + "/uploadFile");

        MultipartEntityBuilder builder = MultipartEntityBuilder.create();
        builder.addBinaryBody("file", new File("file.txt"), ContentType.APPLICATION_OCTET_STREAM, "file.txt");
        
        HttpEntity multipart = builder.build();

        request.setEntity(multipart);
        
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = httpClient.execute(request, handler);
    	
		assertNotEquals(null, body);

	}
    
    @Test
    @DisplayName("UPLOAD MULTI FILE TEST 200")
	public void uploadMultiFileOKTest() throws Exception {
    	
        HttpPost request = new HttpPost(URL_CONTEXT + "/uploadMultiFile");
        
        File file = new File("file.txt");
        FileBody fileBody = new FileBody(file, ContentType.DEFAULT_BINARY);
//        StringBody stringBody1 = new StringBody("This is message 1", ContentType.MULTIPART_FORM_DATA);
        
        FileInputStream inputStream = StreamUtils.convertFileToFileInputStream( "file.txt" );
        byte[] byteArray = my.maven.project.utils.StreamUtils.readBytes(inputStream);

        MultipartEntityBuilder builder = MultipartEntityBuilder.create();
//      builder.setMode(HttpMultipartMode.LEGACY);
        builder.addPart("files", fileBody);
//        builder.addPart("files", stringBody1); // NOK
        builder.addPart("files", new FileBody( new File("file.txt") )).build();
        builder.addBinaryBody("files", file, ContentType.DEFAULT_BINARY, "file3.txt");
//        builder.addBinaryBody("files", inputStream, ContentType.create("application/octet-stream"), "file_input-stream.txt"); // NOK
        builder.addBinaryBody("files", byteArray, ContentType.DEFAULT_BINARY, "file_array.txt");
//        builder.addTextBody("files", "This is a multipart post", ContentType.DEFAULT_BINARY);
        builder.addBinaryBody("files", new File("file.txt"), ContentType.APPLICATION_OCTET_STREAM, "file.txt");
        builder.addBinaryBody("files", new File("file.txt"), ContentType.APPLICATION_OCTET_STREAM, "file2.txt");
        
        HttpEntity multipart = builder.build();

        request.setEntity(multipart);
      
		HttpClient httpClient = HttpClientBuilder.create().build();
  	
  	    ResponseHandler<String> handler = new BasicResponseHandler();

  	    String body = httpClient.execute(request, handler);
  	
		assertNotEquals(null, body);

	}
    
    @Test
    @DisplayName("DOWNLOAD FILE TEST 200")
	public void downloadFileOKTest() throws Exception {
    	
    	DownloadFileRequest downloadFileRequest = new DownloadFileRequest();
    	downloadFileRequest.setFilename( StreamUtils.getFilePath( "file.txt" ) );
    	
       	URI uri = new URI(URL_CONTEXT + "/downloadFileByFilename");

    	HttpPost request = new HttpPost(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(downloadFileRequest);
  	    
    	StringEntity params = new StringEntity(requestJson);
        request.addHeader("content-type", "application/x-www-form-urlencoded");
        request.setEntity(params);
        
        HttpClient httpClient = HttpClientBuilder.create().build();
      	
  	    ResponseHandler<String> handler = new BasicResponseHandler();

  	    String body = httpClient.execute(request, handler);
  	    
  	    HttpResponse response = httpClient.execute(request);
  	  
  	    HttpEntity entity = response.getEntity();
        
		InputStream inputStream = entity.getContent();
		String filePath = "downloaded_file.txt";
		
		StreamUtils.writeFile(inputStream, filePath);
  	
		assertNotEquals(null, body);

	}
    
    @Test
    @DisplayName("EXPORT USER TEST 200")
	public void exportUserOKTest() throws Exception {
    	
    	UserByIdRequest userByIdRequest = new UserByIdRequest();
  	    userByIdRequest.setUserId( USER_ID );
    	
       	URI uri = new URI(URL_CONTEXT + "/exportUser");

    	HttpPost request = new HttpPost(uri);
    	request.addHeader("Content-Type", "application/json");
    	request.addHeader("Accept", "application/json");
    	
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userByIdRequest);
  	    
    	StringEntity params = new StringEntity(requestJson);
        request.addHeader("content-type", "application/x-www-form-urlencoded");
        request.setEntity(params);
        
        HttpClient httpClient = HttpClientBuilder.create().build();
      	
  	    ResponseHandler<String> handler = new BasicResponseHandler();

  	    String body = httpClient.execute(request, handler);
  	    
  	    HttpResponse response = httpClient.execute(request);
  	  
  	    HttpEntity entity = response.getEntity();
        
		InputStream inputStream = entity.getContent();
		String filePath = "exported_user.json";
		
		StreamUtils.writeFileBuffered(inputStream, filePath);
  	
		assertNotEquals(null, body);

	}
    
    @Test
    @DisplayName("IMPORT USER TEST 200")
	public void importUserOKTest() throws Exception {
    	
        final HttpPost request = new HttpPost(URL_CONTEXT + "/importUser");
                
        File file = new File("exported_user.json");
        FileBody fileBody = new FileBody(file, ContentType.DEFAULT_BINARY);
        
        FileInputStream inputStream = StreamUtils.convertFileToFileInputStream( "exported_user.json" );
        byte[] byteArray = my.maven.project.utils.StreamUtils.readBytes(inputStream);

        MultipartEntityBuilder builder = MultipartEntityBuilder.create();
//      builder.addPart("file", fileBody); // OK
//      builder.addBinaryBody("file", file, ContentType.DEFAULT_TEXT, "exported_user.json"); // OK
        builder.addBinaryBody("file", byteArray, ContentType.DEFAULT_TEXT, "exported_user.json");
        
        HttpEntity multipart = builder.build();

        request.setEntity(multipart);
        
		HttpClient httpClient = HttpClientBuilder.create().build();
    	
		HttpResponse response = httpClient.execute(request);
    	
    	ResponseHandler<String> handler = new BasicResponseHandler();

    	String body = null;
    	try {
    		body = httpClient.execute(request, handler);
    	} catch (Exception e) {}
    	
		assertEquals(HttpStatus.SC_OK, response.getStatusLine().getStatusCode());
		assertNotEquals(null, body);

	}

}
