package my.maven.project.controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import my.maven.project.bean.dto.CreateUserRequest;
import my.maven.project.bean.dto.DownloadFileRequest;
import my.maven.project.bean.dto.DownloadGetFileRequestDto;
import my.maven.project.bean.dto.ExportUserDto;
import my.maven.project.bean.dto.FindAllUsersPaginatedRequest;
import my.maven.project.bean.dto.FindUsersByFilterRequest;
import my.maven.project.bean.dto.FindUsersByUsernameAndPasswordRequest;
import my.maven.project.bean.dto.ResponseDto;
import my.maven.project.bean.dto.UpdateUserRequest;
import my.maven.project.bean.dto.UploadFileRequest;
import my.maven.project.bean.dto.UploadMultiFileRequest;
import my.maven.project.bean.dto.UploadMultiFileResponse;
import my.maven.project.bean.dto.UserByIdRequest;
import my.maven.project.bean.dto.UsersDto;
import my.maven.project.bean.dto.approvazioni.UserPostApprovazioneRequest;
import my.maven.project.config.FileUploadConfig;
import my.maven.project.facade.TemplateFacade;
import my.maven.project.service.FilesStorageService;

/**
 * http://localhost:8080/Template/template/
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2020
 * @Updated 15 Giugno 2023
 *
 * IN CASO DI AUTH SERVER: curl -X POST --user 'fooClientIdPassword:secret' -d "grant_type=password&username=user1&password=user1" http://localhost:8081/security-server/oauth/token
 *
 * IN CASO DI CHIAMATA CON LA SICUREZZA, APPENDERE AD OGNI METODO IL PARAMETRO Authentication auth o Principal principal I QUALI VENGONO BINDATI DALLO STESSO OGGETTO
 //        auth.getAuthorities().stream().forEach( grantAuthority -> {
//        	SimpleGrantedAuthority simpleGrantAuthority = (SimpleGrantedAuthority) grantAuthority;
//        	
//        	simpleGrantAuthority.getAuthority();
//        });
// VEDERE L'USO DELL'ANNOTATION @AuthenticationPrincipal
 *
 */
//@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/template")
//@Validated
@Slf4j
public class TemplateController {
	
	@Autowired
	TemplateFacade templateFacade;
	
	@Autowired
	FilesStorageService storageService;
	
	@Autowired
	FileUploadConfig multimediaConfig;
	
//	@Autowired
//	public TemplateController(TemplateConfig templateConfig) {
//		log.debug("TemplateController - Costruttore");
//		this.multimediaConfig = templateConfig;
//	}
	
	@PostConstruct
	public void init() {
		log.debug("TemplateController - @PostConstruct - init");
	}
	
	@Before(value = "")
    protected void setUp() {
		log.debug("TemplateController - @Before - init");
    }
	
	// curl -v -X GET -H "Content-type:application/json" http://localhost:8082/Template/template/findAllUsers
	// curl -v -X GET -H "Content-type:application/json" http://localhost:8080/TemplateAPI/Template/template/findAllUsers
	// curl -v -X GET -H "Content-type:application/json" -H "Authorization: Bearer xxxx" http://localhost:8080/TemplateAPI/Template/template/findAllUsers
    @Operation(
            summary = "/template/findAllUsers",
            description = "Ritorna tutti gli utenti presenti nel DB."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista di utenti presenti nel DB."
    )
	
	@GetMapping(
		value="/findAllUsers",
		headers="Accept=application/json",
		produces = MediaType.APPLICATION_JSON_VALUE
//	    consumes = MediaType.APPLICATION_JSON_VALUE 
	    )
	public ResponseEntity<List<UsersDto>> getAllUsers() {
		
		log.info("INIZIO getAllUsers");
		
		List<UsersDto> response = templateFacade.getAllUsers();
		
		log.info("FINE getAllUsers - response: {}", response);
		
		return ResponseEntity.ok(response);
		
	}
	
//	@ApiOperation(
//			value = "/template/findAllUserssPaginated",
//			notes = "Ritorna tutti gli utenti presenti nel db paginati"
//			)
//	@ApiResponse(
//			code = 200,
//			message = "Lista di Users presenti nel db paginati."
//			)
	@Operation(
			summary = "/template/findAllUsersPaginated",
			description = "Ritorna tutti gli utenti presenti nel DB paginati."
			)
	@ApiResponse(
			responseCode = "200",
			description = "Lista di Users presenti nel DB paginati."
			)
	@PostMapping(
		value = "/findAllUsersPaginated"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE
	    , consumes = MediaType.APPLICATION_JSON_VALUE )
	public ResponseEntity<ResponseDto<List<UsersDto>>> getAllUsersPaginated(
			@Valid 
			@Parameter(description = "Per questo endpoint vanno valorizzati i campi fromValue e pageSize:", name = "findAllUsersPaginatedRequest")			
			@RequestBody FindAllUsersPaginatedRequest findAllUsersPaginatedRequest /*, @PageableDefault(size = Integer.MAX_VALUE) Pageable pageable*/) {

		log.info("INIZIO getAllUsersPaginated");

		List<UsersDto> response = templateFacade.getAllUsersPaginated( findAllUsersPaginatedRequest );

		log.info("FINE getAllUsersPaginated - response: {}", response);

		return ResponseEntity.ok(ResponseDto.<List<UsersDto>>builder().noinfo(response).build());

	}
	
