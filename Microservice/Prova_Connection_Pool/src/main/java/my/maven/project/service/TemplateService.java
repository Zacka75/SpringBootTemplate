package my.maven.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import my.maven.project.controller.TemplateController;
import my.maven.project.entity.Users;
import my.maven.project.repository.TemplateRepository;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2020
 * @Updated 15 Giugno 2023
 *
 */
@Service
public class TemplateService {
	
	private final static java.util.logging.Logger        julLogger       = java.util.logging.Logger.getLogger(TemplateController.class.getName());
//	private final static org.apache.log4j.Logger         log4jLogger     = org.apache.log4j.Logger.getLogger(UserControllerRest.class);
	private final static org.apache.logging.log4j.Logger log4j2Logger    = org.apache.logging.log4j.LogManager.getLogger(TemplateController.class);
	private final static org.slf4j.Logger                slf4jLogger     = org.slf4j.LoggerFactory.getLogger(TemplateController.class);
    private final static org.apache.commons.logging.Log  aclLogger = org.apache.commons.logging.LogFactory.getLog(TemplateController.class); 
	
	@Autowired
	TemplateRepository templateRepository;
	
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class }, readOnly = true )
	public List<Users> getAllUsers() {
    	
    	slf4jLogger.debug("INIZIO getAllUsers");
		
//		List<Users> users = templateRepository.findAll();
		List<Users> users = templateRepository.findAll(Sort.by(Direction.ASC, "id")); // O IN CASO DI CHIAVE COMPOSTA: (Sort.by(Direction.ASC, "pk.userId", "pk.memberLevel");
				
		slf4jLogger.debug("FINE getAllUsers - usersList: {}", users);
		
		return users;
		
	}

}
