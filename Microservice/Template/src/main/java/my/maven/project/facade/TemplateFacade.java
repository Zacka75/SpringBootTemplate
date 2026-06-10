package my.maven.project.facade;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.modelmapper.ModelMapper;
//import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;

import lombok.extern.slf4j.Slf4j;
import my.maven.project.bean.dto.CreateUserRequest;
import my.maven.project.bean.dto.ExportUserDto;
import my.maven.project.bean.dto.FindAllUsersPaginatedRequest;
import my.maven.project.bean.dto.FindUsersByFilterRequest;
import my.maven.project.bean.dto.FindUsersByUsernameAndPasswordRequest;
import my.maven.project.bean.dto.RabbitUserRequest;
import my.maven.project.bean.dto.UpdateUserRequest;
import my.maven.project.bean.dto.UploadFileRequest;
import my.maven.project.bean.dto.UserByIdRequest;
import my.maven.project.bean.dto.UsersDto;
import my.maven.project.bean.dto.UsersDtoChecksum;
import my.maven.project.bean.dto.UsersImportDto;
import my.maven.project.bean.dto.approvazioni.UserPostApprovazioneRequest;
import my.maven.project.bean.enums.Operation;
import my.maven.project.bean.enums.StoricoOperazioni;
import my.maven.project.converter.DateConverter;
import my.maven.project.converter.UsersConverter;
import my.maven.project.converter.UsersToRabbitRequestConverter;
import my.maven.project.entity.Groups;
import my.maven.project.entity.Users;
import my.maven.project.exception.CypherException;
import my.maven.project.exception.Md5ChecksumException;
import my.maven.project.repository.GroupsRepository;
import my.maven.project.service.TemplateService;
import my.maven.project.utils.ListUtils;
import my.maven.project.utils.SecurityUtils;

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
@Slf4j
public class TemplateFacade {
	
	@Autowired
	TemplateService templateService;
	
	@Autowired
	GroupsRepository groupsRepository;
	
	@Autowired
	RestTemplate restTemplate;	
	
	@Autowired
	SecurityUtils securityUtils;
	
    @Value("${secret.key}")
    private String secretKey;
    
    @Value("${secret.init.vector}")
    private String secretIv;
    
    @Autowired
    DateConverter dateConverter;
    
	@Autowired
	ListUtils<String, List<String>, List<String>> listUtils;
    
//    @Autowired
//    PasswordService passwordService;
	
    @Autowired
    ModelMapper modelMapper;
    
    @Autowired
    Gson gson;
    
    @Autowired
    ObjectMapper objectMapper;
    
    @Autowired
    UsersConverter usersConverter;
    
    @Autowired 
    Queue queue; 
    
//	@Autowired
//    AmqpAdmin amqpAdmin;
    
    @Autowired
    AmqpTemplate amqpTemplate;
    
    @Autowired
    RabbitTemplate rabbitTemplate;
    
    @Autowired
    UsersToRabbitRequestConverter usersToRabbitRequestConverter;
    
	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;
	
	@Value(value = "${kafka.topic.name}")
    private String topicName;
    
	public List<UsersDto> getAllUsers() {
		
		log.debug("INIZIO getAllUsers");
		
		List<Users> users = templateService.getAllUsers();
		
		List<UsersDto> usersList = users.stream()
			.filter( user -> null != user.getId() && null != user.getUsername() && null != user.getPassword() )
			.sorted( Comparator.comparingLong(Users::getId).reversed() ) // IN ORDINE DESCRESCENTE	
			.peek( user -> log.info("User " + user.getId()) )
//			.map( user -> usersConverter.convertUsersToUsersDto( user ) )
			.map( usersConverter::convertUsersToUsersDto )
			.collect(Collectors.toList());
            
		log.debug("FINE getAllUsers - usersList: {}", usersList);
		
		return usersList;
		
	}
	
