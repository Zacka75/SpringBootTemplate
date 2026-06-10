package my.maven.project.facade;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import my.maven.project.bean.dto.UsersDto;
import my.maven.project.controller.TemplateController;
import my.maven.project.entity.Users;
import my.maven.project.service.TemplateService;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2020
 * @Updated 15 Giugno 2023
 * 
 * DA VERIFICARE GLI ERRORI DI COMPILAZIONE IN CUI IN UN forEach DI UNO STREAM, DA Local variable xxx defined in an enclosing scope must be final or effectively final
 *
 */
@Component
public class TemplateFacade {
	
	private final static java.util.logging.Logger        julLogger       = java.util.logging.Logger.getLogger(TemplateController.class.getName());
//	private final static org.apache.log4j.Logger         log4jLogger     = org.apache.log4j.Logger.getLogger(UserControllerRest.class);
	private final static org.apache.logging.log4j.Logger log4j2Logger    = org.apache.logging.log4j.LogManager.getLogger(TemplateController.class);
	private final static org.slf4j.Logger                slf4jLogger     = org.slf4j.LoggerFactory.getLogger(TemplateController.class);
    private final static org.apache.commons.logging.Log  aclLogger = org.apache.commons.logging.LogFactory.getLog(TemplateController.class); 
	
	@Autowired
	TemplateService templateService;
	
	public List<UsersDto> getAllUsers() {
		
		slf4jLogger.debug("INIZIO getAllUsers");
		
		List<Users> users = templateService.getAllUsers();
		
		List<UsersDto> usersList = new ArrayList<UsersDto>();
		
		slf4jLogger.debug("FINE getAllUsers - usersList: {}", usersList);
		
		return usersList;
		
	}

}
