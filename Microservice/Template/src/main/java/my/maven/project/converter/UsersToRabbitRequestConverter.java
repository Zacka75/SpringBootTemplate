package my.maven.project.converter;

import java.time.LocalDateTime;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import my.maven.project.bean.dto.RabbitUserRequest;
import my.maven.project.bean.dto.UsersDto;
import my.maven.project.bean.enums.StoricoOperazioni;
import my.maven.project.entity.Users;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 25 Giugno 2024
 * 
 */
@Component
public class UsersToRabbitRequestConverter {
    
    @Autowired
    ModelMapper modelMapper;
    
    public RabbitUserRequest convertUsersToRabbitRequest( Users users, StoricoOperazioni storicoOperazioni ) {
    	
		RabbitUserRequest rabbitUserRequest = modelMapper.map(users, RabbitUserRequest.class);
		
		rabbitUserRequest.setStoricoOperazioni( storicoOperazioni );
		rabbitUserRequest.setDataCreazione( LocalDateTime.now() );
    	
    	return rabbitUserRequest;
    	
    }
    
    public RabbitUserRequest convertUsersToRabbitRequest( UsersDto users, StoricoOperazioni storicoOperazioni ) {
    	
		RabbitUserRequest rabbitUserRequest = modelMapper.map(users, RabbitUserRequest.class);
		
		rabbitUserRequest.setStoricoOperazioni( storicoOperazioni );
		rabbitUserRequest.setDataCreazione( LocalDateTime.now() );
    	
    	return rabbitUserRequest;
    	
    }
	
}
