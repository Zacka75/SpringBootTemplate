package my.maven.project.approvazioni.facade;

import java.security.Principal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

//import org.jboss.resteasy.client.jaxrs.ResteasyClientBuilder;
//import org.keycloak.KeycloakPrincipal;
//import org.keycloak.KeycloakSecurityContext;
//import org.keycloak.adapters.springsecurity.account.SimpleKeycloakAccount;
//import org.keycloak.admin.client.Keycloak;
//import org.keycloak.admin.client.KeycloakBuilder;
//import org.keycloak.admin.client.resource.RealmResource;
//import org.keycloak.admin.client.resource.UsersResource;
//import org.keycloak.representations.idm.UserRepresentation;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
//import org.springframework.web.client.RestTemplate;

import my.maven.project.approvazioni.dto.ApprovazioneByIdRequest;
import my.maven.project.approvazioni.dto.ApprovazioneDto;
import my.maven.project.approvazioni.dto.CreateApprovazioneRequest;
import my.maven.project.approvazioni.dto.UpdateApprovazioneRequest;
import my.maven.project.approvazioni.dto.configurazioni.StoricoConfigurazioni;
import my.maven.project.approvazioni.entity.Approvazioni;
import my.maven.project.approvazioni.enums.Operation;
import my.maven.project.approvazioni.enums.Roles;
import my.maven.project.approvazioni.enums.Status;
import my.maven.project.approvazioni.exception.ApprovazioneException;
import my.maven.project.approvazioni.service.ApprovazioniService;
import my.maven.project.approvazioni.service.EmailService;
import my.maven.project.approvazioni.transaction_manager.request.ConfermaCreateUserToTemplateCommitCallback;
import my.maven.project.approvazioni.utils.ListUtils;
import my.maven.project.approvazioni.utils.SecurityUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 07 Ottobre 2022
 * 
 */
@Component
@Slf4j
public class ApprovazioniFacade {

    @Autowired
    ApprovazioniService approvazioniService;
    
    @Autowired
    private ModelMapper modelMapper;
    		  
//    @Value("${keycloak.auth-server-url}")
//    private String keyclockAuthServerUrl;	
//    
//    @Value("${keycloak.realm}")
//    private String realm;	
    
//    @Autowired
//    RestTemplate restTemplateNoBalanced;
    
    @Autowired
    EmailService emailService;
    
    @Autowired
    HttpServletRequest request;
    
	@Autowired
	ListUtils<String, List<String>, List<String>> listConverter;
	
	@Autowired
	SecurityUtils securityUtils;
    
    public List<ApprovazioneDto> getAllApprovazioniByRequestUser(Principal auth/*Authentication auth*/) {

        log.debug("INIZIO getAllApprovazioniByRequestUser");
        
        String user = isAdmin(auth);
        
        List<Approvazioni> approvazioni = approvazioniService.getAllApprovazioniByRequestUser( user );
        
        List<ApprovazioneDto> approvazioniDtoList = new ArrayList<ApprovazioneDto>();
        
//        com.google.gson.Gson gson = new com.google.gson.Gson();
        
		approvazioni.stream().forEach( approvazione -> {
			ApprovazioneDto approvazioneDto = modelMapper.map(approvazione, ApprovazioneDto.class);
			
//			if ( approvazione.getOperation().equals( Operation.DELETE_APP.getOperation() )) {
//				try {
//			    	StoricoApplicazione storicoApplicazione = gson.fromJson( approvazione.getInfo(), StoricoApplicazione.class );  
//			    	Applicazione applicazione = gson.fromJson( storicoApplicazione.getAppInfo(), Applicazione.class );
//					approvazioneDto.setIcon( securityUtils.encodeBase64( applicazione.getIcon() ) );
//				}
//		    	catch ( Exception e ) {
//		    		log.error("ERRORE NELLA DESERIALIZZAZIONE DELL'OGGETTO: {}", e.getMessage());
//		    	}
//			}
			
			approvazioniDtoList.add(approvazioneDto);
		});

        log.debug("FINE getAllApprovazioniByRequestUser - approvazioniDtoList: {}", approvazioniDtoList);

        return approvazioniDtoList;
        
    }
    