	@Operation(
			summary = "/template/findUsersByUsernameAndPassword",
			description = "Ritorna tutti gli utenti presenti nel DB corrispondenti all'username o alla password inseriti."
			)
	@ApiResponse(
			responseCode = "200",
			description = "Lista di Users presenti nel DB corrispondenti all'username o alla password inseriti."
			)
    @PostMapping(
		value = "/findUsersByUsernameAndPassword",
		headers = "Accept=application/json",
		consumes = MediaType.APPLICATION_JSON_VALUE,
		produces = MediaType.APPLICATION_JSON_VALUE
		)
    public ResponseEntity<ResponseDto<List<UsersDto>>> getAllUsersByUsernameAndPassword(
//			@Valid
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi username o password:", name = "findUsersByUsernameAndPasswordRequest")	
			@RequestBody FindUsersByUsernameAndPasswordRequest request) {

        log.info("INIZIO getAllUsersByUsernameAndPassword - findUsersByUsernameAndPasswordRequest: {}", request);
        
        List<UsersDto> response = templateFacade.getAllUsersByUsernameAndPassword( request );
        
        log.info("FINE getAllUsersByUsernameAndPassword - response: {}", response);

        return ResponseEntity.ok(ResponseDto.<List<UsersDto>>builder().noinfo(response).build());

    }
	
