package my.maven.project.transaction_manager.request;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

//import my.maven.project.distribuzioni.bean.dto.ResponseDto;
//import my.maven.project.distribuzioni.bean.dto.approvazioni.CreateApprovazioneRequest;
//import my.maven.project.distribuzioni.entity.StoricoDistribuzioni;
//import my.maven.project.distribuzioni.enums.Operation;
//import my.maven.project.distribuzioni.enums.Status;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import my.maven.project.bean.dto.ResponseDto;
import my.maven.project.bean.dto.approvazioni.CreateApprovazioneRequest;
import my.maven.project.bean.enums.Operation;
import my.maven.project.bean.enums.Status;
import my.maven.project.transaction_manager.CommitRollbackCallback;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 01 Marzo 2023
 * 
 */
@Component
@Slf4j
@Setter
public class ModifyUserToApprovazioniCommitCallback implements CommitRollbackCallback {

	private static final long serialVersionUID = 749647099244159520L;

	@Autowired
    @Qualifier("restTemplate")
    RestTemplate restTemplate;
	
    @Value("${approvazioni-uri}")
    private String approvazioniUri;
    
//    StoricoDistribuzioni storicoDistribuzioni;
    String requestUser;
    LocalDateTime requestDate;
    Operation operation;
    String json;

	@Override
	public void rollback(String txid) throws Exception {

		log.debug("INIZIO rollback modify User To Approvazioni - txid: {} - requestUser: {} - requestDate: {} - operation: {} - json: {}", txid, requestUser, requestDate, operation, json);
		
	}
	
	@Override
	public void commit(String txid) throws Exception {
		
    	log.debug("INIZIO commit modify User To Approvazioni - txid: {} - requestUser: {} - requestDate: {} - operation: {} - json: {}", txid, requestUser, requestDate, operation, json);
    	
    	final String uri = approvazioniUri.concat("/approvazioni/createApprovazione");
    	
//    	com.google.gson.Gson gson = new com.google.gson.Gson();
//    	
//    	String storicoConfigurazioniJson = gson.toJson(storicoDistribuzioni);
        
    	CreateApprovazioneRequest request = CreateApprovazioneRequest.builder()
//    		.requestUser(	storicoDistribuzioni.getUtente() )
//    	    .requestDate(   storicoDistribuzioni.getDataOperazione().toLocalDateTime() )
    		.requestUser(	requestUser )
    		.requestDate(   requestDate )
    	    .operation(		operation.getOperation() )
    	    .status( 		Status.PENDING)
//    	    .info(			storicoConfigurazioniJson )
    	    .info(			json )
    	    .build();
        
    	restTemplate.postForObject(uri, request, ResponseDto.class);
    		
    	log.debug("FINE commit modify User To Approvazioni");

	}

}