    public List<UsersDto> getAllUsersPaginated(FindAllUsersPaginatedRequest findAllUsersPaginatedRequest) {

        log.debug("INIZIO FindAllUsersPaginatedRequest");

        Iterable<Users> users = templateService.getAllUsersPaginated(findAllUsersPaginatedRequest.getFromValue(), findAllUsersPaginatedRequest.getPageSize() );

        UsersDto usersDtoTmp = UsersDto.builder().build();
        
        List<UsersDto> usersList = new ArrayList<>();
        users.forEach(elem -> {
        	UsersDto usersDto = usersConverter.convertUsersToUsersDto( elem );
            log.debug("usersDto: {}", usersDto, usersDtoTmp);
            usersList.add(usersDto);
        });

        log.debug("FINE FindAllUsersPaginatedRequest - usersList: {}", usersList);

        return usersList;

    }
    
    public List<UsersDto> getAllUsersByUsernameAndPassword(FindUsersByUsernameAndPasswordRequest findUsersByUsernameAndPasswordRequest) {

        log.debug("INIZIO getAllUsersByUsernameAndPassword - findUsersByUsernameAndPasswordRequest: {}", findUsersByUsernameAndPasswordRequest);
        
        if ( null == findUsersByUsernameAndPasswordRequest.getUsername() && null == findUsersByUsernameAndPasswordRequest.getPassword() ) 
    	    throw new NumberFormatException( "Nessun criterio di ricerca impostato." ) ;

        List<Users> users = templateService.getUsersByUsernameAndPassword(findUsersByUsernameAndPasswordRequest.getUsername(), findUsersByUsernameAndPasswordRequest.getPassword() );
    
		List<UsersDto> usersList = usersConverter.convertUsersToUsersDtoMap(users);

        log.debug("FINE getAllUsersByUsernameAndPassword - usersList: {}", usersList);

        return usersList;

    }
    
    public List<UsersDto> getAllUsersByFilter(FindUsersByFilterRequest findUsersByFilterRequest) {

        log.debug("INIZIO getAllUsersByFilter - findUsersByFilterRequest: {}", findUsersByFilterRequest);
        
        List<Users> users = templateService.getUsersByFilter(findUsersByFilterRequest.getExpression() );
        
		List<UsersDto> usersList = usersConverter.convertUsersToUsersDtoMap(users);

        log.debug("FINE getAllUsersByFilter - usersList: {}", usersList);

        return usersList;
    }
	
	public UsersDto getUserById(Long userId) {
		
		log.debug("INIZIO getUserById - userId: {}", userId);
		
		Users users = templateService.getUserById( userId );
		
		UsersDto usersDto = usersConverter.convertUsersToUsersDto(users);
		
		kafkaTemplate.send(topicName, "ciao ciao");
		
		log.debug("FINE getUserById - usersDto: {}", usersDto);
		
		return usersDto;
		
	}
	
	@HystrixCommand( fallbackMethod = "getDefaultResponse" )
	public UsersDto getUserByIdFallback(UserByIdRequest userByIdRequest) {
		
		log.debug("INIZIO getUserById - userByIdRequest: {}", userByIdRequest);
		
		Users users = templateService.getUserById( userByIdRequest.getUserId() );
		
		UsersDto usersDto = usersConverter.convertUsersToUsersDto(users);
		
		restTemplate.getForEntity("/", String.class);

		log.debug("FINE getUserById - usersDto: {}", usersDto);
		
		return usersDto;
		
	}	
	
	public UsersDto getDefaultResponse(UserByIdRequest userByIdRequest) {
		
		log.debug("DEFAULT RESPONSE - userByIdRequest: {}", userByIdRequest);
		
		return UsersDto.builder().build();
		
	}
    
