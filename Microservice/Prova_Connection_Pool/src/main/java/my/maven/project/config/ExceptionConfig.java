package my.maven.project.config;

import java.util.ArrayList;
import java.util.List;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
//import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import my.maven.project.controller.TemplateController;

/**
 * If no custom rollback rules are configured in this annotation, the transaction will roll back on RuntimeException and Error but not on checked exceptions.
 *
 * IN CASO DI CHIAMATE CROSS CHE RITORNANO UN ECCEZIONE, IN BASE AL CODICE D'ERRORE DI RITORNO, LA REST_TEMPLATE SI COMPORTA IN MANIERA DIVERSA:
 *     return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.NOT_FOUND); // LA REST TEMPLATE CHIAMANTE VA IN ECCEZIONE
 *     return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.ALREADY_REPORTED); // LA REST TEMPLATE CHIAMANTE NON VA IN ECCEZIONE
 *     return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.NO_CONTENT); // LA REST TEMPLATE CHIAMANTE NON VA IN ECCEZIONE, MA LA ResponseDto E' NULL
 *     return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.PROCESSING); // LA REST TEMPLATE CHIAMANTE SI BLOCCA, NON RICEVE NULLA
 *     return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.NOT_MODIFIED); // LA REST TEMPLATE CHIAMANTE NON VA IN ECCEZIONE, MA LA ResponseDto E' NULL
 *     return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.FAILED_DEPENDENCY); // LA REST TEMPLATE CHIAMANTE VA IN ECCEZIONE
 *     return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.NOT_IMPLEMENTED); // LA REST TEMPLATE CHIAMANTE VA IN ECCEZIONE
 //        return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.ALREADY_REPORTED);
//      return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.ACCEPTED); // OK
//      return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.NOT_MODIFIED); // NO EXCEPTION, RESP NULL
//      return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.PRECONDITION_FAILED); // EXCEPTION
//      return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.NOT_FOUND); // EXCEPTION
//        return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.PRECONDITION_REQUIRED); // EXCEPTION
//        return new ResponseEntity<ResponseDto<?>>(error, HttpStatus.IM_USED); // OK
 *
 *
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2020
 * @Updated 31 Maggio 2022
 * @Update 28 Agosto 2022 -> ResourceAccessException.class, ConnectException.class, HttpClientErrorException.class FOR CROSS REQUEST
 * @Update 12 Ottobre 2022 -> AccessDeniedException.class
 * @Update 10 Marzo 2023 -> ResourceAccessException.class, ConnectException.class, HttpClientErrorException.class FOR CROSS REQUEST WITH DETAILED MESSAGE
 * @Update 04 Agosto 2023 -> CannotAcquireLockException.class, LockTimeoutException.class
 * @Update 22 Agosto 2023 -> ResourceAccessException.class, ConnectException.class, HttpClientErrorException.class + IllegalArgumentException.class TO OUTPUT WITH STATUS SERVICE_UNAVAILABLE
 * @Update 31 Agosto 2023 -> JsonParseException.class, JsonMappingException.class, JsonProcessingException.class FOR Jackson Json library
 * 
 */
//@ControllerAdvice
@RestControllerAdvice
public class ExceptionConfig extends ResponseEntityExceptionHandler {

	private final static java.util.logging.Logger        julLogger       = java.util.logging.Logger.getLogger(TemplateController.class.getName());
//	private final static org.apache.log4j.Logger         log4jLogger     = org.apache.log4j.Logger.getLogger(UserControllerRest.class);
	private final static org.apache.logging.log4j.Logger log4j2Logger    = org.apache.logging.log4j.LogManager.getLogger(TemplateController.class);
	private final static org.slf4j.Logger                slf4jLogger     = org.slf4j.LoggerFactory.getLogger(TemplateController.class);
    private final static org.apache.commons.logging.Log  aclLogger = org.apache.commons.logging.LogFactory.getLog(TemplateController.class); 
	
	@Autowired
	MessageSource messageSource;
	
	@ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR, reason="Internal Server Error")
	@ExceptionHandler(Exception.class)	
	public ResponseEntity<List<String>> handleGenericException(Exception ex, WebRequest request) throws Throwable {
//	public final ResponseEntity<ResponseDto<?>> handleAllExceptions(Exception ex, WebRequest request) /* throws Throwable */ {	
		
		slf4jLogger.error("Exception: {}", ex);
		slf4jLogger.error("Exception Message: {}", ex.getMessage());
//		log.error("Exception StackTrace: {}", ex.getStackTrace());
//		log.error("Exception StackTrace toString: {}", ex.getStackTrace().toString());
//		log.error("Exception fillInStackTrace: {}", ex.fillInStackTrace());
		slf4jLogger.error("Exception Cause: {}", ex.getCause());
		
		List<String> messages = new ArrayList<String>();
		
//		Throwable cause = ex.getCause();
//		if ( null != cause ) {
//			if (!(cause instanceof RollbackException) ) throw cause;
//			if (!(cause.getCause() instanceof ConstraintViolationException)) throw cause.getCause();
//			ConstraintViolationException validationException = (ConstraintViolationException) cause.getCause();
//			messages = validationException.getConstraintViolations().stream()
//					.map(ConstraintViolation::getMessage)
//					.collect(Collectors.toList());
//		}
		
//		return new ResponseEntity<>(messages, HttpStatus.BAD_REQUEST);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(messages);
		
//	    	errorDump(ex);
//	    	
//	    	ResponseDto<?> error = ResponseDto.builder().error("GEN_ERR", "Errore non previsto catturato, controllare i log per ulteriori informazioni.", null/*new ClusterDto()*/).build();
//	        
////	        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
//	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
//		
	}
	
}
