package my.maven.project.service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

//import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import my.maven.project.bean.dto.ResponseDto;
import my.maven.project.bean.dto.UsersDto;
import my.maven.project.bean.dto.approvazioni.CreateApprovazioneRequest;
import my.maven.project.bean.enums.Operation;
import my.maven.project.bean.enums.Status;
import my.maven.project.entity.Users;
import my.maven.project.exception.UsernameAlreadyExistsException;
import my.maven.project.repository.DetailsRepository;
import my.maven.project.repository.ProcedureRepository;
import my.maven.project.repository.TemplateRepository;
import my.maven.project.transaction_manager.TransactionAssistant;
import my.maven.project.transaction_manager.XAResourceProducerImpl;
import my.maven.project.transaction_manager.request.ModifyUserToApprovazioniCommitCallback;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2020
 * @Updated 15 Giugno 2023
 *
 */
@Service
@Slf4j
public class TemplateService {
	
	@Autowired
	TemplateRepository templateRepository;
	
	@Autowired
	DetailsRepository detailsRepository;
	
    @Autowired
    ProcedureRepository procedureRepository;
	
	@Autowired 
	@Qualifier("xa/modifyUserToApprovazioni")
	XAResourceProducerImpl modifyUserToApprovazioni;
	
    @Value("${approvazioni-uri}")
    private String approvazioniUri;
    
