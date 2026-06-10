package my.maven.project.approvazioni.config;

import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.PersistenceException;
import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;

import org.hibernate.exception.GenericJDBCException;
import org.hibernate.exception.SQLGrammarException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.jpa.JpaSystemException;
//import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import lombok.Data;
import lombok.NoArgsConstructor;
import my.maven.project.approvazioni.dto.ResponseDto;
import my.maven.project.approvazioni.dto.ResponseDto.ResponseInfo;
import my.maven.project.approvazioni.exception.ApprovazioneException;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 15 Aprile 2022
 * @Update 28 Agosto 2022 -> ResourceAccessException.class, ConnectException.class, HttpClientErrorException.class FOR CROSS REQUEST
 * @Update 23 Settembre -> ContattoAlreadyExistsException
 * @Update 12 Ottobre 2022 -> AccessDeniedException.class
 * @Update 10 Marzo 2023 -> ResourceAccessException.class, ConnectException.class, HttpClientErrorException.class FOR CROSS REQUEST WITH DETAILED MESSAGE
 * 
 */
@ControllerAdvice
public class ExceptionConfig extends ResponseEntityExceptionHandler {
	
    private final Logger log = LoggerFactory.getLogger(ExceptionConfig.class);
    
	@Autowired
	MessageSource messageSource;
	
    @ExceptionHandler(Exception.class)
	public final ResponseEntity<ResponseDto<?>> handleAllExceptions(Exception ex, WebRequest request) {
       
    	errorDump(ex);
    	
    	ResponseDto<?> error = ResponseDto.builder().error("GEN_ERR", "Errore non previsto catturato, controllare i log per ulteriori informazioni.", null).build();
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);

    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
        
    	errorDump(ex);
    	
    	List<ResponseDto.ResponseInfo> errorList = new ArrayList<>();
        int counter = 0;
        for (ObjectError error : ex.getBindingResult().getAllErrors()) {
            ResponseDto.ResponseInfo errorDesc = new ResponseDto.ResponseInfo();
            counter = counter + 1;

            errorDesc.setErrorCode("VAL".concat(String.valueOf(counter)));
            errorDesc.setType("ERROR");
            errorDesc.setErrorDesc(error.getDefaultMessage());

            errorList.add(errorDesc);
        }
        ResponseDto<Object> error = ResponseDto.builder().list(errorList, null).build();
        
