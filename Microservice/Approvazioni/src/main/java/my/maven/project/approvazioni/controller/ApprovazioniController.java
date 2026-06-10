package my.maven.project.approvazioni.controller;

import java.security.Principal;
import java.util.List;

import javax.annotation.PostConstruct;
//import javax.annotation.security.RolesAllowed;
import javax.validation.Valid;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.Authentication;
//import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import my.maven.project.approvazioni.dto.ApprovazioneByIdRequest;
import my.maven.project.approvazioni.dto.ApprovazioneDto;
import my.maven.project.approvazioni.dto.CreateApprovazioneRequest;
import my.maven.project.approvazioni.dto.ResponseDto;
import my.maven.project.approvazioni.dto.UpdateApprovazioneRequest;
import my.maven.project.approvazioni.facade.ApprovazioniFacade;

import lombok.extern.slf4j.Slf4j;

/**
 * http://localhost:8193/approvazioni/
 * 
 * @author by Andrea Zaccanti
 * @Created 07 Ottobre 2022
 * 
 */
@RestController
@RequestMapping("/approvazioni")
//@CrossOrigin("*")
@Slf4j
public class ApprovazioniController {

    @Autowired
    ApprovazioniFacade approvazioniFacade;

    public ApprovazioniController() {
        log.debug("ApprovazioniController - Costruttore");
    }

    @PostConstruct
    public void init() {
        log.debug("ApprovazioniController - @PostConstruct - init");
    }

    @Operation(
            summary = "/approvazioni/findAllApprovazioni",
            description = "Ritorna tutte le approvazioni in stato PENDING presenti nel sistema MDM."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista di approvazioni in stato PENDING presenti nel sistema MDM."
    )
    @GetMapping(value = "/findAllApprovazioni",
			headers = "Accept=application/json",
			produces = MediaType.APPLICATION_JSON_VALUE
			)
//    @RolesAllowed({"advanced","admin"})
    public ResponseEntity<ResponseDto<List<ApprovazioneDto>>> getAllApprovazioni(/*Authentication*/ Principal auth) {

        log.info("INIZIO getAllApprovazioni");
        
        List<ApprovazioneDto> response = approvazioniFacade.getAllApprovazioniByRequestUser( auth );
        
        log.info("FINE getAllApprovazioni - response: {}", response);

        return ResponseEntity.ok(ResponseDto.<List<ApprovazioneDto>>builder().noinfo(response).build());

    }
    
    @Operation(
            summary = "/approvazioni/findAllStoricoApprovazioni",
            description = "Ritorna tutte le approvazioni lavorate presenti nel sistema MDM."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista di approvazioni lavorate presenti nel sistema MDM."
    )
    @GetMapping(value = "/findAllStoricoApprovazioni",
			headers = "Accept=application/json",
			produces = MediaType.APPLICATION_JSON_VALUE
			)
//    @RolesAllowed({"advanced","admin"})
    public ResponseEntity<ResponseDto<List<ApprovazioneDto>>> getAllStoricoApprovazioni(/*Authentication*/ Principal auth) {

        log.info("INIZIO getAllStoricoApprovazioniByRequestUser");
        
        List<ApprovazioneDto> response = approvazioniFacade.getAllStoricoApprovazioniByRequestUser( auth );
        
        log.info("FINE getAllStoricoApprovazioniByRequestUser - response: {}", response);

        return ResponseEntity.ok(ResponseDto.<List<ApprovazioneDto>>builder().noinfo(response).build());

    }
    
	@Operation(
			summary = "/approvazioni/findApprovazioneById",
			description = "Cerca l'approvazione corrispondente all'identificativo."
			)
	@ApiResponses(
			value = {
					@ApiResponse(
							responseCode = "200",
							description = "Approvazione corrispondente all'identificativo."
							),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di approvazione non trovata relativo all'identificativo "
                            		+ "viene ritornata una risposta con il codice d'errore relativo."
                    )
			})
	@PostMapping(value = "/findApprovazioneById",
			headers = "Accept=application/json",
			consumes = MediaType.APPLICATION_JSON_VALUE,
			produces = MediaType.APPLICATION_JSON_VALUE
			)
	public ResponseEntity<ResponseDto<ApprovazioneDto>> getApprovazioneById(
			@Valid
			@Parameter(description = "Per questo endpoint va valorizzato il campo approvazioneId:", name = "approvazioneByIdRequest")
			@RequestBody ApprovazioneByIdRequest approvazioneByIdRequest) {

		log.info("INIZIO getApprovazioneById - approvazioneByIdRequest: {}", approvazioneByIdRequest);

		ApprovazioneDto response = approvazioniFacade.getApprovazioneById( approvazioneByIdRequest );

		log.info("FINE getApprovazioneById - response: {}", response);

		return ResponseEntity.ok(ResponseDto.<ApprovazioneDto>builder().noinfo(response).build());

	}

    @Operation(
            summary ="/approvazioni/createApprovazione",
            description = "Endpoint per la creazione di un'approvazione."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A creazione avvenuta con successo ritorna l'approvazione appena creata."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    )
            })
    @PostMapping(value = "/createApprovazione",
            headers = "Accept=application/json",
			consumes = MediaType.APPLICATION_JSON_VALUE,
			produces = MediaType.APPLICATION_JSON_VALUE
            )