    public List<ApprovazioneDto> getAllStoricoApprovazioniByRequestUser(Principal auth/*Authentication auth*/) {

        log.debug("INIZIO getAllStoricoApprovazioniByRequestUser");
        
        String user = isAdmin(auth);
        
        List<Approvazioni> approvazioni = approvazioniService.getAllStoricoApprovazioniByRequestUser( user );
        
        List<ApprovazioneDto> approvazioniDtoList = new ArrayList<ApprovazioneDto>();
        
//        com.google.gson.Gson gson = new com.google.gson.Gson();

		approvazioni.stream().forEach( approvazione -> {
			ApprovazioneDto approvazioneDto = modelMapper.map(approvazione, ApprovazioneDto.class);
			
//			if ( approvazione.getOperation().equals( Operation.DELETE_APP.getOperation() )) {
//				try {
//			    	StoricoApplicazione storicoApplicazione = gson.fromJson( approvazione.getInfo(), StoricoApplicazione.class );  
//			    	Applicazione applicazione = gson.fromJson( storicoApplicazione.getAppInfo(), Applicazione.class );
//					approvazioneDto.setIcon( securityUtils.encodeBase64( applicazione.getIcon() ) );
//				}
//		    	catch ( Exception e ) {
//		    		log.error("ERRORE NELLA DESERIALIZZAZIONE DELL'OGGETTO: {}", e.getMessage());
//		    	}
//			}
			
			approvazioniDtoList.add(approvazioneDto);
		});

        log.debug("FINE getAllStoricoApprovazioniByRequestUser - approvazioniDtoList: {}", approvazioniDtoList);

        return approvazioniDtoList;
    }

    //TODO
	private String isAdmin(Principal auth/*Authentication auth*/) {
		
//		  SimpleKeycloakAccount simpleKeycloakAccount = (SimpleKeycloakAccount) auth.getDetails();
		
//        
//        KeycloakPrincipal<?> principal = (KeycloakPrincipal<?>) simpleKeycloakAccount.getPrincipal();
//        
//        Set<String> listRoles = principal.getKeycloakSecurityContext().getToken().getRealmAccess().getRoles();
		Set<String> listRoles = new HashSet<String>();
		listRoles.add("admin");
		listRoles.add("view");
				
        boolean isAdmin = listConverter.compare( Roles.ADMIN.getRole(), listRoles.stream().map( role -> role ).collect(Collectors.toList()) );
        
        String user = null; 
        
        if (!isAdmin) 
//        	user = principal.getKeycloakSecurityContext().getToken().getPreferredUsername();
        	user = "ADMIN_USER";
        
        log.info("getAllApprovazioniByRequestUserByRequestUser - user: {} - isAdmin: {}", user, isAdmin);
        
		return user;
	}
    
	public ApprovazioneDto getApprovazioneById(ApprovazioneByIdRequest approvazioneByIdRequest) {

		log.debug("INIZIO getApprovazioneById - approvazioneByIdRequest: {}", approvazioneByIdRequest);

		Approvazioni approvazione = approvazioniService.getApprovazioneById(approvazioneByIdRequest.getId());

		ApprovazioneDto approvazioneDto = modelMapper.map(approvazione, ApprovazioneDto.class);

		log.debug("FINE getApprovazioneById - approvazioneDto: " + approvazioneDto);

		return approvazioneDto;

	}