	@Autowired
	RestTemplate restTemplate;
	
//    @Autowired
//    LoadBalancerClient loadBalancerClient;	

    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class }, readOnly = true )
	public List<Users> getAllUsers() {
    	
    	log.debug("INIZIO getAllUsers");
		
		List<Users> users = templateRepository.findAll(Sort.by(Direction.ASC, "id")); // O IN CASO DI CHIAVE COMPOSTA: (Sort.by(Direction.ASC, "pk.userId", "pk.memberLevel");
		
		log.debug("FINE getAllUsers - usersList: {}", users);
		
		return users;
		
	}
    
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true)
    public List<Users> getAllUsersPaginated(int fromValue, int pageSize) {

        log.debug("INIZIO getAllUsersPaginated");
        
        int pageNumber = ( pageSize + fromValue ) / pageSize -1;
        
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(Direction.fromString("ASC"), "id")); // O Sort.by(Sort.Direction.DESC, "id")
        
        List<Users> users = templateRepository.findAll(pageable).getContent();

        log.debug("FINE getAllUsersPaginated - users: {}", users);

        return users;

    }
    
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true)
    public List<Users> getUsersByUsernameOrPassword(String expression) {

    	log.debug("INIZIO getUsersByUsernameAndPassword - expression: {}", expression);

    	expression = ( null != expression && !expression.isEmpty() ) ? "%".concat(expression).concat("%") : "%%";

    	List<Users> users = templateRepository.findByUsernameLikeIgnoreCaseOrPasswordLikeIgnoreCase(expression, expression);

    	log.debug("FINE getUsersByUsernameAndPassword - users: {}", users);

    	return users;
    	
    } 
    
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true)
    public List<Users> getUsersByUsernameAndPassword(String username, String password) {
    	
        log.debug("INIZIO getUsersByUsernameAndPassword - username: {} - password: {}", username, password);
        
        username = ( null != username && !username.isEmpty() ) ? "%".concat(username).concat("%") : null;
        password = ( null != password && !password.isEmpty() ) ? "%".concat(password).concat("%") : null;
        
        List<Users> usersList = templateRepository.findByFilter(username, password);

        log.debug("FINE getUsersByUsernameAndPassword - usersList: {}", usersList);
        
        return usersList;
        
    }
    
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true)
    public List<Users> getUsersByFilter(String expression) {

    	log.debug("INIZIO getUsersByFilter - expression: {}", expression);

    	expression = ( null != expression && !expression.isEmpty() ) ? "%".concat(expression).concat("%") : "%%"; // VALORI null FANNO SCOPPIARE LE find Contains,Containing,Like

    	List<Users> users = templateRepository.findByUsernameLikeIgnoreCaseOrPasswordLikeIgnoreCase(expression, expression);

    	log.debug("FINE getUsersByFilter - users: {}", users);

    	return users;
    	
    } 
          
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class }, readOnly = true)
	public Users getUserById(Long userId) {
    	
    	log.debug("INIZIO getUserById - userId: {}", userId);
		
    	Users users = templateRepository.findById( userId )
		    .orElseThrow( () -> new NoSuchElementException( "Utente non trovato con id: ".concat( userId + "" ) ) ) // .get() -> java.util.NoSuchElementException: No value present
		;	
			
    	log.debug("FINE getUserById - users: {}", users);
		
		return users;
		
	}
    
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class } )
	public Users createUser(Users users) throws Exception {
    	
    	log.debug("INIZIO createUser - users: {}", users);
    	
    	controllaNomiDuplicati( users );
    	
		Users userSaved = templateRepository.save(users);
		
		log.debug("FINE createUser - userSaved: {}", userSaved);
		
		return userSaved;
		
	}
    
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class }, readOnly = true )
	public Users createUserReserved(Users users) throws Exception {
    	
    	log.debug("INIZIO createUserReserved - users: {}", users);
    	
    	controllaNomiDuplicati( users );
    	
		Users userSaved = templateRepository.save(users);
		
		log.debug("FINE createUserReserved - userSaved: {}", userSaved);
		
		return userSaved;
		
	}
    
    private void controllaNomiDuplicati(Users users) {
    	
    	log.debug("INIZIO controllaNomiDuplicati - nome: {}", users.getUsername());
    	
    	if ( templateRepository.existsByUsernameIgnoreCase( users.getUsername() ) ) {
    		throw new UsernameAlreadyExistsException("Utente gia' esistente con username " + users.getUsername() );
    	}
    	
    	log.debug("FINE controllaNomiDuplicati - nome: {}", users.getUsername());
    	
    }
    
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class } )
	public Users updateUser(Users users) {
    	
    	log.debug("INIZIO updateUser - users: {}", users);
		
    	Optional.ofNullable( users.getId() ).flatMap(templateRepository::findById)
    		.orElseThrow( () -> new EntityNotFoundException( "Utente non trovato con id: ".concat( users.getId() + "" ) ) );
    	
		Users userSaved = templateRepository.save(users);
		
		log.debug("FINE updateUser - userSaved: {}", userSaved);
		
		return userSaved;
		
	}
    
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class }, readOnly = true )
	public Users updateUserReserved(Users users) {
    	
    	log.debug("INIZIO updateUserReserved - users: {}", users);
		
    	templateRepository.findById(users.getId())
    		.orElseThrow( () -> new EntityNotFoundException( "Utente non trovato con id: ".concat( users.getId() + "" ) ) );
    	
		Users userSaved = templateRepository.save(users);
		
		log.debug("FINE updateUserReserved - userSaved: {}", userSaved);
		
		return userSaved;
		
	}
    
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class } )
	public void deleteUser(Long userId) {
    	
    	log.debug("INIZIO deleteUser - userId: {}", userId);
		
    	if (templateRepository.existsById( userId )) {
    		templateRepository.deleteById( userId );
		} else {
            throw new EntityNotFoundException("Utente non trovato con id: ".concat( userId.toString() ) );
        }
    	
    	log.debug("FINE deleteUser");
		
	}
    
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class }, readOnly = true )
	public void deleteUserReserved(Long userId) {
    	
    	log.debug("INIZIO deleteUserReserved - userId: {}", userId);
		
    	if (templateRepository.existsById( userId )) {
    		templateRepository.deleteById( userId );
		} else {
            throw new EntityNotFoundException("Utente non trovato con id: ".concat( userId.toString() ) );
        }
    	
    	log.debug("FINE deleteUserReserved");
		
	}
    
    /**
     * ALTERMATIVA USANDO SEMPRE LA FIND DELL'INTERFACCIA MA TIPIZZATA CON Example<S> E VALORIZZANDO IL RELATIVO CAMPO DA RICERCARE
     * ANCHE PER EFFETTUARE RICERCHE IN DB CON I CRITERI DI RICERCA:
     * 
     * IN CASO DI ESTRAZIONE CON CAMPI DI TIPO BLOB HA DATO IL SEGUENTE ERRORE: ORA-00932: tipi di dati incoerenti: previsto -, ottenuto CLOB
     * ANCHE SE DAI LOG DELLA QUERY IL CAMPO CLOB ERA VALORIZZATO CORRETTAMENTE
     */
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class }, readOnly = true)
	public Users deleteUserExample(Long userId) {
    	
    	log.debug("INIZIO getUserById - userId: {}", userId);
		
    	Users users = Users.builder()
    			.id(userId)
    			.build();

    	Example<Users> example = Example.of(users);

    	List<Users> usersByFilter = templateRepository.findAll(example);
    	
    	templateRepository.deleteAll(usersByFilter); // ALTERNATIVA VINCENTE PER ELIMINARE TUTTE GLI UTENTI GIA' FILTRATI SENZA FARE IL forEach PER OGNI SINGOLO USERS
    	
    	log.debug("FINE getUserById - users: {}", users);
		
		return users;
		
	}
    
	@Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
	public Boolean modifyUserToApprovazioni( String userJson, String motivazione, String operazioneStorico, String user, Operation operation ) throws Exception {
		
		log.debug("INIZIO modifyConfigurazioneToApprovazioni - configurazioneId: {} - motivazione: {} - operazione: {} - user: {} - operation: {}", /*configurazioneId configurazione.getId(),*/ motivazione, operazioneStorico, user, operation);
		
		Boolean result = createApprovazioneToApprovazioni(user, LocalDateTime.now(), Operation.CREATE_USER, userJson);
        
        log.debug("FINE modifyConfigurazioneToApprovazioni - result: {}", result);
        
        return result;
        
	}
	
	@Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true)
	public Boolean modifyUserToApprovazioniReserved( String userJson, String motivazione, String operazioneStorico, String user, Operation operation ) throws Exception {
		
		log.debug("INIZIO modifyUserToApprovazioniReserved - configurazioneId: {} - motivazione: {} - operazione: {} - user: {} - operation: {}", /*configurazioneId configurazione.getId(),*/ motivazione, operazioneStorico, user, operation);
		
		Boolean result = createApprovazioneToApprovazioni(user, LocalDateTime.now(), Operation.CREATE_USER, userJson);
        
        log.debug("FINE modifyUserToApprovazioniReserved - result: {}", result);
        
        return result;
        
	}
	
	//    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class}, readOnly = true)
