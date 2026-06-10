package my.maven.project.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolationException;

import org.springframework.boot.autoconfigure.web.servlet.error.AbstractErrorController;
import org.springframework.boot.web.servlet.error.ErrorAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import it.linearsystem.dme.multimedia.bean.dto.ResponseError;

@RestController
@RequestMapping({CustomErrorController.ERROR_PATH})
public class CustomErrorController extends AbstractErrorController {

    static final String ERROR_PATH = "/error";

    public CustomErrorController(final ErrorAttributes errorAttributes) {
        super(errorAttributes, Collections.emptyList());
    }

    @RequestMapping
    public ResponseEntity<Map<String, Object>> error(HttpServletRequest request) {
//    public ResponseEntity<Object> error(HttpServletRequest request) {
    
    	// incompatible types: boolean cannot be converted to org.springframework.boot.web.error.ErrorAttributeOptions
//        Map<String, Object> body = this.getErrorAttributes(request, false);
        
        Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
        Exception exception = (Exception) request.getAttribute("javax.servlet.error.exception");
        
        HttpStatus status = this.getStatus(request);
//        return new ResponseEntity<>(body, status);
        return new ResponseEntity<>(null, status);
        
//        List<String> details = new ArrayList<String>();
//        details.add(exception.getMessage());//(exc.getMessage());
//        
//        ResponseError err = new ResponseError(LocalDateTime.now(), "Error Message", details);
//        
//        return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(err);
    }

    // method does not override or implement a method from a supertype
//    @Override
//    public String getErrorPath() {
//        return ERROR_PATH;
//    }
    
}
