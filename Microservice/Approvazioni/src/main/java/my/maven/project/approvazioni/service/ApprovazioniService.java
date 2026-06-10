package my.maven.project.approvazioni.service;

import java.util.List;
import java.util.NoSuchElementException;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import my.maven.project.approvazioni.dto.ResponseDto;
import my.maven.project.approvazioni.dto.ResponseDto.ResponseInfo;
import my.maven.project.approvazioni.dto.configurazioni.Configurazione;
import my.maven.project.approvazioni.dto.configurazioni.StoricoConfigurazioni;
import my.maven.project.approvazioni.entity.Approvazioni;
import my.maven.project.approvazioni.enums.Operation;
import my.maven.project.approvazioni.enums.Status;
import my.maven.project.approvazioni.repository.ApprovazioniRepository;
import my.maven.project.approvazioni.transaction_manager.TransactionAssistant;
import my.maven.project.approvazioni.transaction_manager.XAResourceProducerImpl;
import my.maven.project.approvazioni.transaction_manager.request.ConfermaCreateUserToTemplateCommitCallback;

import lombok.extern.slf4j.Slf4j;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 07 Ottobre 2022
 * 
 */
@Service
@Slf4j
public class ApprovazioniService {

    @Autowired
    ApprovazioniRepository approvazioniRepository;
    
    @Autowired
    @Qualifier("restTemplate")
    RestTemplate restTemplate;
    
    @Value("${ms-template-base-uri}")
    private String templateBaseUri;
    
	@Autowired 
	@Qualifier("xa/confermaCreateUserToTemplate")
	XAResourceProducerImpl confermaCreateUserToTemplate;
    
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true)
    public List<Approvazioni> getAllApprovazioniByRequestUser(String user) {

        log.debug("INIZIO getAllApprovazioniByRequestUser - user: {}", user);
        
        List<Approvazioni> approvazioni = approvazioniRepository.findAllByRequestUserAndStatusPending( user );

        log.debug("FINE getAllApprovazioniByRequestUser - approvazioni: {}", approvazioni);

        return approvazioni;
    }
    
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true)
    public List<Approvazioni> getAllStoricoApprovazioniByRequestUser(String user) {

        log.debug("INIZIO getAllStoricoApprovazioniByRequestUser - user: {}", user);
        
        List<Approvazioni> approvazioni = approvazioniRepository.findAllByRequestUserAndStatusNotPending( user );

        log.debug("FINE getAllStoricoApprovazioniByRequestUser - approvazioni: {}", approvazioni);

        return approvazioni;
    }
    
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true)
    public Approvazioni getApprovazioneById(Long approvazioneId) {

        log.debug("INIZIO getApprovazioneById - approvazioneId: {}", approvazioneId);

        Approvazioni approvazione = approvazioniRepository.findById( approvazioneId )
                .orElseThrow(() -> new NoSuchElementException( "Approvazione non trovato con id: ".concat(approvazioneId+"") ));

        log.debug("FINE getApprovazioneById - approvazione: {}", approvazione);

        return approvazione;

    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public Approvazioni createApprovazione(Approvazioni approvazione) {

        log.debug("INIZIO createApprovazione - approvazione: {}", approvazione);

        Approvazioni approvazioneSaved = approvazioniRepository.save(approvazione);

        log.debug("FINE createApprovazione - approvazioneSaved: {}", approvazioneSaved);

        return approvazioneSaved;
    }
    
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true)
    public Approvazioni createApprovazioneReserved(Approvazioni approvazione) {

        log.debug("INIZIO createApprovazioneReserved - approvazione: {}", approvazione);

        Approvazioni approvazioneSaved = approvazioniRepository.save(approvazione);

        log.debug("FINE createApprovazioneReserved - approvazioneSaved: {}", approvazioneSaved);

        return approvazioneSaved;
    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public Approvazioni updateApprovazione(Approvazioni approvazione) {

        log.debug("INIZIO updateApprovazione - approvazione: {}", approvazione);

        approvazioniRepository.findById( approvazione.getId() )
        	.orElseThrow(() -> new EntityNotFoundException( "Approvazione non trovato con id: ".concat(approvazione.getId()+"") ));
        
        Approvazioni approvazioneSaved = approvazioniRepository.save(approvazione);

        log.debug("FINE updateApprovazione - approvazioneSaved: {}", approvazioneSaved);

        return approvazioneSaved;
    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public void deleteApprovazioneById(Long approvazioneId) {

        log.debug("INIZIO deleteApprovazioneById - approvazioneId: {}", approvazioneId);

        if (approvazioniRepository.existsById(approvazioneId)) {
            approvazioniRepository.deleteById(approvazioneId);
        } else {
            throw new EntityNotFoundException( "Approvazione non trovato con id: ".concat(approvazioneId+"") );
        }

        log.debug("FINE deleteApprovazioneById");
    }
    
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
	public ConfermaCreateUserToTemplateCommitCallback confermaCreateUserToTemplate( Operation operation, StoricoConfigurazioni storicoConfigurazioni, Status status ) throws Exception {
    	
		log.debug("INIZIO confermaCreateUserToTemplate - operation: {} - storicoConfigurazioni: {} - status: {}", operation, storicoConfigurazioni, status );
        
		ConfermaCreateUserToTemplateCommitCallback confermaCreateUserToTemplateCommitCallback = null;
	    	
		TransactionAssistant transactionAssistant = confermaCreateUserToTemplate.getTransactionAssistant();

		confermaCreateUserToTemplateCommitCallback = (ConfermaCreateUserToTemplateCommitCallback) confermaCreateUserToTemplate.getFactory().getCommitRollbackCallback();

		confermaCreateUserToTemplateCommitCallback.setInfoClob( storicoConfigurazioni.getConfInfo() );
		confermaCreateUserToTemplateCommitCallback.setOperation( operation );
		confermaCreateUserToTemplateCommitCallback.setMotivazione( storicoConfigurazioni.getMotivazione() );
		confermaCreateUserToTemplateCommitCallback.setUtente( storicoConfigurazioni.getUtente() );
		confermaCreateUserToTemplateCommitCallback.setStatus(status);
		confermaCreateUserToTemplateCommitCallback.setResponse(true);

		String msResponse = transactionAssistant.executeInActiveTransaction( txid->{
			
		    Boolean response = null;
		    String message = null;
			
	    	com.google.gson.Gson gson = new com.google.gson.Gson();
	    	   
	    	Configurazione request = gson.fromJson(storicoConfigurazioni.getConfInfo(), Configurazione.class);
	    	request.setUser( storicoConfigurazioni.getUtente() );
	    	
	    	String endpoint = null;
	    	
	    	if ( Operation.CREATE_CONF.equals( operation ) ) endpoint = "createUserPostApprovazioneReserved";
	        else if ( Operation.UPDATE_CONF.equals( operation ) ) endpoint = "updateUserPostApprovazioneReserved";
	        else if ( Operation.DELETE_CONF.equals( operation ) ) endpoint = "deleteUserPostApprovazioneReserved";
			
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
	    		response = false;
	    		message = messageErrorHandler(e);
	    	}
	    	
    		log.info("response: {}", response );
    		log.info("status: {}", status );
    		log.info("message: {}", message );
    		
			return "executeInActiveTransaction - txid -> "+txid;
			
		});

		log.debug("FINE confermaCreateUserToTemplate - msResponse: {}", msResponse);

    	return confermaCreateUserToTemplateCommitCallback;
        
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
