package my.maven.project.approvazioni.transaction_manager.request;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import my.maven.project.approvazioni.dto.ResponseDto;
import my.maven.project.approvazioni.dto.ResponseDto.ResponseInfo;
import my.maven.project.approvazioni.dto.configurazioni.Configurazione;
import my.maven.project.approvazioni.enums.Operation;
import my.maven.project.approvazioni.enums.Status;
import my.maven.project.approvazioni.transaction_manager.CommitRollbackCallback;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 01 Marzo 2023
 * 
 */
@Component
@Slf4j
@Getter
@Setter
public class ConfermaCreateUserToTemplateCommitCallback implements CommitRollbackCallback {

	private static final long serialVersionUID = 7349952451444193312L;

	@Autowired
    @Qualifier("restTemplate")
    RestTemplate restTemplate;
    
	@Value("${ms-template-base-uri}")
	private String templateBaseUri;
	
	private String suffixUri = "";

	String infoClob;
	Operation operation;
    String motivazione;
    String utente;
    
    Boolean response;
    Status status;
    String message;

	@Override
	public void rollback(String txid) throws Exception {

		log.debug("INIZIO rolback - txid: {} - operation: {} - motivazione: {} - utente: {}", txid, operation, motivazione, utente);
		
//		 suffixUri = "Rollback";
//		 
//		 commit(txid);
		 
		 log.debug("FINE rolback - txid: {} - operation: {} - motivazione: {} - utente: {}", txid, operation, motivazione, utente);
		
	}
	
	@Override
	public void commit(String txid) throws Exception {
		
    	log.debug("INIZIO commit - txid: {} - operation: {} - motivazione: {} - utente: {}", txid, operation, motivazione, utente);
    	
    	com.google.gson.Gson gson = new com.google.gson.Gson();
    	   
    	Configurazione request = gson.fromJson(infoClob, Configurazione.class);
    	request.setUser( utente );
    	
    	String endpoint = null;
    	
    	if ( Operation.CREATE_CONF.equals( operation ) ) endpoint = "createUserPostApprovazione" + suffixUri;
        else if ( Operation.UPDATE_CONF.equals( operation ) ) endpoint = "updateUserPostApprovazione" + suffixUri;
        else if ( Operation.DELETE_CONF.equals( operation ) ) endpoint = "deleteUserPostApprovazione" + suffixUri;
		
    	final String uriFind = templateBaseUri.concat( endpoint );
        
    	try {
    		ResponseDto<?> responseTmp = restTemplate.postForObject(uriFind, request, ResponseDto.class);

    		for (ResponseInfo info : responseTmp.getInfo() ) { 
    			if ( !"200".equals( info.getErrorCode()) ) {
    				response = false;
    				message = info.getErrorDesc();
    			}
    		}
    	}
    	catch (Exception e) {
    		log.error("ERRORE: {}", e );
    		status = Status.ERROR;
    		response = false;
    		message = messageErrorHandler(e);
    	}
    		
    	log.debug("FINE commit - txid: {} - status: {} - response: {} - message: {}", txid, status, response, message);

	}
	
	private String messageErrorHandler( Exception e ) {
		com.google.gson.Gson gson = new com.google.gson.Gson();
		String msg = e.getLocalizedMessage();
		String message = "Errore durante la chiamata al servizio";
		try {
			String subStr = msg.substring(7, msg.length()-1);
			ResponseDto<?> responseDto = gson.fromJson(subStr, ResponseDto.class);
			List<ResponseInfo> responseInfoList = responseDto.getInfo();
			ResponseInfo responseInfo = responseInfoList.get(0);
			message = responseInfo.getErrorDesc();
		} catch(Exception ex) {
			log.error("Errore nel parsing del messaggio di risposta: {}", ex);
		}
		return message;
	}

}