	public UsersDto createUser(CreateUserRequest request) throws Exception {
		
		log.debug("INIZIO createUser - request: {}", request);
		            
		Users user = modelMapper.map(request, Users.class);
		
		user.setId(null);
		user.getDetails().setUser(user);
		
		Optional<Groups> group = groupsRepository.findById( request.getGroupId() );
		
		user.setDataCreazione(LocalDate.now());
		user.setGroups(group.get());
		
		Users userSaved = templateService.createUser(user);
		
		UsersDto usersCreatedDto = usersConverter.convertUsersToUsersDto(userSaved);
		
        log.debug("createUser - usersCreatedDto: {}", usersCreatedDto);
        
		RabbitUserRequest rabbitUserRequest = usersToRabbitRequestConverter.convertUsersToRabbitRequest(userSaved, StoricoOperazioni.CREATE_USER);
		
		rabbitTemplate.convertAndSend(queue.getName(), rabbitUserRequest);
        
        log.debug("FINE createUser");
        
        return usersCreatedDto;
		
	}
	
	public Boolean createUserToApprovazioni(CreateUserRequest request) throws Exception {
		
		log.debug("INIZIO createUserToApprovazioni - request: {}", request);
		
		String userJson = gson.toJson( request );
//		String userJson1 = objectMapper.writeValueAsString( request );
		
   		Boolean result = templateService.modifyUserToApprovazioni(userJson, "CREAZIONE UTENTE DA APPROVARE", StoricoOperazioni.TOAPPROVE_CREATE_USER.getOperation(), "user", Operation.CREATE_USER);
            
    	log.debug("FINE createUserToApprovazioni - result: {}", result);
		
		return result;
		
	}
	
	public UsersDto createUserReserved(CreateUserRequest request) throws Exception {
		
		log.debug("INIZIO createUserReserved - request: {}", request);
		            
		Users user = modelMapper.map(request, Users.class);
		
		user.setId(null);
		user.getDetails().setUser(user);
		
		Optional<Groups> group = groupsRepository.findById( request.getGroupId() );
		
		user.setDataCreazione(LocalDate.now());
		user.setGroups(group.get());
		
		Users userSaved = templateService.createUserReserved(user);
		
		UsersDto usersCreatedDto = usersConverter.convertUsersToUsersDto(userSaved);
		
        log.debug("FINE createUserReserved - usersCreatedDto: {}", usersCreatedDto);
        
        return usersCreatedDto;
		
	}
	
    public void createUserPostApprovazione(UserPostApprovazioneRequest request) throws Exception {

        log.debug("INIZIO createUserPostApprovazione - userPostApprovazioneRequest: {}", request);
                
		Users user = modelMapper.map(request, Users.class);
		
		user.setId(null);
		user.getDetails().setUser(user);
		
		Optional<Groups> group = groupsRepository.findById( request.getGroupId() );
		
		user.setDataCreazione(LocalDate.now());
		user.setGroups(group.get());
		
		Users userSaved = templateService.createUser(user);
		
		UsersDto usersCreatedDto = usersConverter.convertUsersToUsersDto(userSaved);
		
		RabbitUserRequest rabbitUserRequest = usersToRabbitRequestConverter.convertUsersToRabbitRequest(userSaved, StoricoOperazioni.APPROVED_CREATE_USER);
		
		rabbitTemplate.convertAndSend(queue.getName(), rabbitUserRequest);
        
        log.debug("FINE createUserPostApprovazione - usersCreatedDto: {}", usersCreatedDto);
        
    }
    
    public void createUserPostApprovazioneReserved(UserPostApprovazioneRequest request) throws Exception {

        log.debug("INIZIO createUserPostApprovazioneReserved - userPostApprovazioneRequest: {}", request);
                
		Users user = modelMapper.map(request, Users.class);
		
		user.setId(null);
		user.getDetails().setUser(user);
		
		Optional<Groups> group = groupsRepository.findById( request.getGroupId() );
		
		user.setDataCreazione(LocalDate.now());
		user.setGroups(group.get());
		
		Users userSaved = templateService.createUserReserved(user);
		
		UsersDto usersCreatedDto = usersConverter.convertUsersToUsersDto(userSaved);
        
        log.debug("FINE createUserPostApprovazioneReserved - usersCreatedDto: {}", usersCreatedDto);
        
    }
    
