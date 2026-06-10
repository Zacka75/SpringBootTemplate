package my.maven.project.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.transaction.annotation.Transactional;

import my.maven.project.config.BtmRegisterJndi;
import my.maven.project.config.DatasourceConfig;
import my.maven.project.config.ModelMapperConfig;
import my.maven.project.config.PersistenceConfig;
import my.maven.project.config.RestTemplateTestConfig;
import my.maven.project.config.SpringJUnit4TestConfig;
import my.maven.project.entity.Details;
import my.maven.project.entity.Grants;
import my.maven.project.entity.Groups;
import my.maven.project.entity.Roles;
import my.maven.project.entity.Users;

/**
 * 
 * @author andrea
 * 
 * TEST CON JUNIT 4 RECUPERANDO I PUNTAMENTI DEL DATASOURCE DALL'application.properties E DAGLI SQL
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = { PersistenceConfig.class, DatasourceConfig.class, SpringJUnit4TestConfig.class, BtmRegisterJndi.class, RestTemplateTestConfig.class, ModelMapperConfig.class })
@Transactional
public class UserServiceJUnit4SpringTest {
	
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
	
    @Autowired
    private TemplateService service;

    @Test
    public void findByIdTest() throws Exception {
    	
    	Users result = service.getUserById( 1L );
    	
    	assertEquals(result.getId(), new Long(1L));

    }
    
    @Test
    public void findAllTest() throws Exception {
    	
    	List<Users> result = service.getAllUsers();
    	
    	assertEquals(result.size(), 2);

    }
    
    @Test
    public void createUserOKTest() throws Exception {
    	
    	Users userDto = buildUsers();
    	
    	Users userDtoNew = service.createUser(userDto);
    	
    	assertEquals(userDtoNew, userDto);
    	assertEquals(userDtoNew.getUsername(), userDto.getUsername());
    	assertNotNull(userDtoNew);
    	assertSame(userDtoNew, userDto);
    	
    	Users result = service.getUserById( userDtoNew.getId() );
    	
    	assertEquals(result, userDtoNew);
    	assertEquals(result.getUsername(), userDto.getUsername());
    	assertNotNull(result);
    	assertSame(result, userDtoNew);
    	
    }
    
    @Test
    public void createUserInvalidSessoTest() {
    	
    	DETAILS_SESSO = "sesso";
    	
    	Users userDto = buildUsers();

    	assertThrows(ConstraintViolationException.class, () -> { 
    		service.createUser(userDto);
    	});
    	
    }
    
    @Test
    public void updateUserTest() {

    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;

    	DETAILS_ADDRESS = "New Address";

    	Users userDto = buildUsers();

    	Users userDtoNew = service.updateUser(userDto);

//    	assertEquals(userDtoNew, userDto);
    	assertEquals(userDtoNew.getDetails().getAddress(), DETAILS_ADDRESS);
    	assertNotNull(userDtoNew);
//    	assertSame(userDtoNew, userDto);

    	Users result = service.getUserById( userDtoNew.getId() );

    	assertEquals(result, userDtoNew);
    	assertEquals(userDtoNew.getDetails().getAddress(), DETAILS_ADDRESS);
    	assertNotNull(result);
    	assertSame(result, userDtoNew);

    }

    @Test
    public void deleteUserTest() {

    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;

    	Users user = buildUsers();

    	service.deleteUser( user.getId() );

    	Users result = null;
    	
    	try {
    	     result = service.getUserById( user.getId() );
    	} catch(NoSuchElementException e) {}
    	
    	assertNull(result);

    }

    private Users buildUsers() {

    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}

    	Details details = Details.builder()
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

    	Grants grant = Grants.builder()
    			.id(GRANT_ID)
    			.code("code")
    			.description("description")
    			.enabled(true)
    			.build();

    	Set<Grants> grants = new HashSet<Grants>();

    	grants.add(grant);

    	Roles role = Roles.builder()
    			.id(ROLE_ID)
    			.code("code")
    			.description("description")
    			.enable(true)
    			.grants(grants)
    			.build();

    	List<Roles> roles = new ArrayList<Roles>();

    	roles.add(role);

    	Groups group = Groups.builder()
    			.id(GROUP_ID)
    			.code("code")
    			.description("description")
    			.enable(true)
    			.role(role)
    			.build();

    	List<Groups> groups = new ArrayList<Groups>();

    	groups.add(group);

    	Users user = Users.builder()
    			.id(USER_ID)
    			.username(USER_USERNAME)
    			.password(USER_PASSWORD)
    			.enable(true)
    			.details(details)
    			.groups(group)
    			.build();

    	return user;

    }

}