//    @RolesAllowed({"advanced"})
    public ResponseEntity<ResponseDto<ApprovazioneDto>> createApprovazione(
    		@Valid 
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "createApprovazioneRequest")
    		@RequestBody 
    		CreateApprovazioneRequest createApprovazioneRequest,
    		Principal auth) {

        log.info("INIZIO createApprovazione - createApprovazioneRequest: {}", createApprovazioneRequest);
        
        ApprovazioneDto response = approvazioniFacade.createApprovazione(createApprovazioneRequest);
        
        log.info("FINE createApprovazione - response: {}", response);

        return ResponseEntity.ok(ResponseDto.<ApprovazioneDto>builder().noinfo(response).build());

    }
    
    @Operation(
            summary ="/approvazioni/createApprovazioneReserved",
            description = "Endpoint per la creazione di un'approvazione. E' utilizzato da Template in fase di "
            		+ "crea approvazione all'interno della stessa transazione dell'endpoint createApprovazione essendo in sola lettura."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A creazione avvenuta con successo ritorna l'approvazione appena creata."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    )
            })
    @PostMapping(value = "/createApprovazioneReserved",
            headers = "Accept=application/json",
			consumes = MediaType.APPLICATION_JSON_VALUE,
			produces = MediaType.APPLICATION_JSON_VALUE
            )
//    @RolesAllowed({"advanced"})
    public ResponseEntity<ResponseDto<?>> createApprovazioneReserved(
    		@Valid 
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "createApprovazioneRequest")
    		@RequestBody 
    		CreateApprovazioneRequest createApprovazioneRequest,
    		Authentication auth) {

        log.info("INIZIO createApprovazioneReserved - createApprovazioneRequest: {}", createApprovazioneRequest);
        
        ApprovazioneDto response = approvazioniFacade.createApprovazioneReserved(createApprovazioneRequest);
        
        log.info("FINE createApprovazioneReserved - response: {}", response);

        return ResponseEntity.ok(ResponseDto.builder().noinfo(null).build());

    }
    
    @Operation(
            summary ="/approvazioni/confermaApprovazione",
            description = "Endpoint per la conferma di un'approvazione."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A conferma avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di approvazione non trovata relativo all'identificativo viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @PostMapping(value = "/confermaApprovazione",
            headers = "Accept=application/json",
			consumes = MediaType.APPLICATION_JSON_VALUE,
			produces = MediaType.APPLICATION_JSON_VALUE
            )
//    @RolesAllowed({"admin"})
    public ResponseEntity<ResponseDto<Boolean>> confermaApprovazione(
    		@Valid 
    		@Parameter(description = "Per questo endpoint va valorizzato il campo approvazioneId:", name = "approvazioneByIdRequest")
    		@RequestBody 
    		ApprovazioneByIdRequest approvazioneByIdRequest) throws Exception {

        log.info("INIZIO confermaApprovazione - approvazioneByIdRequest: {}", approvazioneByIdRequest);
        
        Boolean response = approvazioniFacade.confermaApprovazione(approvazioneByIdRequest);
        
        log.info("FINE confermaApprovazione");

        return ResponseEntity.ok(ResponseDto.<Boolean>builder().noinfo(response).build());

    }

    @Operation(
    		summary ="/approvazioni/updateApprovazione",
            description = "Endpoint per la modifica di un'approvazione esistente."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "A modifica avvenuta con successo ritorna l'approvazione modificata."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di approvazione non trovata relativo all'identificativo viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @PutMapping(value = "/updateApprovazione",
            headers = "Accept=application/json",
			consumes = MediaType.APPLICATION_JSON_VALUE,
			produces = MediaType.APPLICATION_JSON_VALUE
            )
    public ResponseEntity<ResponseDto<ApprovazioneDto>> updateApprovazione(
    		@Valid 
    		@Parameter(description = "Per questo endpoint vanno valorizzati i campi previsti:", name = "updateApprovazioneRequest")
    		@RequestBody 
    		UpdateApprovazioneRequest updateApprovazioneRequest) {

        log.info("INIZIO updateApprovazione - request: {}", updateApprovazioneRequest);
        
        ApprovazioneDto response = approvazioniFacade.updateApprovazione(updateApprovazioneRequest);
        
        log.info("FINE updateApprovazione - response: {}", response);

        return ResponseEntity.ok(ResponseDto.<ApprovazioneDto>builder().noinfo(response).build());

    }

    @Operation(
    		summary ="/approvazioni/deleteApprovazioneById",
            description = "Endpoint per l'eliminazione di un'approvazione."
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Ad eliminazione avvenuta con successo ritorna una risposta con un risultato positivo."
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "In caso di errore di validazione viene ritornata una risposta con il codice e la descrizione d'errore relativo."
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "In caso di approvazione non trovata relativo all'identificativo viene ritornata una risposta con il codice d'errore relativo."
                    )
            })
    @DeleteMapping(value = "/deleteApprovazioneById",
            headers = "Accept=application/json",
			consumes = MediaType.APPLICATION_JSON_VALUE,
			produces = MediaType.APPLICATION_JSON_VALUE
            )
//    @RolesAllowed({"admin"})
    public ResponseEntity<ResponseDto<ApprovazioneDto>> deleteApprovazioneById(
    		@Valid 
    		@Parameter(description = "Per questo endpoint va valorizzato il campo approvazioneId:", name = "approvazioneByIdRequest")
    		@RequestBody 
    		ApprovazioneByIdRequest approvazioneByIdRequest) {

        log.info("INIZIO deleteApprovazioneById - approvazioneByIdRequest: {}", approvazioneByIdRequest);
        
        approvazioniFacade.deleteApprovazioneById( approvazioneByIdRequest );
        
        log.info("FINE deleteApprovazioneById");

        return ResponseEntity.ok(ResponseDto.<ApprovazioneDto>builder().noinfo(null).build());

    }
    
}