	public UsersDto updateUser(UpdateUserRequest request) throws Exception {
		
		log.debug("INIZIO updateUser - request: {}", request);
				
		Users user = templateService.getUserById( request.getId() );
		
		modelMapper.map(request, user);
		
		Users userSaved = templateService.updateUser(user);
		
		UsersDto usersSavedDto = usersConverter.convertUsersToUsersDto(userSaved);
		
		RabbitUserRequest rabbitUserRequest = usersToRabbitRequestConverter.convertUsersToRabbitRequest(userSaved, StoricoOperazioni.UPDATE_USER);
		
		rabbitTemplate.convertAndSend(queue.getName(), rabbitUserRequest);
		
		log.debug("FINE updateUser - usersSavedDto: {}", usersSavedDto);
		
		return usersSavedDto;
		
	}
	
	public UsersDto updateUserReserved(UpdateUserRequest request) throws Exception {
		
		log.debug("INIZIO updateUserReserved - request: {}", request);
				
		Users user = templateService.getUserById( request.getId() );
		
		modelMapper.map(request, user);
		
		Users userSaved = templateService.updateUserReserved(user);
		
		UsersDto usersSavedDto = usersConverter.convertUsersToUsersDto(userSaved);
		
		RabbitUserRequest rabbitUserRequest = usersToRabbitRequestConverter.convertUsersToRabbitRequest(userSaved, StoricoOperazioni.TOAPPROVE_UPDATE_USER);
		
		rabbitTemplate.convertAndSend(queue.getName(), rabbitUserRequest);
		
		log.debug("FINE updateUserReserved - usersSavedDto: {}", usersSavedDto);
		
		return usersSavedDto;
		
	}
	
    public void updateUserPostApprovazione(UserPostApprovazioneRequest request) {

        log.debug("INIZIO updateUserPostApprovazione - request: {}", request);
               
		Users user = templateService.getUserById( request.getId() );
		
		modelMapper.map(request, user);
		
		Users userSaved = templateService.updateUser(user);
		
		UsersDto usersSavedDto = usersConverter.convertUsersToUsersDto(userSaved);
		
		RabbitUserRequest rabbitUserRequest = usersToRabbitRequestConverter.convertUsersToRabbitRequest(userSaved, StoricoOperazioni.APPROVED_UPDATE_USER);
		
		rabbitTemplate.convertAndSend(queue.getName(), rabbitUserRequest);
		
		log.debug("FINE updateUserPostApprovazione - usersSavedDto: {}", usersSavedDto);
		
    }

    public void updateUserPostApprovazioneReserved(UserPostApprovazioneRequest request) {

        log.debug("INIZIO updateUserPostApprovazioneReserved - request: {}", request);
               
		Users user = templateService.getUserById( request.getId() );
		
		modelMapper.map(request, user);
		
		Users userSaved = templateService.updateUserReserved(user);
		
		UsersDto usersSavedDto = usersConverter.convertUsersToUsersDto(userSaved);
		
		log.debug("FINE updateUserPostApprovazioneReserved - usersSavedDto: {}", usersSavedDto);
		
    }
	
//	public void deleteUser(UserByIdRequest request) throws Exception {
//
//        log.debug("INIZIO deleteUser - userByIdRequest: {}", request);
//        	        
//        templateService.deleteUser( request.getUserId() );
//
//        log.debug("FINE deleteUser");
//
//    }
	
	public void deleteUserById(Long userId) throws Exception {

        log.debug("INIZIO deleteUser - userId: {}", userId);
        	        
        templateService.deleteUser( userId );
        
		rabbitTemplate.convertAndSend(queue.getName(), "Deleted Users with ID: ".concat( userId.toString() ));

        log.debug("FINE deleteUser");

    }
	