    @Operation(
    		summary = "/template/findUsersByFilter",
    		description = "Cerca gli utenti che corrispondono al criterio di ricerca impostato."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Lista di Users corrispondenti al criterio di ricerca impostato."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    )
            })
    @PostMapping(
    	value = "/findUsersByFilter",
		headers = "Accept=application/json",
		consumes = MediaType.APPLICATION_JSON_VALUE,
		produces = MediaType.APPLICATION_JSON_VALUE
		)
    public ResponseEntity<ResponseDto<List<UsersDto>>> getAllUsersByFilter(
			@Valid
			@Parameter(description = "Per questo endpoint va valorizzato il campo expression:", name = "findUsersByFilterRequest")
			@RequestBody FindUsersByFilterRequest findUsersByFilterRequest) {

        log.info("INIZIO getAllUsersByFilter - findUsersByFilterRequest: {}", findUsersByFilterRequest);
        
        List<UsersDto> response = templateFacade.getAllUsersByFilter( findUsersByFilterRequest );
        
        log.info("FINE getAllUsersByFilter - response: {}", response);

        return ResponseEntity.ok(ResponseDto.<List<UsersDto>>builder().noinfo(response).build());

    }
    
	// curl -v -X GET -H "Content-type:application/json" --data '{"userId":"1"}' http://localhost:8082/Template/template/findUserById
	// curl -v -X GET -H "Content-type:application/json" -H "Authorization: Bearer xxxx" --data '{"userId":"1"}' http://localhost:8080/Template/template/findUserById
	@Operation(
			summary = "/template/findUser",
			description = "Cerca l'utente corrispondente all'identificativo."
			)
	@ApiResponses(
			value = {
					@ApiResponse(
							responseCode = "200",
							description = "User corrispondente all'identificativo."
							),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di User non trovato relativo all'identificativo "
                            		+ "viene ritornata una risposta con il codice d'errore relativo."
                    )
			})
	@GetMapping(
		value="/findUser"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE
	    , consumes = MediaType.APPLICATION_JSON_VALUE  
		)
	public ResponseEntity<UsersDto> getUser(
			@Valid 
			@Parameter(description = "Per questo endpoint va valorizzato il campo user_id:", name = "userByIdRequest")
			@RequestBody UserByIdRequest userByIdRequest
			) {
		
		log.info("INIZIO getUserById - request: {}", userByIdRequest);
		
		UsersDto response = templateFacade.getUserById(userByIdRequest.getUserId());
		
		log.info("FINE getUserById - response: {}", response);
		
		if ( null != response )	return new ResponseEntity<>(response, HttpStatus.OK);
		else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		
	}
	
	@Operation(
			summary = "/template/findUserById",
			description = "Cerca l'utente corrispondente all'identificativo."
			)
	@ApiResponses(
			value = {
					@ApiResponse(
							responseCode = "200",
							description = "User corrispondente all'identificativo."
							),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di User non trovato relativo all'identificativo "
                            		+ "viene ritornata una risposta con il codice d'errore relativo."
                    )
			})
	@GetMapping(
		value="/findUserById"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE
		)
	public ResponseEntity<UsersDto> getUserByIdRequestParam(
			@Valid @NotNull(message = "error.msg.10")
			@Parameter(description = "Per questo endpoint va valorizzato il campo user_id:", name = "userId")
			@RequestParam("user_id") Long userId
			) {
		
		log.info("INIZIO getUserById - userId: {}", userId);
		
		UsersDto response = templateFacade.getUserById(userId);
		
		log.info("FINE getUserById - response: {}", response);
		
		if ( null != response )	return new ResponseEntity<>(response, HttpStatus.OK);
		else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		
	}
	
	@Operation(
			summary = "/template/findUserById/user_id/{user_id}",
			description = "Cerca l'utente corrispondente all'identificativo."
			)
	@ApiResponses(
			value = {
					@ApiResponse(
							responseCode = "200",
							description = "User corrispondente all'identificativo."
							),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di User non trovato relativo all'identificativo "
                            		+ "viene ritornata una risposta con il codice d'errore relativo."
                    )
			})
	@GetMapping(
		value="/findUserById/user_id/{user_id}"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE
		)
	public ResponseEntity<UsersDto> getUserByIdPathVariable(
			@Valid @NotNull(message = "error.msg.10")
			@Parameter(description = "Per questo endpoint va valorizzato il campo user_id:", name = "userId")
			@PathVariable("user_id") Long userId
			) {
		
		log.info("INIZIO getUserById - userId: {}", userId);
		
		UsersDto response = templateFacade.getUserById(userId);
		
		log.info("FINE getUserById - response: {}", response);
		
		if ( null != response )	return new ResponseEntity<>(response, HttpStatus.OK);
		else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		
	}
	
	// curl -v -X GET -H "Content-type:application/json" -H "Authorization: Bearer xxxx" --data '{"userId":"1"}' http://localhost:8080/Template/template/findUserByIdFallback
	@Operation(
			summary = "/template/findUserByIdFallback",
			description = "Cerca l'utente corrispondente all'identificativo. Viene generata volontariamente un'eccezione per simulare il fail da consuntivare sulla "
					+ "Dashboard di Hystrix."
			)
	@ApiResponses(
			value = {
					@ApiResponse(
							responseCode = "200",
							description = "User corrispondente all'identificativo."
							),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di User non trovato relativo all'identificativo "
                            		+ "viene ritornata una risposta con il codice d'errore relativo."
                    )
			})
	@PostMapping(
		value="/findUserByIdFallback"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE
	    , consumes = MediaType.APPLICATION_JSON_VALUE  )
	public ResponseEntity<UsersDto> getUserByIdFallback(
			@Valid 
			@Parameter(description = "Per questo endpoint va valorizzato il campo user_id:", name = "userByIdRequest")
			@RequestBody UserByIdRequest request) {
		
		log.info("INIZIO getUserByIdFallback - userByIdRequest: {}", request);
		
		UsersDto response = templateFacade.getUserByIdFallback(request);
		
		log.info("FINE getUserByIdFallback - response: {}", response);
		
		if ( null != response )	return new ResponseEntity<>(response, HttpStatus.OK);
		else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		
	}
	
	// curl -v -X POST -H "Content-type:application/json" -H "Authorization: Bearer xxxx" --data '{"username":"Pippo","password":"Pluto"}' http://localhost:8080/Template/template/createUser
    @Operation(
            summary ="/template/createUser",
            description = "Endpoint per la creazione di un utente."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A creazione avvenuta con successo ritorna l'utente appena creato."
                    ),
                    @ApiResponse(
                            responseCode = "208",
                            description = "In caso di utente gia' esistente con lo stesso nome viene ritornata una risposta con il codice "
                            		+ "d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    )
            })
	@PostMapping(
		value="/createUser"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE
	    , consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<UsersDto> createUser(
			@Valid 
			@RequestBody CreateUserRequest request) throws Exception {
		
		log.info("INIZIO createUser - request: {}", request);
				
		UsersDto response = templateFacade.createUser(request);
		
		log.info("FINE createUser - response: {}", response);
		
		return ResponseEntity.ok(response);
		
	}
    
	// curl -v -X POST -H "Content-type:application/json" -H "Authorization: Bearer xxxx" --data '{"username":"Pippo","password":"Pluto"}' http://localhost:8080/Template/template/createUserToApprovazioni
    @Operation(
            summary ="/template/createUserToApprovazioni",
            description = "Endpoint per la creazione di un utente."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A creazione avvenuta con successo ritorna l'utente appena creato."
                    ),
                    @ApiResponse(
                            responseCode = "208",
                            description = "In caso di utente gia' esistente con lo stesso nome viene ritornata una risposta con il codice "
                            		+ "d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    )
            })
	@PostMapping(
		value="/createUserToApprovazioni"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE
	    , consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Boolean> createUserToApprovazioni(
			@Valid 
			@RequestBody CreateUserRequest request) throws Exception {
		
		log.info("INIZIO createUser - request: {}", request);
				
		Boolean response = templateFacade.createUserToApprovazioni(request);
		
		log.info("FINE createUser - response: {}", response);
		
		return ResponseEntity.ok(response);
		
	}
    
    @Operation(
            summary ="/template/createUserReserved",
            description = "Endpoint per la creazione di un utente. E' utilizzato da Approvazioni in fase di "
            		+ "crea utente all'interno della stessa transazione dell'endpoint createUser essendo in sola lettura."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A creazione avvenuta con successo ritorna l'utente appena creata."
                    ),
                    @ApiResponse(
                            responseCode = "208",
                            description = "In caso di utente gia' esistente con lo stesso nome viene ritornata una risposta con il codice "
                            		+ "d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    )
            })
    @PostMapping(value = "/createUserReserved",
            headers = "Accept=application/json",
			consumes = MediaType.APPLICATION_JSON_VALUE,
			produces = MediaType.APPLICATION_JSON_VALUE
            )
    public ResponseEntity<ResponseDto<?>> createUserReserved(
    		@Valid 
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "createUserRequest")
			@RequestBody CreateUserRequest request
			) throws Exception {
		
		log.info("INIZIO createUser - request: {}", request);
		
		UsersDto response = templateFacade.createUserReserved(request);
		
		log.info("FINE createUser - response: {}", response);

        return ResponseEntity.ok(ResponseDto.builder().noinfo(null).build());

    }
    
    @Operation(
            summary = "/template/createUserPostApprovazione",
            description = "Endpoint per la creazione di un utente a seguito di un approvazione positiva. In questo processo viene verificata l'esitenza di altri utenti "
            		+ "con lo stesso nome; in fine e' aggiunta un occorrenza nel relativo Storico."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A creazione avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "208",
                            description = "In caso di utente gia' esistente con lo stesso nome viene ritornata una risposta con il codice "
                            		+ "d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore viene ritornata una risposta con un risultato negativo."
                    )
            })
    @PostMapping(value = "/createUserPostApprovazione"
            , headers = "Accept=application/json"
            , consumes = MediaType.APPLICATION_JSON_VALUE
            , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto<?>> createUserPostApprovazione(
    		@Valid 
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "userPostApprovazioneRequest")
    		@RequestBody UserPostApprovazioneRequest request) throws Exception {

        log.info("INIZIO createUserPostApprovazione - request: {}", request);
        
        templateFacade.createUserPostApprovazione(request);
            
        log.info("FINE createUserPostApprovazione");
            
        return ResponseEntity.ok(ResponseDto.builder().noinfo(null).build());

    }
    
    @Operation(
            summary = "/template/createUserPostApprovazioneReserved",
            description = "Endpoint precedente alla creazione di un utente a seguito di un approvazione positiva. E' utilizzato da Approvazioni " + 
            		"in fase di conferma approvazione per creazione utente all'interno della stessa transazione dell'endpoint createUserPostApprovazione."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A creazione avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "208",
                            description = "In caso di utente gia' esistente con lo stesso nome viene ritornata una risposta con il codice d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore viene ritornata una risposta con un risultato negativo."
                    )
            })
    @PostMapping(value = "/createUserPostApprovazioneReserved"
            , headers = "Accept=application/json"
            , consumes = MediaType.APPLICATION_JSON_VALUE
            , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto<?>> createUserPostApprovazioneReserved(
    		@Valid 
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "userPostApprovazioneRequest")
    		@RequestBody UserPostApprovazioneRequest request) throws Exception {

        log.info("INIZIO createUserPostApprovazioneReserved - request: {}", request);
            
        templateFacade.createUserPostApprovazioneReserved(request);
        
        log.info("FINE createUserPostApprovazioneReserved");
        
        return ResponseEntity.ok(ResponseDto.builder().noinfo(null).build());

    }
	
	// curl -v -X PUT -H "Content-type:application/json" -H "Authorization: Bearer xxxx" --data '{"userId":"1","username":"Pippo1","password":"Pluto1"}' http://localhost:8080/Template/template/updateUser
    @Operation(
    		summary ="/template/updateUser",
            description = "Endpoint per la modifica di un utente esistente. In questo processo viene controllato se l'utente esiste e " 
            		+ "alla fine e' aggiunta un occorrenza nel relativo Storico."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A modifica avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato relativo all'identificativo viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @PutMapping(
		value="/updateUser"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE
	    , consumes = MediaType.APPLICATION_JSON_VALUE )
	public ResponseEntity<UsersDto> updateUser(
			@Valid 
			@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "updateUserRequest")
			@RequestBody UpdateUserRequest request) throws Exception {
		
		log.info("INIZIO updateUser - request: {}", request);
		
		UsersDto response = templateFacade.updateUser(request);
		
		log.info("FINE updateUser - response: {}", response);
		
		return ResponseEntity.ok(response);
		
	}
    
    @Operation(
    		summary ="/template/updateUserReserved",
            description = "Endpoint per la modifica di un utente esistente. rientrando nella stessa transazione. E' utilizzato da Approvazioni " + 
            		"in fase di aggiornamento utente all'interno della stessa transazione dell'endpoint updateUser."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A modifica avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato relativo all'identificativo viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @PutMapping(
		value="/updateUserReserved"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE
	    , consumes = MediaType.APPLICATION_JSON_VALUE )
	public ResponseEntity<UsersDto> updateUserReserved(
			@Valid 
			@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "updateUserRequest")
			@RequestBody UpdateUserRequest request) throws Exception {
		
		log.info("INIZIO updateUserReserved - request: {}", request);
		
		UsersDto response = templateFacade.updateUserReserved(request);
		
		log.info("FINE updateUserReserved - response: {}", response);
		
		return ResponseEntity.ok(response);
		
	}
    
    @Operation(
            summary = "/template/updateUserPostApprovazione",
            description = "Endpoint per l'aggiornamento di un utente a seguito di un approvazione positiva. In fine e' aggiunta un occorrenza nel relativo Storico."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A modifica avvenuto con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore viene ritornata una risposta con un risultato negativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @PostMapping(value = "/updateUserPostApprovazione"
            , headers = "Accept=application/json"
            , consumes = MediaType.APPLICATION_JSON_VALUE
            , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto<?>> updateUserPostApprovazione(
    		@Valid 
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "userPostApprovazioneRequest")
    		@RequestBody UserPostApprovazioneRequest request) {

        log.info("INIZIO updateUserPostApprovazione - request: {}", request);
        
        templateFacade.updateUserPostApprovazione(request);
            
        log.info("FINE updateUserPostApprovazione");
            
        return ResponseEntity.ok(ResponseDto.builder().noinfo(null).build());

    }
    
    @Operation(
            summary = "/template/updateUserPostApprovazioneReserved",
            description = "Endpoint precedente all'aggiornamento di un utente a seguito di un approvazione positiva. E' utilizzato da Approvazioni " + 
            		"in fase di conferma approvazione per aggiornamento utente all'interno della stessa transazione dell'endpoint updateUserPostApprovazione."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A modifica avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore viene ritornata una risposta con un risultato negativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @PostMapping(value = "/updateUserPostApprovazioneReserved"
            , headers = "Accept=application/json"
            , consumes = MediaType.APPLICATION_JSON_VALUE
            , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto<?>> updateUserPostApprovazioneReserved(
    		@Valid 
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "userPostApprovazioneRequest")
    		@RequestBody UserPostApprovazioneRequest request) {

        log.info("INIZIO updateUserPostApprovazioneReserved - request: {}", request);
            
        templateFacade.updateUserPostApprovazioneReserved(request);
        
        log.info("FINE updateUserPostApprovazioneReserved");
        
        return ResponseEntity.ok(ResponseDto.builder().noinfo(null).build());

    }
	
	// curl -v -X DELETE -H "Content-type:application/json" -H "Authorization: Bearer xxxx" --data '{"userId":"1"}' http://localhost:8080/Template/template/deleteUser
    @Operation(
            summary = "/template/deleteUser",
            description = "Endpoint per l'eliminazione di un'utente. In questo processo e' aggiunta un occorrenza nel relativo Storico."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ad eliminazione avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore viene ritornata una risposta con un risultato negativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato relativo all'identificativo viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @DeleteMapping(
		value="/deleteUser"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE
	    , consumes = MediaType.APPLICATION_JSON_VALUE )
	public ResponseEntity<UsersDto> deleteUser(
			@Valid 
			@Parameter(description = "Per questo endpoint va valorizzato il campo user_id:", name = "userByIdRequest")
			@RequestBody UserByIdRequest request
			) throws Exception {
		
		log.info("INIZIO deleteUser - request: {}", request);
		
		templateFacade.deleteUserById( request.getUserId() );
		
		log.info("FINE deleteUser");
		
		return ResponseEntity.noContent().build();
		
	}
    
    @Operation(
            summary = "/template/deleteUserById",
            description = "Endpoint per l'eliminazione di un'utente. In questo processo e' aggiunta un occorrenza nel relativo Storico."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ad eliminazione avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore viene ritornata una risposta con un risultato negativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato relativo all'identificativo viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @DeleteMapping(
		value="/deleteUserById"
		, headers="Accept=application/json"
		, produces = MediaType.APPLICATION_JSON_VALUE )
	public ResponseEntity<UsersDto> deleteUserById(
			@Valid @NotNull(message = "error.msg.10")
			@Parameter(description = "Per questo endpoint va valorizzato il campo user_id:", name = "userId")
			@RequestParam("user_id") Long userId
			) throws Exception {
		
		log.info("INIZIO deleteUser - userId: {}", userId);
		
		templateFacade.deleteUserById( userId );
		
		log.info("FINE deleteUser");
		
		return ResponseEntity.noContent().build();
		
	}
    
    @Operation(
            summary = "/configurazioni/deleteUserReserved",
            description = "Endpoint per l'eliminazione di un utente rientrando nella stessa transazione. E' utilizzato da Approvazioni " + 
            		"in fase di eliminazione utente all'interno della stessa transazione dell'endpoint deleteUser."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ad eliminazione avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore viene ritornata una risposta con un risultato negativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato relativo all'identificativo viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @DeleteMapping(value = "/deleteUserReserved",
    		headers = "Accept=application/json",
			consumes = MediaType.APPLICATION_JSON_VALUE,
			produces = MediaType.APPLICATION_JSON_VALUE
			)
    public ResponseEntity<ResponseDto<?>> deleteUserReserved(
            @Valid
            @Parameter(description = "Per questo endpoint va valorizzato il campo user_id:", name = "userByIdRequest")
            @RequestBody UserByIdRequest request
            ) throws Exception {

        log.info("INIZIO deleteUserReserved - userByIdRequest: {}", request);

        templateFacade.deleteUserReserved( request );
        
        log.info("FINE deleteUserReserved");
        
        return ResponseEntity.ok(ResponseDto.builder().noinfo(null).build());
        
    }
	
    @Operation(
            summary = "/template/deleteUserPostApprovazione",
            description = "Endpoint per l'eliminazione di un utente a seguito di un approvazione positiva. In questo processo viene verificata l'esitenza di altri utenti. "
            		+ "In fine e' aggiunta un occorrenza nel relativo Storico."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ad eliminazione avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore viene ritornata una risposta con un risultato negativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @PostMapping(value = "/deleteUserPostApprovazione"
            , headers = "Accept=application/json"
            , consumes = MediaType.APPLICATION_JSON_VALUE
            , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto<?>> deleteUserPostApprovazione(
    		@Valid 
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "userPostApprovazioneRequest")
    		@RequestBody UserPostApprovazioneRequest request
    		) {

        log.info("INIZIO deleteUserPostApprovazione - request: {}", request);
        
        templateFacade.deleteUserPostApprovazione(request);
            
        log.info("FINE deleteUserPostApprovazione");
            
        return ResponseEntity.ok(ResponseDto.builder().noinfo(null).build());

    }
    
    @Operation(
            summary = "/template/deleteUserPostApprovazioneReserved",
            description = "Endpoint precedente all'eliminazione di un utente a seguito di un approvazione positiva. E' utilizzato da Approvazioni " + 
            		"in fase di conferma approvazione per eliminazione utente all'interno della stessa transazione dell'endpoint deleteUserPostApprovazione."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ad eliminazione avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore viene ritornata una risposta con un risultato negativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @PostMapping(value = "/deleteUserPostApprovazioneReserved"
            , headers = "Accept=application/json"
            , consumes = MediaType.APPLICATION_JSON_VALUE
            , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto<?>> deleteUserPostApprovazioneReserved(
    		@Valid 
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "userPostApprovazioneRequest")
    		@RequestBody UserPostApprovazioneRequest request) {

        log.info("INIZIO deleteUserPostApprovazioneReserved - request: {}", request);
            
        templateFacade.deleteUserPostApprovazioneReserved(request);
        
        log.info("FINE deleteUserPostApprovazioneReserved");
        
        return ResponseEntity.ok(ResponseDto.builder().noinfo(null).build());

    }
	
	@GetMapping(value="/callProcedure")
	public ResponseEntity<?> callProcedure() {
		
		log.info("INIZIO callProcedure");
		
		templateFacade.callProcedure();
		
		log.info("FINE callProcedure");
		
		return ResponseEntity.noContent().build();
		
	}
	
//	@ApiResponse(
//			code = 200,
//			message = "Lista di Users presenti nel db paginati.",
//			response = UploadMultiFileResponse.class
////		            examples = @Example(value = {
////                  @ExampleProperty(
////                          mediaType = "text/plain",
////                          value = "{\"wifi\":{\"wificonfig\":{\"pass\":\"1234567890abcd\",\"ssid\":\"abcd\"},\"status\":\"disabled\"},\"timezone\":{\"tzID\":\"Etc/GMT+1\"},\"extern_keyboard\":{\"home_key\":\"disabled\",\"esc_key\":\"enabled\",\"status\":\"enabled\"},\"nfc\":{\"status\":\"disabled\"},\"gps\":{\"status\":\"disabled\"},\"locale\":{\"country\":\"IT\",\"language\":\"it\"},\"notification_bar\":{\"time\":\"show\",\"battery\":\"show\",\"altro\":\"hide\"},\"idConfigurazione\":195,\"bluetooth\":{\"btconfig\":{\"device_name\":\"nome\",\"individuabile\":\"true\"},\"status\":\"enabled\"},\"cellular\":{\"configuration\":{},\"status\":\"disabled\"},\"audio\":{\"volume\":\"50%\",\"status\":\"enabled\"},\"time\":{\"timestamp\":\"2021-02-25 17:10:51.434\"},\"camera\":{\"status\":\"disabled\"},\"navigation_bar_elements\":{\"app_switcher\":\"hide\",\"back\":\"hide\",\"home\":\"hide\"},\"apps\":{\"on_boot\":[],\"disabled_apps\":[],\"updates\":{\"to_uninstall\":[],\"to_install\":[{\"filename\":\"FatturazioneElettronica.apk\",\"package\":\"it.lasersoft.mcumyfiscalcloud\",\"link\":\"https://35.196.247.133:8080/package-repository/FatturazioneElettronica/1/FatturazioneElettronica.apk\",\"id\":2},{\"filename\":\"LISguida.apk\",\"package\":\"guidalisa.lottomatica.com.guidalisa\",\"link\":\"https://35.196.247.133:8080/package-repository/LISguida/2/LISguida.apk\",\"id\":9}]},\"launcher\":{\"kioskModeAsService\":[\"it.linear.setupTerminale\"],\"kioskModeAsApp\":[\"it.lasersoft.mcumyfiscalcloud\"],\"hideInKioskUnlockedMode\":[]}}}"
////                  )
////          })
//	)
//	@ApiOperation(
//			value = "uploadFile", 
//		    notes = "Esegue l'upload multiplo di foto e video raggruppati per ogni ID", 
//		    response = UploadMultiFileResponse.class
//	)
	@PostMapping(
			value = "/uploadFile"
			, headers = {"Content-Type=multipart/form-data","Accept=application/json"}
			, consumes = {MediaType.MULTIPART_FORM_DATA_VALUE, MediaType.MULTIPART_MIXED_VALUE}
			, produces = MediaType.APPLICATION_JSON_VALUE
			)
	public ResponseEntity<ResponseDto<UploadMultiFileResponse>> uploadFile( 
			@Valid 
			UploadFileRequest uploadFileRequest ) {
	
		log.info("INIZIO uploadFile - uploadFileRequest: {}", uploadFileRequest);
		
		Integer resultCode = 1;
		String resultMessage = "Array Multipart is Empty!";
		
		List<String> urlMultimedias = new ArrayList<String>();
				
		log.info("INIZIO uploadFile - file.getOriginalFilename: {}", uploadFileRequest.getFile().getOriginalFilename());
		log.info("INIZIO uploadFile - file.getSize: {}", uploadFileRequest.getFile().getSize());
		
		try {
			String urlMultimedia = storageService.save("E", "1", uploadFileRequest.getFile());
			
			urlMultimedias.add( urlMultimedia );

		} catch ( IOException e ) {
			log.error("ERROR uploadMultiFile: {}", e.getMessage());
			urlMultimedias.add( "Errore uploadMultiFile: " + uploadFileRequest.getFile().getOriginalFilename());
		}
			
		resultCode = 0;
		resultMessage = "Operazione conclusa con successo!";
	
		UploadMultiFileResponse response = UploadMultiFileResponse.builder()
				.resultCode(resultCode)
				.resultMessage(resultMessage)
				.urlMultimedias(urlMultimedias)
				.build();
	
		log.info("FINE uploadMultiFile - UploadMultiFileResponse: {}", response);
	
		return ResponseEntity.ok(ResponseDto.<UploadMultiFileResponse>builder().noinfo(response).build());
	
	}
	
	@PostMapping(
			value = "/uploadMultiFile"
			, headers = {"Content-Type=multipart/form-data","Accept=application/json"}
			, consumes = {MediaType.MULTIPART_FORM_DATA_VALUE, MediaType.MULTIPART_MIXED_VALUE}
			, produces = MediaType.APPLICATION_JSON_VALUE
			)
	public ResponseEntity<ResponseDto<UploadMultiFileResponse>> uploadMultiFile( 
			@Valid 
			UploadMultiFileRequest uploadMultiFileRequest ) {
//	public ResponseEntity<ResponseDto<UploadMultiFileResponse>> uploadMultiFileById2( @Valid @RequestParam("files") @RequestPart("files") @NotNull MultipartFile[] files ) // NON VALIDA
	
		log.info("INIZIO uploadMultiFile - uploadMultiFileRequest: {}", uploadMultiFileRequest);
		
		Integer resultCode = 1;
		String resultMessage = "Array Multipart is Empty!";
		
		List<String> urlMultimedias = new ArrayList<String>();
	
		if ( null != uploadMultiFileRequest && null != uploadMultiFileRequest.getFiles() && uploadMultiFileRequest.getFiles().length > 0 ) {
			log.info("INIZIO uploadMultiFile - file.lenght: {}", uploadMultiFileRequest.getFiles().length);
			
			Arrays.asList( uploadMultiFileRequest.getFiles() ).stream().forEach(file -> {
				
				log.info("INIZIO uploadMultiFile - file.getOriginalFilename: {}", file.getOriginalFilename());
				log.info("INIZIO uploadMultiFile - file.getSize: {}", file.getSize());
				
				try {
					String urlMultimedia = storageService.save("E", "1", file);
					
					urlMultimedias.add( urlMultimedia );

				} catch ( IOException e ) {
					log.error("ERROR uploadMultiFile: {}", e.getMessage());
					urlMultimedias.add( "Errore uploadMultiFile: " + file.getOriginalFilename());
				}
				
			});
			
			resultCode = 0;
			resultMessage = "Operazione conclusa con successo!";
		} 
	
		UploadMultiFileResponse response = UploadMultiFileResponse.builder()
				.resultCode(resultCode)
				.resultMessage(resultMessage)
				.urlMultimedias(urlMultimedias)
				.build();
	
		log.info("FINE uploadMultiFile - UploadMultiFileResponse: {}", response);
	
		return ResponseEntity.ok(ResponseDto.<UploadMultiFileResponse>builder().noinfo(response).build());
	
	}
	
//	@ApiOperation(
//			  value = "downloadFileByFilename", 
//		      notes = "Esegue il download di foto e video dati il type, id e filename", 
//		      response = Resource.class
//	)
	@PostMapping(
			value = "/downloadFileByFilename"
			, headers="Accept=application/json"
			, produces = MediaType.APPLICATION_JSON_VALUE
		    , consumes = MediaType.APPLICATION_JSON_VALUE )
	public ResponseEntity<Resource> downloadFileByFilename( 
			@Valid 
			@RequestBody DownloadFileRequest downloadFileRequest, HttpServletRequest request ) {
	
		log.info("INIZIO downloadFileByFilename - filePath: {}", downloadFileRequest.getFilename());
		
		String filePath = downloadFileRequest.getFilename();
		
		Resource resource = storageService.load(filePath);
		
		// Try to determine file's content type
		String contentType = null;
		try {
			contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
		} catch (IOException ex) {
			log.info("Could not determine file type.");
		}

		// Fallback to the default content type if type could not be determined
		if (contentType == null)
			contentType = "application/octet-stream";
		
		log.info("FINE downloadFileByTypeAndIdAndFilename - resource: {}", resource);
		
		return ResponseEntity.ok()
		        			 .contentType(MediaType.parseMediaType(contentType))					
				             .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
				             .body(resource);
		
	}
	
	@GetMapping("/downloadData")
	public ResponseEntity<byte[]> downloadErrorData() throws Exception {
		Path path = Paths.get("/media/veracrypt1/workspaceJ2EE/Spring/SpringBootTemplate/file/firma.jpg");
		byte[] isr = Files.readAllBytes(path);
		String fileName = "firma.jpg";

		HttpHeaders respHeaders = new HttpHeaders();
		respHeaders.setContentLength(isr.length);
		respHeaders.setContentType(new MediaType("text", "json"));
		respHeaders.setCacheControl("must-revalidate, post-check=0, pre-check=0");
		respHeaders.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName);

		return new ResponseEntity<byte[]>(isr, respHeaders, HttpStatus.OK);
	}
	
//	@ApiOperation(
//			  value = "getFileFromTypeAndId", 
//		      notes = "Visualizza i nomi dei file multimediali relativi alle vetrine(type=V) con il relativo id", 
//		      response = List.class
//	)
	@PostMapping("/getFileFromTypeAndId/")
	public ResponseEntity<List<String>> getFileFromTypeAndId( @Valid DownloadGetFileRequestDto downloadGetFileRequestDto ) {
		
		log.info("INIZIO getFileFromTypeAndId - type: {}", downloadGetFileRequestDto.getType());
		log.info("INIZIO getFileFromTypeAndId - id: {}", downloadGetFileRequestDto.getId());
		
		String filePath = multimediaConfig.getPath() + downloadGetFileRequestDto.getType() + "/" + downloadGetFileRequestDto.getId();
		
		List<String> stream = storageService.listFromPath(filePath);
		
		log.info("FINE getFileFromTypeAndId - resource: {}", stream);
		
		return ResponseEntity.ok()
					         .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + stream.toString() + "\"")
					         .body(stream);
		
	}
	
    @Operation(
            summary = "/template/importUser",
            description = "Endpoint per l'import di un'utente da un file in formato Json. In questo processo viene decifrato il checksum e verificato. "
            		+ "Inoltre è aggiunta un occorrenza nel relativo Storico."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ad importazione avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato relativo all'identificativo o di risorsa "
                            		+ "non disponibile viene ritornata una risposta con il codice d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "406",
                            description = "In caso di checksum del file caricato non corrispondente viene ritornata una risposta con il codice "
                            		+ "d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "422",
                            description = "In caso di errori di cifratura dell'utente viene ritornata una risposta con il codice "
                            		+ "d'errore relativo."
                    )
            })
    @PostMapping(value = "/importUser",
    		headers = {"Content-Type=multipart/form-data","Accept=application/json"},
			consumes = {MediaType.MULTIPART_FORM_DATA_VALUE, MediaType.MULTIPART_MIXED_VALUE},
			produces = MediaType.APPLICATION_JSON_VALUE
			)
    public ResponseEntity<ResponseDto<?>> importUser( 
    		@Valid 
    		@Parameter(description = "Per questo endpoint va valorizzato il campo file:", name = "uploadFileRequest")
    		UploadFileRequest request
    		) throws JsonMappingException, JsonProcessingException, Exception {

    	log.info("INIZIO importUser - uploadFileRequest: {}", request);

    	templateFacade.importUser( request/*, auth*/ );

    	log.info("FINE importUser");

    	return ResponseEntity.ok(ResponseDto.builder().noinfo(null).build());

    }
    
    @Operation(
            summary = "/yemplate/exportUser",
            description = "Endpoint per l'export di un'utente esistente. In questo processo viene verificata l'esistenza dell'utente "
            		+ "da esportare ed in caso positivo viene convertita in formato testuale Json. A questa vengono aggiunte informazione relative al checksum "
            		+ "cifrato del file per permettere una successiva importazione sicura. In questo processo e' aggiunta un occorrenza nel relativo Storico."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "La chiamata ritorna l'utente richiesto in formato json se esistente."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di utente non trovato relativo all'identificativo o di risorsa non disponibile "
                            		+ "viene ritornata una risposta con il codice d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "422",
                            description = "In caso di errori di cifratura dell'utente viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @PostMapping(value = "/exportUser",
    		headers = "Accept=application/json",
			consumes = MediaType.APPLICATION_JSON_VALUE,
			produces = MediaType.APPLICATION_OCTET_STREAM_VALUE
			)
    public ResponseEntity<Resource> exportUser(
    		@Valid 
    		@Parameter(description = "Per questo endpoint va valorizzato il campo user_id:", name = "userByIdRequest")
    		@RequestBody UserByIdRequest request
    		) throws JsonProcessingException {

        log.info("INIZIO exportUser - request: {}", request);

        ExportUserDto exportConfigurazioneDto = templateFacade.exportUser(request/*, auth*/);
        
        String configurazioneJson = exportConfigurazioneDto.getConfigurazione();
        String detail = exportConfigurazioneDto.getDetail();
        
        Resource resource = new ByteArrayResource( configurazioneJson.getBytes( StandardCharsets.UTF_8 ) );            
//        InputStreamResource resource2 = new InputStreamResource( new ByteArrayInputStream( configurazioneJson.getBytes( StandardCharsets.UTF_8 ) ) ); 
            
        log.info("FINE exportUser - resource: {}", resource);
        
        MediaType mediaType = MediaTypeFactory
        		.getMediaType(resource)
        		.orElse(MediaType.APPLICATION_OCTET_STREAM);
        
        // NON ANCORA PIENAMENTE DISPONIBILE CON UNA VERSIONE DI SPRING BOOT 2.2.6, DA RIVEDERE CON VERSIONI SUCCESSIVE COME LA 2.7.0
//        ContentDisposition disposition = ContentDisposition
//	      .attachment() // OR .inline()
//	      .filename("Export_"+detail+".json")
//	      .build();
        
        HttpHeaders httpHeaders = new HttpHeaders();
//        httpHeaders.set(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE); 
//        httpHeaders.set(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment().filename("configurazione.json").build().toString());
        httpHeaders.set(HttpHeaders.CONTENT_DISPOSITION, detail);
        httpHeaders.setContentType(mediaType);
//        httpHeaders.setContentDisposition(disposition);
        httpHeaders.setContentLength( configurazioneJson.length() ); // DA VERIFICARE TRONCA IL JSON DELLA RISPOSTA ELIMINANDO LE GRAFFE ALLA FINE
      
    	return ResponseEntity.ok()
//    			.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"configurazione.json\"")
    			.headers( httpHeaders )
                .contentType( mediaType )
                .contentLength( configurazioneJson.length() ) // DA VERIFICARE TRONCA IL JSON DELLA RISPOSTA ELIMINANDO LE GRAFFE ALLA FINE
    			.body(resource);
        
    }
	

	
