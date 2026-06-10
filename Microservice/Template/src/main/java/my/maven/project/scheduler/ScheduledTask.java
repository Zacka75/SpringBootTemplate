package my.maven.project.scheduler;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.actuate.endpoint.SecurityContext;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import lombok.extern.slf4j.Slf4j;

//import org.json.JSONArray;
//import org.keycloak.KeycloakPrincipal;
//import org.keycloak.adapters.KeycloakDeployment;
//import org.keycloak.adapters.RefreshableKeycloakSecurityContext;
//import org.keycloak.adapters.spi.KeycloakAccount;
//import org.keycloak.adapters.springsecurity.account.SimpleKeycloakAccount;
//import org.keycloak.adapters.springsecurity.token.KeycloakAuthenticationToken;
//import org.keycloak.representations.AccessToken;
//import org.keycloak.representations.AccessTokenResponse;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.context.SecurityContext;
//import org.springframework.security.core.context.SecurityContextHolder;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 13 Giugno 2022
 * 
 */
@Component
@Slf4j
@EnableScheduling
@EnableAsync
public class ScheduledTask {

//    @Autowired
//    @Qualifier("restTemplateNoKeycloak")
//    RestTemplate restTemplate;

//    @Value("${keycloak.realm}")
//    private String realm;
//
//    @Value("${keycloak.auth-server-url}")
//    private String authServerUrl;
//
//    @Value("${keycloak.resource}")
//    private String clientId;
//
//    @Value("${keycloak.credentials.secret}")
//    private String clientSecret;

//    @Value("${ms-utis-base-uri}")
//    private String utisBaseUri;

//    @Value("${schedule.keycloak.user}")
//    private String user;
//    
//    @Value("${schedule.keycloak.pass}")
//    private String password;
//    
//    @Value("${schedule.keycloak.clientId}")
//    private String clientId;
//    
//    @Value("${keycloak.auth-server-url}")
//    private String keyclockAuthServerUrl;	
//    
//    @Value("${keycloak.realm}")
//    private String realm;
    
//    @Autowired
//    TerminaliService terminaliService;

    // Questo metodo verra' avviato ogni giorno alle 20.
//    @Scheduled(cron = "01 01 12 * * *", zone = "Europe/Rome")
    @Async // SE IL METODO NON TORNA void DA l'ERRORE:  // Invalid return type for async method (only Future and void supported): interface java.util.List
//    @Scheduled( fixedDelay = "${fixedDelay.in.milliseconds}") //( fixedDelay = 1000 )
//    @Scheduled( fixedRate = 1000 )
    @Scheduled( cron = "0 15 10 15 * ?", zone = "Europe/Rome" ) // ESEGUE IL 15gg DI OGNI MESE ALLE 10:15
//    @Scheduled( cron = "0 49 10 12 * ?", zone = "Europe/Rome" ) // ESEGUE IL 12gg DI OGNI MESE ALLE 10:49
//    @Scheduled( cron = "sec[0-59] min[0-59 hour[0-23] day of the mounth[1-31] mounth[1-12 / JAN-DEC] day of the week[0-7 / MON-SUN (7=SUNDAY)]", zone = "Europe/Rome" )
//    @Scheduled( cron = "${cron.expression}")
//    @Scheduled( cron = "@daily")
//    @Scheduled( cron = "@hourly") // @weekly, @monthly, @yearly (or @annually), @daily (or @midnight)
//    @Scheduled( cron = "0 00 23 15 06 WED", zone = "Europe/Rome" )
//    @Scheduled(cron = "0 * * * * *", zone = "Europe/Rome") // OGNI MINUTO
//  @Scheduled(cron = "0 0/5 * * * *", zone = "Europe/Rome") // OGNI 5 MINUTI   
//  @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true) SE OCCORRE LOCKARE LE TABELLE 
    public void scheduled() {
    	
    	log.info("START scheduledMailSender at time : {}", LocalDateTime.now().atZone(ZoneOffset.UTC));

    	log.info("END scheduledMailSender at time : {}", LocalDateTime.now().atZone(ZoneOffset.UTC));
    	
    }
    
//    private void setSecurityContext() {
//		String tokenString = null; 
//    	AccessToken accessToken = null;
//    	KeycloakDeployment deployment = null;
//        RefreshableKeycloakSecurityContext skSession = new RefreshableKeycloakSecurityContext(deployment, null, tokenString, accessToken, null, null, null);
//        String principalName = null;//"andreaz_advanced";//AdapterUtils.getPrincipalName(deployment, accessToken);
//        final KeycloakPrincipal<RefreshableKeycloakSecurityContext> principal = new KeycloakPrincipal<RefreshableKeycloakSecurityContext>(principalName, skSession);
//        final Set<String> roles = null; //new HashSet<String>(); //AdapterUtils.getRolesFromSecurityContext(skSession);
////        roles.add("advanced");
//        KeycloakAccount account = new SimpleKeycloakAccount(principal, roles, skSession);
//        
//        KeycloakAuthenticationToken authToken = new KeycloakAuthenticationToken(account, false);
//        
//        SecurityContext context = SecurityContextHolder.createEmptyContext();
//        context.setAuthentication(authToken);
//        SecurityContextHolder.setContext(context);
//        
//		String url = keyclockAuthServerUrl+"/realms/"+realm+"/protocol/openid-connect/token";
//		
//		String post_body = "grant_type=password&client_id="+clientId+"&username="+user+"&password="+password;
//		
//		HttpHeaders headers = new HttpHeaders();
//		headers.add("Content-Type", "application/x-www-form-urlencoded");
//
//		HttpEntity<String> requestEntity = new HttpEntity<>(post_body, headers);
//		
//		// java.lang.IllegalStateException: Cannot set authorization header because there is no authenticated principal
//		ResponseEntity<AccessTokenResponse> exchange = restTemplate.exchange( url, HttpMethod.POST, requestEntity, AccessTokenResponse.class);
//		
//		tokenString = exchange.getBody().getToken();
//		
//        skSession = new RefreshableKeycloakSecurityContext(deployment, null, tokenString, accessToken, null, null, null);
//
//        account = new SimpleKeycloakAccount(principal, roles, skSession);
//        
//        authToken = new KeycloakAuthenticationToken(account, false);
//        
//        context.setAuthentication(authToken);
//        SecurityContextHolder.setContext(context);
//        
//        // FUNZIONA ANCHE SENZA
////		Authentication authResult = this.authenticationManager.authenticate(token); 
////
////		SecurityContextHolder.getContext().setAuthentication(authResult);
//	}
    
}
