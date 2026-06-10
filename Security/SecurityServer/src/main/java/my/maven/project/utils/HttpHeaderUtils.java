package my.maven.project.utils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

//import org.keycloak.adapters.springsecurity.client.KeycloakRestTemplate;
//import org.keycloak.representations.AccessTokenResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 23 Ottobre 2022
 * 
 */
@Component
public class HttpHeaderUtils<T extends Serializable> {
	
//    @Autowired
//    @Qualifier("restTemplate")
//    RestTemplate restTemplate;
	
//  @Autowired
//	KeycloakRestTemplate keycloakRestTemplate;
	
    // CERCARE L'ALTERNATIVA ALLA AccessTokenResponse
//	public HttpEntity<T> getHttpEntity(T request) {
//		
//		String realms = "linearsystem";
//		String keyclockAuthServerUrl = "http://10.142.0.6:8080/auth/realms/"+realms+"/protocol/openid-connect/token";
//		
//		String reg_clientId = "mdm-dashboard-col";
////			String reg_clientSecret; // &client_secret="+reg_clientSecret+"
//		String user = "andreaz_advanced";
//		String password = "andreaz_advanced";
//		String post_body = "grant_type=password&client_id="+reg_clientId+"&username="+user+"&password="+password;
//		
//		HttpHeaders headers = new HttpHeaders();
//		headers.add("Content-Type", "application/x-www-form-urlencoded");
//
//		HttpEntity<String> requestEntity = new HttpEntity<>(post_body, headers);
//		
//		// java.lang.IllegalStateException: Cannot set authorization header because there is no authenticated principal
//		ResponseEntity<AccessTokenResponse> exchange = restTemplate.exchange( keyclockAuthServerUrl, HttpMethod.POST, requestEntity, AccessTokenResponse.class);
//		
//		String token = exchange.getBody().getToken();
//		
//		HttpHeaders httpHeaders = getHttpHeader(token);
//		
//		HttpEntity<T> entity = new HttpEntity<T>(request, httpHeaders);
//		
//		return entity;
//	}
	
	private HttpHeaders getHttpHeader(String token) {

        List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
        acceptableMediaTypes.add(MediaType.APPLICATION_JSON); // OK*/

//        String token = TokenUtility.creaTokenWithSeparator(rolename, username, ":");
//        String token = TokenUtility.creaToken(rolename, username);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(acceptableMediaTypes); // OK
//        headers.set("TOKEN_AUTH", token);

        //java.lang.IllegalArgumentException: Illegal character(s) in message header value: Basic UlFvaWdXVHZkQnZiV1VLUEZxdUhjMXEzWVk5UVhIaC84cG0wL2diQjE1UDJjdGFIcWRKSkZXWjha
        //amkvMFAvZjM2UkQ3cWZNNUNNS2FxZk40QnFPS1E3V0VuOFkxTkEwbncwdmpDTDJ2aFl1amNQU0tR
        //dUxrNEJqNTFLRUJ2aHh1RUV3a0FYQkhUdDB0L1F3MHk5eGhiZDgyb2dpd3BBVHZMd05lSGFrVVZV
        //PQ==
//        sun.misc.BASE64Encoder enc = new sun.misc.BASE64Encoder();
//		long time = new Date().getTime();
//		String userpassword = "system:1234";
//		String userpassword = token;//+":";
//		String encodedAuthorization = enc.encode( token );
//		headers.set("Authorization", "Basic " + encodedAuthorization);


//        String plainCreds = token+":";
//        byte[] plainCredsBytes = plainCreds.getBytes();
//        byte[] base64CredsBytes = Base64.encodeBase64(plainCredsBytes);
//        String base64Creds = new String(base64CredsBytes);

//        headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.add("Authorization", "Basic " + base64Creds);
//        headers.set("TOKEN_AUTH", token);
        headers.add("Authorization", "Bearer " + token);

/*        String token = TokenUtility.creaToken(rolename, username);
        String plainCreds = token+":";
        byte[] plainCredsBytes = plainCreds.getBytes();
        byte[] base64CredsBytes = Base64.encodeBase64(plainCredsBytes);
        String base64Creds = new String(base64CredsBytes);

        List<MediaType> acceptableMediaTypes = new ArrayList<MediaType>();
        acceptableMediaTypes.add(MediaType.APPLICATION_JSON);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(acceptableMediaTypes);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", "Basic " + base64Creds);
        headers.set("TOKEN_AUTH", token);*/

        return headers;
		
	}	

}
