package my.maven.project.controller;

import java.util.List;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import my.maven.project.bean.dto.UsersDto;
import my.maven.project.facade.TemplateFacade;

@RestController
@RequestMapping("/template")
public class TemplateController {
	
	private final static java.util.logging.Logger        julLogger       = java.util.logging.Logger.getLogger(TemplateController.class.getName());
//	private final static org.apache.log4j.Logger         log4jLogger     = org.apache.log4j.Logger.getLogger(UserControllerRest.class);
	private final static org.apache.logging.log4j.Logger log4j2Logger    = org.apache.logging.log4j.LogManager.getLogger(TemplateController.class);
	private final static org.slf4j.Logger                slf4jLogger     = org.slf4j.LoggerFactory.getLogger(TemplateController.class);
    private final static org.apache.commons.logging.Log  aclLogger = org.apache.commons.logging.LogFactory.getLog(TemplateController.class);  
	
	@Autowired
	TemplateFacade templateFacade;
	
	@PostConstruct
	public void init() {
		slf4jLogger.debug("TemplateController - @PostConstruct - init");
	}
	
//	@Before(value = "")
    protected void setUp() {
		slf4jLogger.debug("TemplateController - @Before - init");
    }
	
	@GetMapping(
		value="/findAllUsers",
		headers="Accept=application/json",
		produces = MediaType.APPLICATION_JSON_VALUE
//	    consumes = MediaType.APPLICATION_JSON_VALUE 
	    )
	public ResponseEntity<List<UsersDto>> getAllUsers() {
		
		slf4jLogger.info("INIZIO getAllUsers");
		
		List<UsersDto> response = templateFacade.getAllUsers();
		
		slf4jLogger.info("FINE getAllUsers - response: {}", response);
		
		return ResponseEntity.ok(response);
		
	}
	
}