	public void deleteUserReserved(UserByIdRequest request) throws Exception {

        log.debug("INIZIO deleteUserReserved - userByIdRequest: {}", request);
        	        
        templateService.deleteUserReserved( request.getUserId() );

        log.debug("FINE deleteUserReserved");

    }
	
    public void deleteUserPostApprovazione(UserPostApprovazioneRequest request) {

        log.debug("INIZIO deleteUserPostApprovazione - userPostApprovazioneRequest: {}", request);
        
        templateService.deleteUser( request.getId() );
        
        rabbitTemplate.convertAndSend(queue.getName(), "Deleted Users Post Approvazione with ID: ".concat( request.getId().toString() ));
        
        log.debug("FINE deleteUserPostApprovazione");

    }
    
    public void deleteUserPostApprovazioneReserved(UserPostApprovazioneRequest request) {

        log.debug("INIZIO deleteUserPostApprovazioneReserved - userPostApprovazioneRequest: {}", request);
               
        templateService.deleteUser( request.getId() );
        
        log.debug("FINE deleteUserPostApprovazioneReserved");

    }
	
	public void callProcedure() {
		
		log.debug("INIZIO callProcedure");
		
		templateService.callProcedure();
		
	}
	
	public void importUser( UploadFileRequest uploadFileRequest ) throws JsonMappingException, JsonProcessingException, Exception  {

		log.debug("INIZIO importUser - uploadFileRequest: {}", uploadFileRequest);

		MultipartFile multipartFile = uploadFileRequest.getFile();

		String userJson = null;
		try {
			userJson = new String( multipartFile.getBytes() );
		} catch (IOException e) {
			log.error("ERRORE: {}", e.getMessage());
		}
		log.info("USER IMPORTATO: {}", userJson);

		UsersImportDto userFromJson = gson.fromJson( userJson, UsersImportDto.class );
		UsersImportDto userFromJson1 = objectMapper.readValue(userJson, UsersImportDto.class);

		String userFromJsonToJson = gson.toJson( userFromJson );
		String userFromJsonToJson1 = objectMapper.writeValueAsString(userFromJson);

		String userFromJsonToJsonMd5 = securityUtils.md5( userFromJsonToJson.getBytes( StandardCharsets.UTF_8 ));

		UsersDtoChecksum userChecksumFromJson = gson.fromJson( userJson, UsersDtoChecksum.class );
		UsersDtoChecksum userChecksumFromJson1 = objectMapper.readValue(userJson, UsersDtoChecksum.class);

		String originalMd5Encrypted = userChecksumFromJson.getChecksum();

		String originalMd5 = null;
		try {

			originalMd5 = securityUtils.decrypt(originalMd5Encrypted, SecurityUtils.ALGORITHM_AES_CBC_PKCS5PADDING, secretKey, secretIv);

		} catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException | UnsupportedEncodingException
				| IllegalBlockSizeException | BadPaddingException | InvalidAlgorithmParameterException | IllegalArgumentException e) {
			throw new CypherException("ERRORE IN DECRYPT DEL MD5: " + e.getMessage());
		}

		if ( !originalMd5.equals( userFromJsonToJsonMd5 )) {
			throw new Md5ChecksumException("Il checksum del file caricato non corrisponde");
		}

		CreateUserRequest request = modelMapper.map(userFromJson, CreateUserRequest.class);
		
		UsersDto usersDto = createUser( request );
		
		RabbitUserRequest rabbitUserRequest = usersToRabbitRequestConverter.convertUsersToRabbitRequest(usersDto, StoricoOperazioni.IMPORTED_USER);
		
		rabbitTemplate.convertAndSend(queue.getName(), rabbitUserRequest);