    public ApprovazioneDto createApprovazione(CreateApprovazioneRequest createApprovazioneRequest) {

        log.debug("INIZIO createApprovazione - createApprovazioneRequest: {}", createApprovazioneRequest);

        Approvazioni approvazione = modelMapper.map(createApprovazioneRequest, Approvazioni.class);
        
        Approvazioni approvazioneSaved = approvazioniService.createApprovazione(approvazione);
        
        ApprovazioneDto approvazioneSavedDto = modelMapper.map(approvazioneSaved, ApprovazioneDto.class);
        
        sendEmailToAdmin();

        log.debug("FINE createApprovazione - approvazioneSavedDto: {}", approvazioneSavedDto);

        return approvazioneSavedDto;

    }
    
    public ApprovazioneDto createApprovazioneReserved(CreateApprovazioneRequest createApprovazioneRequest) {

        log.debug("INIZIO createApprovazioneReserved - createApprovazioneRequest: {}", createApprovazioneRequest);

        Approvazioni approvazione = modelMapper.map(createApprovazioneRequest, Approvazioni.class);
        
        Approvazioni approvazioneSaved = approvazioniService.createApprovazioneReserved(approvazione);
        
        ApprovazioneDto approvazioneSavedDto = modelMapper.map(approvazioneSaved, ApprovazioneDto.class);
        
        log.debug("FINE createApprovazioneReserved - approvazioneSavedDto: {}", approvazioneSavedDto);

        return approvazioneSavedDto;

    }
    
//    @SuppressWarnings("unchecked")
	private void sendEmailToAdmin() {
    	
    	log.info("INIZIO sendEmailToAdmin");
//    	log.info("sendEmailToAdmin - keyclockAuthServerUrl: {}", keyclockAuthServerUrl);
//    	log.info("sendEmailToAdmin - realm: {}", realm);
//        
//        KeycloakSecurityContext context = (KeycloakSecurityContext) request.getAttribute(KeycloakSecurityContext.class.getName());
//            
//        Keycloak keycloak = KeycloakBuilder.builder()
//                                            .serverUrl(keyclockAuthServerUrl)
//                                            .realm(realm)
//                                            .authorization(context.getTokenString())
//                                            .resteasyClient(new ResteasyClientBuilder().connectionPoolSize(20).build())
//                                            .build();
//        
//        RealmResource realmResource = keycloak.realm(realm); 
//        
//        UsersResource users = realmResource.users();
//        
//        log.info("sendEmailToAdmin - users: {}", users);
//        
//        List<UserRepresentation> usersList = users.list();
//        
//        log.info("sendEmailToAdmin - usersList: {}", usersList);
        
        List<String> mailingList = new ArrayList<String>();
//        for (UserRepresentation userRepresentation : usersList) {
//        	ResponseEntity<Object> response = restTemplateNoBalanced.getForEntity( keyclockAuthServerUrl + "/admin/realms/" + realm + "/users/" + userRepresentation.getId() + "/role-mappings", Object.class);
//			LinkedHashMap<String, ?> map = (LinkedHashMap<String, ?>)response.getBody();
//        	Set<String> setUser = map.keySet();
//
//        	for (Iterator<String> i = setUser.iterator();i.hasNext();) {
//        		String user = i.next();
//        		if ("realmMappings".equals( user )) {
//					List<HashMap<?, ?>> num = (List<HashMap<?, ?>>)map.get(user);
//        			for (HashMap<?, ?> elem : num) {
//        				String role = (String) elem.get("name");
//    	            	if ( Roles.ADMIN.getRole().equals( role ) ) {
//    	            		if ( null != userRepresentation.getEmail() ) mailingList.add( userRepresentation.getEmail() );
//		            	}
//        			}
//        		}
//        		
//        	}
//        }
        
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String formatDateTime = now.format(formatter);
        
        log.info("sendEmailToAdmin - mailingList: {}", mailingList);
        
        if (!mailingList.isEmpty()) {
        	
        	 String text = "<html> Nella piattaforma e' stata inserita una nuova richiesta per l'approvazione di secondo livello. <br>" +
                     "Cordiali saluti. </html>";
        	 
        	sendEmail(mailingList, "Approvazione in attesa - ".concat(formatDateTime), text);
        }
        
        log.info("FINE sendEmailToAdmin");
        
	}
    