//	@GetMapping(value = "/download", produces = MediaType.IMAGE_JPEG_VALUE)
//	public FileSystemResource downloadImage(@Param(value = "url") String url,
//	                                        @Param(value = "id") Integer id,
//	                                        HttpServletResponse response) throws IOException {
//
//	    Media media = mediaService.findById(id);
//	    String fileName = media.getFileName();
//
//	    InputStream inputStream = new ClassPathResource(url).getInputStream();
//	    File file = File.createTempFile(fileName,"");
//	    FileUtils.copyToFile(inputStream, file);
//	    inputStream.close();
//	    file.deleteOnExit(); // delete temp file on exit
//	    response.addHeader("Content-Disposition", "attachment; filename=" + fileName + ".jpg");
//	    return new FileSystemResource(file);
//	}
	
//@GetMapping(value = "/download", produces = MediaType.IMAGE_JPEG_VALUE)
//public ResponseEntity<Resource> downloadImage(HttpServletResponse response) throws IOException {
//
//    String fileName = "test.jpg";
//    InputStream inputStream = new ClassPathResource("images/test.jpg").getInputStream();
//    InputStreamResource inputStreamResource = new InputStreamResource(inputStream);
//
//    response.addHeader("Content-Disposition", "attachment; filename=" + fileName + ".jpg");
//    return new ResponseEntity<>(inputStreamResource, HttpStatus.OK);
//
//}
//  @ResponseStatus(HttpStatus.OK)
//  @GetMapping(value = {"{appName}/{termType}/{version}/{fileName}", "{appName}/{termType}/{version}/{fileName}/"})
//  public FileSystemResource getPackageFile(HttpServletResponse httpResponse,
//                                           @PathVariable String appName, @PathVariable String termType, 
//                                           @PathVariable String version, @PathVariable String fileName)
//      throws PackageNotFoundException, IOFileException {
//	  
//	  log.info("INIZIO getPackageFile appName: {} - termType: {} - version: {} - filename: {}", appName, termType, version, fileName);
//    FileSystemResource packageFile = this.warehouseService.getPackageFile(appName, termType, version, fileName);
//
//    httpResponse.addHeader("Content-Disposition", "attachment; filename=" + fileName);
//
//    return packageFile;
//    
//  }
	
}