		log.debug("FINE importUser: {}", usersDto);

	}

	/**
	 * PER IL DOWNLOAD CON LIMITATORE DI BANDA VEDERE:
	 * - https://stackoverflow.com/questions/3947621/how-can-i-limit-bandwidth-in-java
	 * - https://commons.apache.org/proper/commons-lang/apidocs/index.html?org/apache/commons/lang3/concurrent/TimedSemaphore.html
	 * 
	 * @param exportUserByIdRequest
	 * @return
	 * @throws JsonProcessingException
	 */
	public ExportUserDto exportUser( UserByIdRequest exportUserByIdRequest ) throws JsonProcessingException {

		log.debug("INIZIO exportUser - userByIdRequest: {}", exportUserByIdRequest);

		UsersDto userExport = getUserById( exportUserByIdRequest.getUserId() );

		String configurazioneJson = gson.toJson( userExport );
		String configurazioneJson1 = objectMapper.writeValueAsString(userExport);

		String configurazioneJsonMd5 = securityUtils.md5( configurazioneJson.getBytes( StandardCharsets.UTF_8 ));

		String configurazioneJsonMd5Cipher = null;
		try {

			configurazioneJsonMd5Cipher = securityUtils.encrypt( configurazioneJsonMd5, SecurityUtils.ALGORITHM_AES_CBC_PKCS5PADDING, secretKey, secretIv );

		} catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException | UnsupportedEncodingException
				| IllegalBlockSizeException | BadPaddingException | InvalidAlgorithmParameterException | IllegalArgumentException e) {
			throw new CypherException("ERRORE IN ENCRYPT DEL MD5: " + e.getMessage());
		}

		UsersDtoChecksum usersChecksum = modelMapper.map(userExport, UsersDtoChecksum.class);
		usersChecksum.setChecksum( configurazioneJsonMd5Cipher );

		String userChecksumJson = gson.toJson( usersChecksum );
		String userChecksumJson1 = objectMapper.writeValueAsString(usersChecksum);

		ExportUserDto exportUserDto = ExportUserDto.builder()
				.configurazione( userChecksumJson )
				.detail( userExport.getUsername() + "_" + dateConverter.convertDateToString( dateConverter.getCurrentRomeUtcTime(), DateConverter.DATE_FORMAT_EN) )
				.build();
		
		RabbitUserRequest rabbitUserRequest = usersToRabbitRequestConverter.convertUsersToRabbitRequest(userExport, StoricoOperazioni.EXPORTED_USER);
		
		rabbitTemplate.convertAndSend(queue.getName(), rabbitUserRequest);

		log.debug("FINE exportUser - exportUserDto: {}", exportUserDto);

		return exportUserDto;

	}
	
//	   public PasswordDto getPassword() {
//
//        log.debug("INIZIO getPassword");
//               
//        Password password = passwordService.getPasswordById(1L);
//        
//        PasswordDto passwordDto = modelMapper.map(password, PasswordDto.class);
//        
//        log.debug("FINE getPassword - getPassword: {}", passwordDto);
//        
//        return passwordDto;
//        
//    }
//    
//    public void updatePassword(PasswordDto passwordDto) {
//
//        log.debug("INIZIO updatePassword - passwordDto: {}", passwordDto);
//        
//        Password password = modelMapper.map(passwordDto, Password.class);
//        password.setId(1L);
//        password.setPassword( hashOf( passwordDto.getPassword().getBytes(StandardCharsets.UTF_8) ) );
//        
//        Password passwordSaved = passwordService.updatePassword(password);
//        
//        log.debug("FINE updatePassword - configurazioneSaved: {}", passwordSaved);
//        
//    }
//    
//    private static String hashOf(byte[] bytes) {
//        try {
//            // Create SHA256 Hash
//            MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
//            digest.update(bytes);
//            byte[] messageDigest = digest.digest();
//            // Create Hex String
//            StringBuffer hexString = new StringBuffer();
//            for (int i = 0; i < messageDigest.length; i++)
//                hexString.append(Integer.toHexString(0xFF & messageDigest[i]));
//            return hexString.toString();
//        } catch (NoSuchAlgorithmException e) {
//            e.printStackTrace();
//        }
//        return "";
//    }

}
