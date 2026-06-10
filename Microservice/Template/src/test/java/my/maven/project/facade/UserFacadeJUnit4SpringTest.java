package my.maven.project.facade;

import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
//import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
//import static org.junit.Assert.assertTrue;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
//import java.util.NoSuchElementException;
//import java.util.Optional;

import javax.validation.ConstraintViolationException;

import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;

import my.maven.project.bean.dto.UserByIdRequest;
import my.maven.project.config.BtmRegisterJndi;
import my.maven.project.config.DatasourceConfig;
import my.maven.project.config.PersistenceConfig;
import my.maven.project.config.RestTemplateTestConfig;
import my.maven.project.config.TestConfig;
import my.maven.project.bean.dto.CreateUserRequest;
//import my.maven.project.config.DataSourceH2ConfigTest;
//import my.maven.project.config.PersistenceConfig;
//import my.maven.project.config.WebMvcConfig;
import my.maven.project.bean.dto.DetailsDto;
import my.maven.project.bean.dto.DetailsRequest;
import my.maven.project.bean.dto.GrantsDto;
//import my.maven.project.bean.dto.GroupsDto;
import my.maven.project.bean.dto.RolesDto;
import my.maven.project.bean.dto.UpdateUserRequest;
import my.maven.project.bean.dto.UsersDto;
//import my.maven.project.entity.Users;
//import my.maven.project.repository.UsersRepository;