    private Boolean sendEmail(List<String> to, String subject, String text) {
        log.debug("START sendEmail to {} - subject {} - text: {}", to, subject, text);
        boolean result = false;
        try {
            emailService.sendToMultiple(to, subject, text);
            log.info("Email inviata con successo a : {}", to);
            result = true;
        } catch (Exception ex) {
            log.error("Errore nell'invio delle emai: {}", ex.getMessage());
        }
        log.info("END sendEmail result {}", result ? "success" : "failed");
        return result;
    }

	public Boolean confermaApprovazione(ApprovazioneByIdRequest approvazioneByIdRequest) throws Exception {

        log.debug("INIZIO confermaApprovazione - approvazioneByIdRequest: {}", approvazioneByIdRequest);

        ApprovazioneDto approvazioneDto = getApprovazioneById(approvazioneByIdRequest);
        
        Boolean esito = null;
        
        if ( Operation.CREATE_CONF.getOperation().equals( approvazioneDto.getOperation() ) ) esito = modifyConfigurazioneToConfigurazioni( approvazioneDto, Operation.CREATE_CONF, approvazioneByIdRequest.getStatus() );
        else if ( Operation.UPDATE_CONF.getOperation().equals( approvazioneDto.getOperation() ) ) esito = modifyConfigurazioneToConfigurazioni( approvazioneDto, Operation.UPDATE_CONF, approvazioneByIdRequest.getStatus() );
        else if ( Operation.DELETE_CONF.getOperation().equals( approvazioneDto.getOperation() ) ) esito = modifyConfigurazioneToConfigurazioni( approvazioneDto, Operation.DELETE_CONF, approvazioneByIdRequest.getStatus() );
        
        log.debug("FINE confermaApprovazione - esito: {} - approvazioneDto: {}", esito, approvazioneDto);
        
        return esito;

    }
	
    public ApprovazioneDto updateApprovazione(UpdateApprovazioneRequest updateApprovazioneRequest) {

        log.debug("INIZIO updateApprovazione - updateApprovazioneRequest: {}", updateApprovazioneRequest);

        Approvazioni approvazioneToUpdate = approvazioniService.getApprovazioneById(updateApprovazioneRequest.getId());
        
        modelMapper.map(updateApprovazioneRequest, approvazioneToUpdate);
        
        Approvazioni approvazioneSaved = approvazioniService.updateApprovazione(approvazioneToUpdate);
        
        ApprovazioneDto contattoSavedDto = modelMapper.map(approvazioneSaved, ApprovazioneDto.class);

        log.debug("FINE updateApprovazione - approvazioneSavedDto: {}", contattoSavedDto);

        return contattoSavedDto;
    }

    public void deleteApprovazioneById(ApprovazioneByIdRequest approvazioneByIdRequest) {

        log.debug("INIZIO deleteApprovazioneById - approvazioneByIdRequest: {}", approvazioneByIdRequest);

        approvazioniService.deleteApprovazioneById( approvazioneByIdRequest.getId() );

        log.debug("FINE deleteApprovazioneById");

    }
    