//    public Password getPasswordById(Long passwordId) {
//
//        log.debug("INIZIO getPasswordById - passwordId: {}", passwordId);
//
//        Password password = passwordRepository.findById( passwordId )
//                .orElseThrow(() -> new NoSuchElementException("Nessuna password trovata con ID: " + passwordId)) 
//                ;
//
//        log.debug("FINE getPasswordById - password: {}", password);
//
//        return password;
//
//    }
//
//    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
//    public Password updatePassword(Password password) {
//
//        log.debug("INIZIO updatePassword - password: {}", password);
//        
//        Password passwordSaved = passwordRepository.save(password);
//        
//        log.debug("FINE updatePassword - passwordSaved: {}", passwordSaved);
//
//        return passwordSaved;
//
//    }  
    
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class }, readOnly = true)
	public void callProcedure() {

        try { procedureRepository.PROC_FIND_ALL(); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.PROC_FIND_ALL2() ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.PROC_FIND_ALL_IN("abc", 1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.PROC_FIND_ALL_OUT() ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.PROC_FIND_ALL_IN_OUT("abc") ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.PROC_FIND_ALL_IN_OUT2(1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.PROC_FIND_ALL_IN_OUT3(1) ); } catch (Exception e) { System.out.println(e); }

        try { procedureRepository.callDefaultProcFindAll(); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callDefaultProcFindAll2() ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callDefaultProcFindAllIn("abc", 1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callDefaultProcFindAllOut() ); } catch (Exception e) { System.out.println(e); } 
        try { System.out.println( procedureRepository.callDefaultProcFindAllInOut("abc") ); } catch (Exception e) { System.out.println(e); } 
        try { System.out.println( procedureRepository.callDefaultProcFindAllInOut2(1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callDefaultProcFindAllInOut3(1) ); } catch (Exception e) { System.out.println(e); }
                
        try { procedureRepository.callValueProcFindAll(); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callValueProcFindAll2() ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callValueProcFindAllIn("abc", 1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callValueProcFindAllOut() ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callValueProcFindAllInOut("abc") ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callValueProcFindAllInOut2(1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callValueProcFindAllInOut3(1) ); } catch (Exception e) { System.out.println(e); }
        
        try { procedureRepository.callProcNameProcFindAll(); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callProcNameProcFindAll2() ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callProcNameProcFindAllIn("abc", 1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callProcNameProcFindAllOut() ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callProcNameProcFindAllInOut("abc") ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callProcNameProcFindAllInOut2(1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.callProcNameProcFindAllInOut3(1) ); } catch (Exception e) { System.out.println(e); }
        
        try { procedureRepository.getNamedProcFindAll(); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNamedProcFindAll2() ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNamedProcFindAllIn("abc", 1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNamedProcFindAllOut() ); } catch (Exception e) { System.out.println(e); } 
        try { System.out.println( procedureRepository.getNamedProcFindAllInOut("abc") ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNamedProcFindAllInOut2(1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNamedProcFindAllInOut3(1) ); } catch (Exception e) { System.out.println(e); }
        
        try { procedureRepository.getNativeProcFindAll(); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNativeProcFindAll2() ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNativeProcFindAllIn("abc", 1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNativeProcFindAllOut() ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNativeProcFindAllInOut("abc") ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNativeProcFindAllInOut2(1) ); } catch (Exception e) { System.out.println(e); }
        try { System.out.println( procedureRepository.getNativeProcFindAllInOut3(1) ); } catch (Exception e) { System.out.println(e); }
        
//        try { procedureRepository.getTerminali(codiceTerminale, 16, 1, null); } catch (Exception e) { System.out.println(e); } // S.B.2.6.0:The parameter at position [4] was null. You need to call ParameterRegistration#enablePassingNulls(true) in order to pass null parameters.; nested exception is java.lang.IllegalArgumentException: The parameter at position [4] was null. You need to call ParameterRegistration#enablePassingNulls(true) in order to pass null parameters. - S.B.2.7.0 : IllegalArgumentException: Bind value [org.hibernate.jpa.TypedParameterValue@176364a4] was not of specified type [class java.lang.String
//        try { procedureRepository.getTerminali2(codiceTerminale, 16, 1, null); } catch (Exception e) { System.out.println(e); }
    }
    
	private Boolean createApprovazioneToApprovazioni( /*StoricoDistribuzioni storicoDistribuzione,*/ String requestUser, LocalDateTime requestDate, Operation operation, String json) throws Exception {
    	
		TransactionAssistant transactionAssistant = modifyUserToApprovazioni.getTransactionAssistant();

		ModifyUserToApprovazioniCommitCallback createDeleteapplicazioneToApprovazioniCommitCallback = (ModifyUserToApprovazioniCommitCallback) modifyUserToApprovazioni.getFactory().getCommitRollbackCallback();

//		createDeleteapplicazioneToApprovazioniCommitCallback.setStoricoDistribuzioni(storicoDistribuzione);
		createDeleteapplicazioneToApprovazioniCommitCallback.setRequestUser(requestUser);
		createDeleteapplicazioneToApprovazioniCommitCallback.setRequestDate(requestDate);
		createDeleteapplicazioneToApprovazioniCommitCallback.setOperation(operation);
		createDeleteapplicazioneToApprovazioniCommitCallback.setJson(json);

		String msResponse = transactionAssistant.executeInActiveTransaction( txid->{
					
	    	final String uri = approvazioniUri.concat("/approvazioni/createApprovazioneReserved");
	    	
//	    	com.google.gson.Gson gson = new com.google.gson.Gson();
//	    	
//	    	String storicoConfigurazioniJson = gson.toJson(storicoDistribuzione);
	        
	    	CreateApprovazioneRequest request = CreateApprovazioneRequest.builder()
//	        		.requestUser(	storicoDistribuzioni.getUtente() )
//	        	    .requestDate(   storicoDistribuzioni.getDataOperazione().toLocalDateTime() )
	        		.requestUser(	requestUser )
	        		.requestDate(   requestDate )
	        	    .operation(		operation.getOperation() )
	        	    .status( 		Status.PENDING)
//	        	    .info(			storicoConfigurazioniJson )
	        	    .info(			json )
	        	    .build();
	        
	    	restTemplate.postForObject(uri, request, ResponseDto.class);
	    	
			return "executeInActiveTransaction - txid -> "+txid;

		});

		log.debug("FINE createApprovazioneToApprovazioni - msResponse: {}", msResponse);
		
    	return true;
    	
	} 	

}
