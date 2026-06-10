package my.maven.project.facade;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;

import my.maven.project.bean.dto.UserParamsDto;
import my.maven.project.bean.dto.UsersDto;
import my.maven.project.model.Users;
import my.maven.project.service.KafkaProducerTemplateService;

@Component
public class TemplateFacade {
	
	private Logger log = LoggerFactory.getLogger(TemplateFacade.class);
	
	@Autowired
	KafkaProducerTemplateService kafkaProducerTemplateService;
	
//	@Autowired
//	RestTemplate restTemplate;
	
//    @Autowired
//    private ModelMapper modelMapper;
	
	private static final String TOPIC_NAME = "usersStream";
	 
	private static final String loremIpsum = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor " +
//	    "incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco " +
//	    "laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit " +
//	    "esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa " +
	    "qui officia deserunt mollit anim id est laborum.";
	 
	private static final String[] hashTags = {"latin", "italy", "roman", "caesar", "cicero"};
	 
	private Random randomNumber = new Random();
	 
	private String randomMessage;

	public List<UsersDto> getAllUsers() {
		
		log.debug("INIZIO getAllUsers");
		
		List<UsersDto> usersList = new ArrayList<UsersDto>();
				
//		Iterable<Users> users = kafkaProducerTemplateService.getAllUsers();
//		
//		users.forEach(elem -> {
//        	 Users usersDto = modelMapper.map(elem, Users.class);
//        	 log.debug("usersDto: {}", usersDto);
//        	 usersList.add(usersDto);
//         });
		
//		kafkaProducerTemplateService.sendMessage( "getAllUsers" );
		
		System.out.println( "SEND MESSAGE: getAllUsers" );
		
		log.debug("FINE getAllUsers - usersList: {}", usersList);
		
//		  while (true) {
//			    // Every second send a message
//			    try {
//			      Thread.sleep(1000);
//			    } catch (InterruptedException e) {}
//			 
			    randomMessage = loremIpsum + " #" + hashTags[randomNumber.nextInt(hashTags.length)];
////			    kafkaProducerTemplateService.send(new ProducerRecord<String, String>(TOPIC_NAME, "", randomMessage));
//			    try {
////			    kafkaProducerTemplateService.sendMessage(TOPIC_NAME+"-"+randomMessage);
//			    	kafkaProducerTemplateService.sendMessage(new ProducerRecord<String, String>(TOPIC_NAME, "1", randomMessage));
//			    } catch (Exception e) {
//			    	System.err.println( "ERROR SEND MESSAGE: " + e );
//			    }
//	    }
		
		kafkaProducerTemplateService.sendMessage( randomMessage );
		
//		kafkaProducerTemplateService.sendMessage(new ProducerRecord<String, String>(TOPIC_NAME, "1", randomMessage));
		
		kafkaProducerTemplateService.sendMessage();
		
		kafkaProducerTemplateService.sendMessageWithCallback(randomMessage);
		
		return usersList;
		
	}
	
	public UsersDto getUserById(UserParamsDto userParamsDto) {
		
		log.debug("INIZIO getUserById - userParamsDto: {}", userParamsDto);
		
//		Users users = kafkaProducerTemplateService.getUserById( userParamsDto.getUserId() )
////			.get() // java.util.NoSuchElementException: No value present
////			.map( user2 -> modelMapper.map(user2, UsersDto.class) )
////		    .orElseThrow( () -> new NoSuchElementException("Nessun elemento trovato!") ) // java.lang.IllegalArgumentException: at java.util.Optional.orElseThrow(Optional.java:290) ~[na:1.8.0_131]
//		;
//		
//		UsersDto usersDto = modelMapper.map(users, UsersDto.class);
		
		kafkaProducerTemplateService.sendMessage( "getUserById" );
		
		UsersDto usersDto = UsersDto.builder().build();
		
		log.debug("FINE getUserById - usersDto: {}", usersDto);
		
		return usersDto;
		
	}
    
	public UsersDto createUser(UsersDto usersDto) {
		
		log.debug("INIZIO createUser - usersDto: {}", usersDto);
		
//		Users user = modelMapper.map(usersDto, Users.class);
//		
//		Users userSaved = kafkaProducerTemplateService.createUser(user);
//		
//		UsersDto usersCreatedDto = modelMapper.map(userSaved, UsersDto.class);
		
		kafkaProducerTemplateService.sendMessage( "createUser" );
		
		UsersDto usersCreatedDto = UsersDto.builder().build();
		
		log.debug("FINE createUser - usersCreatedDto: {}", usersCreatedDto);
		
		return usersCreatedDto;
		
	}
    
	public UsersDto updateUser(UsersDto usersDto) {
		
		log.debug("INIZIO updateUser - usersDto: {}", usersDto);
		
//		Users user = kafkaProducerTemplateService.getUserById( usersDto.getUserId() );
//		
////		Users user = modelMapper.map(templateRequest.getUserDto(), Users.class);
//		user.setUsername(usersDto.getUsername());
//		user.setPassword(usersDto.getPassword());
//		
//		Users userSaved = kafkaProducerTemplateService.updateUser(user);
//		
//		UsersDto usersSavedDto = modelMapper.map(userSaved, UsersDto.class);
		
		kafkaProducerTemplateService.sendMessage( "updateUser" );
		
		UsersDto usersSavedDto = UsersDto.builder().build();
		
		log.debug("FINE updateUser - usersSavedDto: {}", usersSavedDto);
		
		return usersSavedDto;
		
	}
    
	public void deleteUser(UserParamsDto userParamsDto) {
		
		log.debug("INIZIO deleteUser - userParamsDto: {}", userParamsDto);
		
//    	kafkaProducerTemplateService.deleteUser( userParamsDto.getUserId() );
    	
    	kafkaProducerTemplateService.sendMessage( "deleteUser" );
    	
    	log.debug("FINE deleteUser");
		
	}
	
	@HystrixCommand( fallbackMethod = "getDefaultResponse" )
	public UsersDto getUserByIdFallback(UserParamsDto userParamsDto) {
		
		log.debug("INIZIO getUserById - userParamsDto: {}", userParamsDto);
		
//		Users users = kafkaProducerTemplateService.getUserById( userParamsDto.getUserId() );
//		
//		UsersDto usersDto = modelMapper.map(users, UsersDto.class);
//		
//		restTemplate.getForEntity("/", String.class);
		
		kafkaProducerTemplateService.sendMessage( "getUserByIdFallback" );
		
		UsersDto usersDto = UsersDto.builder().build();

		log.debug("FINE getUserById - usersDto: {}", usersDto);
		
		return usersDto;
		
	}	
	
	public UsersDto getDefaultResponse(UserParamsDto userParamsDto) {
		
		log.debug("DEFAULT RESPONSE - userParamsDto: {}", userParamsDto);
		
		kafkaProducerTemplateService.sendMessage( "getDefaultResponse" );
		
		return UsersDto.builder().build();
		
	}

}