/**
 * Caused by: org.springframework.beans.BeanInstantiationException: Failed to instantiate [org.springframework.validation.beanvalidation.LocalValidatorFactoryBean]: Factory method 'getValidator' threw exception; nested exception is javax.validation.ValidationException: HV000183: Unable to initialize 'javax.el.ExpressionFactory'. Check that you have the EL dependencies on the classpath, or use ParameterMessageInterpolator instead
 * 
 * @author andrea
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
//@ContextConfiguration(classes = { WebMvcConfig.class })
@ContextConfiguration(classes = { PersistenceConfig.class, DatasourceConfig.class, TestConfig.class, BtmRegisterJndi.class, RestTemplateTestConfig.class })
@WebAppConfiguration
@ActiveProfiles("test")
public class UserFacadeJUnit4SpringTest {
	
	private Long DETAILS_ID = null;
	private Long GRANT_ID = null;
	private Long ROLE_ID = null;
	private Long GROUP_ID = null;
	private Long USER_ID = null;
	private String USER_PASSWORD = "password";
	private String USER_USERNAME = "username";
	private String DETAILS_PHONE_NUMBER = "phoneNumber";
	private String DETAILS_EMAIL = "qwerty@asdfgh.com";
	private String DETAILS_ADDRESS = "address";
	private String DETAILS_CF = "cf";
	private String DETAILS_SESSO = "M";
	private int    DETAILS_ETA = 45;
	private String DETAILS_DATA_NASCITA = "25/01/2000";
	private String DETAILS_SURNAME = "surname";
	private String DETAILS_NAME = "name";
    
//    @Autowired
//    private ValidatingService service;
//
//    @Test
//    void whenInputIsInvalid_thenThrowsException(){
//      Input input = invalidInput();
//
//      assertThrows(ConstraintViolationException.class, () -> {
//        service.validateInput(input);
//      });
//    }
	
    @Autowired
//    private UserService service;
    private TemplateFacade templateFacade;

    @Test
//    @Ignore
    public void findByIdTest() throws Exception {
    	
    	UserByIdRequest request = UserByIdRequest.builder()
    			.userId(USER_ID)
    			.build();
    	
		UsersDto result = templateFacade.getUserById( request.getUserId() );
    	
    	assertEquals(result.getId(), new Long(1L));

    }
    
    @Test
//    @Ignore
    public void findAllTest() throws Exception {
    	
    	List<UsersDto> result = templateFacade.getAllUsers();
    	
    	assertEquals(result.size(), 1);

    }
    
    // OK, MA FA FALLIRE GLI ALTRI TEST
    @Test
//    @Ignore
    public void createUserOKTest() throws Exception {
    	
    	UsersDto userDto = buildUsersDto();
    	
    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}
    	
    	DetailsRequest detaildRequest = DetailsRequest.builder()
    			.name(DETAILS_NAME)
    			.surname(DETAILS_SURNAME)
    			.eta(123)
    			.dataNascita( dataNascita )
    			.cf(DETAILS_CF)
    			.address(DETAILS_ADDRESS)
    			.email(DETAILS_EMAIL)
    			.sesso(DETAILS_SESSO)
    			.phoneNumber(DETAILS_PHONE_NUMBER)
    			.build();
		
		CreateUserRequest request = CreateUserRequest.builder()
    			.username(USER_USERNAME)
    			.password(USER_PASSWORD)
    			.enable(true)
    			.details( detaildRequest  )
    			.groupId(GROUP_ID)
    			.build();
    	
    	UsersDto userDtoNew = templateFacade.createUser( request );
    	
//    	assertEquals(userDtoNew, userDto);
    	assertEquals(userDtoNew.getUsername(), userDto.getUsername());
    	assertNotNull(userDtoNew);
//    	assertSame(userDtoNew, userDto);
    	
    	UserByIdRequest request2 = UserByIdRequest.builder()
    			.userId(USER_ID)
    			.build();
    	
    	UsersDto result = templateFacade.getUserById(request2.getUserId());
    	
//    	assertEquals(result.get(), user); // NON HA RISOLTO I GRUPPI, LazyInitializationException: NO SESSION
    	assertEquals(result.getUsername(), userDto.getUsername());
    	assertNotNull(result);
//    	assertSame(result.get(), user);
    	
    }
    
    @Test
//    @Ignore
    public void createUserInvalidSessoTest() {
    	
    	DETAILS_SESSO = "sesso";
    	
//    	UsersDto userDto = buildUser();
    	
    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}
    	
    	DetailsRequest detaildRequest = DetailsRequest.builder()
    			.name(DETAILS_NAME)
    			.surname(DETAILS_SURNAME)
    			.eta(123)
    			.dataNascita( dataNascita )
    			.cf(DETAILS_CF)
    			.address(DETAILS_ADDRESS)
    			.email(DETAILS_EMAIL)
    			.sesso(DETAILS_SESSO)
    			.phoneNumber(DETAILS_PHONE_NUMBER)
    			.build();
		
		CreateUserRequest request = CreateUserRequest.builder()
    			.username(USER_USERNAME)
    			.password(USER_PASSWORD)
    			.enable(true)
    			.details( detaildRequest  )
    			.groupId(GROUP_ID)
    			.build();

//      assertThrows(expectedThrowable, runnable)
    	assertThrows(ConstraintViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
//    	assertThrows(DataIntegrityViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
    		templateFacade.createUser( request );
//	        entityManager.flush();
    	});
    	
    }
    
    // OK DA SOLA, CON GLI ALTRI TEST FALLISCE
    @Test
//    @Ignore
    public void updateUserTest() throws Exception {

    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;

    	DETAILS_ADDRESS = "New Address";

//    	UsersDto userDto = buildUsersDto();
    	
    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}
    	
    	DetailsRequest detaildRequest = DetailsRequest.builder()
    			.name(DETAILS_NAME)
    			.surname(DETAILS_SURNAME)
    			.eta(123)
    			.dataNascita( dataNascita )
    			.cf(DETAILS_CF)
    			.address(DETAILS_ADDRESS)
    			.email(DETAILS_EMAIL)
    			.sesso(DETAILS_SESSO)
    			.phoneNumber(DETAILS_PHONE_NUMBER)
    			.build();
    	
    	UpdateUserRequest request = new UpdateUserRequest();
    	request.setUsername(USER_USERNAME);
    	request.setPassword(USER_PASSWORD);
    	request.setEnable(true);
    	request.setDetails( detaildRequest );
    	request.setGroupId(GROUP_ID);

    	UsersDto userDtoNew = templateFacade.updateUser( request );

    	//  	assertEquals(userNew, user);
    	assertEquals(userDtoNew.getDetails().getAddress(), DETAILS_ADDRESS);
    	assertNotNull(userDtoNew);
    	//  	assertSame(userNew, user);

    	UserByIdRequest request2 = UserByIdRequest.builder()
    			.userId(USER_ID)
    			.build();
    	
    	UsersDto result = templateFacade.getUserById(request2.getUserId());

    	//  	assertEquals(result.get(), user); // NON HA RISOLTO I GRUPPI, LazyInitializationException: NO SESSION
    	assertEquals(userDtoNew.getDetails().getAddress(), DETAILS_ADDRESS);
    	assertNotNull(result);
    	//  	assertSame(result.get(), user);

    }

    // OK
    @Test
//    @Ignore
    public void deleteUserTest() throws Exception {
    	
//    	Boolean result = templateFacade.existsById((long) 1);
//    	
//    	assertTrue( result );

    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;

//    	UsersDto userDto = buildUser();
    	
    	UserByIdRequest request = UserByIdRequest.builder()
    			.userId(USER_ID)
    			.build();

    	templateFacade.deleteUserById( request.getUserId() );

    	UsersDto result = templateFacade.getUserById( request.getUserId() );
    	
    	assertNotNull(result);

    }

//    // OK, MA FA FALLIRE GLI ALTRI TEST
//    @Test
//    @Ignore
//    public void deleteUserByIdTest() {
//    	
//    	Boolean result = templateFacade.existsById((long) 1);
//    	
//    	assertTrue( result );
//
//    	templateFacade.deleteUser( new UserParamsDto( (long) 1 ) );
//
//    	result = templateFacade.existsById((long) 1);
//    	
//    	assertFalse( result );
//
//    }

    private UsersDto buildUsersDto() {

    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}

    	DetailsDto details = DetailsDto.builder()
    			.id(DETAILS_ID)
    			.name(DETAILS_NAME)
    			.surname(DETAILS_SURNAME)
    			.dataNascita(dataNascita)
    			.eta(DETAILS_ETA)
    			.sesso(DETAILS_SESSO) // org.springframework.dao.DataIntegrityViolationException
    			.cf(DETAILS_CF)
    			.address(DETAILS_ADDRESS)
    			.email(DETAILS_EMAIL)
    			.phoneNumber(DETAILS_PHONE_NUMBER)
    			.build();

    	GrantsDto grant = GrantsDto.builder()
    			.id(GRANT_ID)
    			.code("code")
    			.description("description")
    			.enable(true)
    			.build();

    	List<GrantsDto> grants = new ArrayList<GrantsDto>();

    	grants.add(grant);

    	RolesDto role = RolesDto.builder()
    			.id(ROLE_ID)
    			.code("code")
    			.description("description")
    			.enable(true)
    			.grantList(grants)
    			.build();

    	List<RolesDto> roles = new ArrayList<RolesDto>();

    	roles.add(role);

//    	GroupsDto group = GroupsDto.builder()
//    			.id(GROUP_ID)
//    			.code("code")
//    			.description("description")
//    			.enable(true)
//    			.roleList(roles)
//    			.build();

//    	List<GroupsDto> groups = new ArrayList<GroupsDto>();
//
//    	groups.add(group);

    	UsersDto user = UsersDto.builder()
    			.id(USER_ID)
    			.username(USER_USERNAME)
    			.password(USER_PASSWORD)
    			.enable(true)
    			.details(details)
    			.groupId(GROUP_ID)
    			.build();

    	return user;

    }
    
//    // NOK CON L'H2 RITORNA 16 ELEMENTI
////    @Test
////    @Ignore
////    public void findMovimentiProspettoCassaByShopCodeRangeTest() throws Exception {
////
////    	Date dateFrom = null;
////    	Date dateTo = null;
////    	try {
////    		dateFrom = new SimpleDateFormat("yyyy-MM-dd").parse("2020-01-28");//("dd/MM/yyyy HH:mm:ss").parse("28/01/2020 10:00:00");
////    		dateTo = new SimpleDateFormat("yyyy-MM-dd").parse("2020-01-28");//("dd/MM/yyyy HH:mm:ss").parse("28/01/2020 10:00:00");
////    	} catch (ParseException e) {
////    		System.out.println(e);
////    	}
////
////    	MovimentiProspettoCassaRangeDto movimentiProspettoCassaRangeDto = service.findMovimentiProspettoCassaByShopCodeRange("801000", dateFrom, dateTo);
////
////    	checkAssert(movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto().size(), 4);
////    	
////    	for ( MovimentiProspettoCassaCurrentDto movimentiProspettoCassaCurrentDto : movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto() ) {
////
////    		checkAssert(movimentiProspettoCassaCurrentDto.getListaMovimentiProspettoCassaDataScassettamentoDto().size(), 8);
////
////    		for ( MovimentiProspettoCassaDataScassettamentoDto dto : movimentiProspettoCassaCurrentDto.getListaMovimentiProspettoCassaDataScassettamentoDto() ) {
////    			assertNotEquals("SCASSETTAMENTO_FUORI_PROCEDURA", dto.getTipoEvento());
////    		}
////    	}
////
////    }
//  
//    // NOK CON L'H2 RITORNA 16 ELEMENTI
//    @Test
//    @Ignore
//    public void findMovimentiProspettoCassaByShopCodeAndTerminalCodeRangeTest() throws Exception {
//
//    	Date dateFrom = null;
//    	Date dateTo = null;
//    	try {
//    		dateFrom = new SimpleDateFormat("yyyy-MM-dd").parse("2020-01-28");//("dd/MM/yyyy HH:mm:ss").parse("28/01/2020 10:00:00");
//    		dateTo = new SimpleDateFormat("yyyy-MM-dd").parse("2020-01-28");//("dd/MM/yyyy HH:mm:ss").parse("28/01/2020 10:00:00");
//    	} catch (ParseException e) {
//    		System.out.println(e);
//    	}
//
//    	MovimentiProspettoCassaRangeDto movimentiProspettoCassaRangeDto = service.findMovimentiProspettoCassaByShopCodeAndTerminalCodeRange("801000", "16", dateFrom, dateTo);
//
//    	checkAssert(movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto().size(), 3);
//    	
//    	for ( MovimentiProspettoCassaCurrentDto movimentiProspettoCassaCurrentDto : movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto() ) {
//
//    		checkAssert(movimentiProspettoCassaCurrentDto.getListaMovimentiProspettoCassaDataScassettamentoDto().size(), 8);
//
//    		for ( MovimentiProspettoCassaDataScassettamentoDto dto : movimentiProspettoCassaCurrentDto.getListaMovimentiProspettoCassaDataScassettamentoDto() ) {
//    			assertNotEquals("SCASSETTAMENTO_FUORI_PROCEDURA", dto.getTipoEvento());
//    		}
//    	}
//
//    }

}