    private Boolean modifyConfigurazioneToConfigurazioni( ApprovazioneDto approvazioneDto, Operation operation, Status status ) throws Exception {
    	
    	String infoClob = approvazioneDto.getInfo();
    			
    	log.debug("INIZIO modifyConfigurazioneToConfigurazioni - infoClob: {}", infoClob );
    	
    	Boolean response = true;
    	String message = null;
    	
    	com.google.gson.Gson gson = new com.google.gson.Gson();
    	
    	StoricoConfigurazioni storicoConfigurazione = gson.fromJson(infoClob, StoricoConfigurazioni.class);
    	storicoConfigurazione.setUtente( approvazioneDto.getRequestUser() );
    	storicoConfigurazione.setMotivazione( operation.name() );
    	storicoConfigurazione.setConfInfo(infoClob);
    	
    	if (Status.DONE.equals( status )) {
    		
    		ConfermaCreateUserToTemplateCommitCallback modifyConfigurazioneToConfigurazioniCommitCallback = approvazioniService.confermaCreateUserToTemplate( operation, storicoConfigurazione, status );
    	
			response = modifyConfigurazioneToConfigurazioniCommitCallback.getResponse();
			status = modifyConfigurazioneToConfigurazioniCommitCallback.getStatus();
			message = modifyConfigurazioneToConfigurazioniCommitCallback.getMessage();
			
    		log.info("response: {}", response );
    		log.info("status: {}", status );
    		log.info("message: {}", message );
    		
	    	if ( !response ) throw new ApprovazioneException( message );
	    	
	    	if ( response ) sendEmailToUser( storicoConfigurazione.getUtente(), status );
			
    	}
    	else sendEmailToUser( storicoConfigurazione.getUtente(), status );
    	
    	UpdateApprovazioneRequest updateApprovazioneRequest = modelMapper.map(approvazioneDto, UpdateApprovazioneRequest.class);
    	updateApprovazioneRequest.setResultDate( LocalDateTime.now() );
    	updateApprovazioneRequest.setStatus( status );
    	approvazioneDto = this.updateApprovazione( updateApprovazioneRequest );
    	
    	log.debug("FINE modifyConfigurazioneToConfigurazioni - response: {} - approvazioneDto: {}", response, approvazioneDto );
    	
    	return response;
    	
    }
	
	private void sendEmailToUser( String utente, Status status ) {
    	
    	log.info("INIZIO sendEmailToUser - utente: {} - status: {}", utente, status);
//    	log.info("sendEmailToUser - keyclockAuthServerUrl: {}", keyclockAuthServerUrl);
//    	log.info("sendEmailToUser - realm: {}", realm);
//    	
//        KeycloakSecurityContext context = (KeycloakSecurityContext) request.getAttribute(KeycloakSecurityContext.class.getName());
//            
//        Keycloak keycloak = KeycloakBuilder.builder()
//                                            .serverUrl(keyclockAuthServerUrl)
//                                            .realm(realm)
//                                            .authorization(context.getTokenString())
//                                            .resteasyClient(new ResteasyClientBuilder().connectionPoolSize(20).build())
//                                            .build();
//        
//        RealmResource realmResource = keycloak.realm(realm); 
//        
//        UsersResource users = realmResource.users();
//        
//        log.info("sendEmailToUser - users: {}", users);
//        
//        List<UserRepresentation> usersList = users.list();
//        
//        log.info("sendEmailToUser - usersList: {}", usersList);
//        
//        List<String> mailingList = usersList.stream()
//        	.filter( userRepresentation -> utente.equals( userRepresentation.getUsername() ) && null != userRepresentation.getEmail() )
//        	.map( userRepresentation -> userRepresentation.getEmail() )
//        	.collect( Collectors.toList() );
    	List<String> mailingList = new ArrayList<String>();
        
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String formatDateTime = now.format(formatter);
        
        log.info("sendEmailToUser - mailingList: {}", mailingList);
        
        String text = null;
        String object = null;
        
        if (!mailingList.isEmpty()) {
        	
        	if (Status.DONE.equals( status )) {       	
        		text = "<html> Nella piattaforma MDM una tua richiesta in attesa e' stata approvata. <br>Cordiali saluti. </html>";
        		object = "Richiesta approvata - ".concat(formatDateTime);
        	} else if (Status.REJECTED.equals( status )) {
        		text = "<html> Nella piattaforma MDM una tua richiesta in attesa e' stata rifiutata. <br>Cordiali saluti. </html>";
        		object = "Richiesta rifiutata - ".concat(formatDateTime);
        	} 
        	 
        	sendEmail(mailingList, object, text);
        }
        
        log.info("FINE sendEmailToUser");
        
	}
    
}