        return new ResponseEntity<Object>(error, HttpStatus.BAD_REQUEST);
      
    }

    private void errorDump(Exception exception) {
        String callingMethod = exception.getStackTrace()[0].getMethodName();
        String prefix = "ERRORE ".concat(callingMethod);

        log.error(String.format("%s: %s", prefix, exception));
        log.error(String.format("%s Message: %s", prefix, exception.getMessage()));
        log.error(String.format("%s StackTrace: %s", prefix, Arrays.toString(exception.getStackTrace())));
        log.error(String.format("%s fillInStackTrace: %s", prefix, exception.fillInStackTrace()));
        log.error(String.format("%s Cause: %s", prefix, exception.getCause()));
    }

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<BaseResponse> handleConstraintViolationException(ConstraintViolationException ex, HttpServletRequest request) {

		log.error("ConstraintViolationException Message: {}", ex.getMessage());

		BaseResponse response = new BaseResponse();

		Set<ConstraintViolation<?>> violations = ex.getConstraintViolations();

		List<String> messages = violations.stream()
				.map(ConstraintViolation::getMessage)
				.collect(Collectors.toList());
		
		String message = messageSource.getMessage(messages.get(0), null, Locale.ITALIAN);
		
		log.error("ConstraintViolationException: {}", message);

		response.setReturnCode(HttpStatus.BAD_REQUEST.value());
		response.setReturnMessage(message);

		return new ResponseEntity<BaseResponse>(response, HttpStatus.BAD_REQUEST);

	}
	
	@ExceptionHandler({NoSuchElementException.class, EntityNotFoundException.class})
	public final ResponseEntity<ResponseDto<?>> handleDataNotFoundException(Exception ex, WebRequest request) {

		log.error("Exception: " + ex);

		ResponseDto<?> error = ResponseDto.builder().error("DATA_NOT_FOUND", ex.getLocalizedMessage(), null).build();

		return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.NOT_FOUND);

	}

    @ExceptionHandler({SQLException.class, SQLGrammarException.class, PersistenceException.class, InvalidDataAccessResourceUsageException.class, GenericJDBCException.class, JpaSystemException.class, NonUniqueResultException.class, IncorrectResultSizeDataAccessException.class})
	public final ResponseEntity<ResponseDto<?>> handleDataErrorException(Exception ex, WebRequest request) {

		log.error("Exception: " + ex);
		
        ResponseDto<?> error = ResponseDto.builder().error("DATA_ERR", ex.getLocalizedMessage(), null).build();

        return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.BAD_REQUEST);

	}
    
    @ExceptionHandler({DataIntegrityViolationException.class})
	public final ResponseEntity<ResponseDto<?>> handleDataIntegrityViolationException(Exception ex, WebRequest request) {

		log.error("Exception: " + ex);
		
        ResponseDto<?> error = ResponseDto.builder().error("DATA_INTEG_ERR", ex.getLocalizedMessage(), null).build();

        return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.CONFLICT);

	}
    
    @ExceptionHandler({IOException.class})
	public final ResponseEntity<ResponseDto<?>> handleIOException(Exception ex, WebRequest request) {

		log.error("Exception: " + ex);
		
        ResponseDto<?> error = ResponseDto.builder().error("IO_ERR", "Il file sembra non essere conforme o non è possibile scrivere sul path di destinazione.", null).build();

        return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.INSUFFICIENT_STORAGE);

	}  
    
    @ExceptionHandler({MalformedURLException.class})
	public final ResponseEntity<ResponseDto<?>> handleMalformedURLException(MalformedURLException ex, WebRequest request) {

		log.error("Exception: " + ex);
		
        ResponseDto<?> error = ResponseDto.builder().error("URL_ERR", "L'URL sembra non essere formattato correttamente.", null).build();

        return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.BAD_REQUEST);

	}  
    
    @ExceptionHandler({NumberFormatException.class})
	public final ResponseEntity<ResponseDto<?>> handleNumberFormatException(NumberFormatException ex, WebRequest request) {

		log.error("Exception: " + ex);
		
        ResponseDto<?> error = ResponseDto.builder().error("PARAMS_URL_ERR", "Parametri dell'URL non formattati correttamente: " + ex.getLocalizedMessage(), null).build();

        return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.BAD_REQUEST);

	}  
    
    @ExceptionHandler(ApprovazioneException.class)
	public final ResponseEntity<ResponseDto<?>> handleApprovazioneException(ApprovazioneException ex, WebRequest request) {

		log.error("Exception: " + ex);
		
        ResponseDto<?> error = ResponseDto.builder().error("APPROV_ERR", ex.getLocalizedMessage(), null).build();

        return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.FAILED_DEPENDENCY);

	} 
    
    @ExceptionHandler({ResourceAccessException.class, ConnectException.class, HttpClientErrorException.class})
    public final ResponseEntity<ResponseDto<?>> handleExternalResourceException(Exception ex, WebRequest request) {

    	log.error("Exception: " + ex);

    	String message = messageErrorHandler( ex );
    	
    	if ( ex.getLocalizedMessage().contains("/applicazioni/") ) message = "Connessione rifiutata dal servizio Applicazioni";
    	else if ( ex.getLocalizedMessage().contains("/approvazioni/") ) message = "Connessione rifiutata dal servizio Approvazioni";
    	else if ( ex.getLocalizedMessage().contains("/cluster/") ) message = "Connessione rifiutata dal servizio Cluster";
    	else if ( ex.getLocalizedMessage().contains("/configurazioni/") ) message = "Connessione rifiutata dal servizio Configurazioni";
    	else if ( ex.getLocalizedMessage().contains("/distribuzioni/") ) message = "Connessione rifiutata dal servizio Distribuzioni";
    	else if ( ex.getLocalizedMessage().contains("/terminali/") ) message = "Connessione rifiutata dal servizio Terminali";
    	
    	ResponseDto<?> error = ResponseDto.builder().error("RES_NOT_FOUND", message, null).build();

    	return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.NOT_FOUND);

    } 
    
//    @ExceptionHandler({AccessDeniedException.class})
//    public final ResponseEntity<ResponseDto<?>> handleAccessDeniedException(Exception ex, WebRequest request) {
//
//    	log.error("Exception: " + ex);
//
//    	ResponseDto<?> error = ResponseDto.builder().error("ACCESS_DENIED", ex.getLocalizedMessage(), null).build();
//
//    	return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.METHOD_NOT_ALLOWED);
//
//    }
    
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

@Data
@NoArgsConstructor
class BaseResponse {
	private int returnCode;
	private String returnMessage;
}
