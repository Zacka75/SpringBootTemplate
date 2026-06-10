package my.maven.project.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.fail;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import org.apache.logging.log4j.Logger;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.mockito.Mock;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.stubbing.Answer;

import my.maven.project.entity.Details;
import my.maven.project.entity.Grants;
import my.maven.project.entity.Groups;
import my.maven.project.entity.Roles;
import my.maven.project.entity.Users;

/**
 * https://reflectoring.io/spring-boot-data-jpa-test/
 * 
 * https://www.xspdf.com/resolution/53061043.html
 * 
 * 
 * https://semaphoreci.com/community/tutorials/stubbing-and-mocking-with-mockito-2-and-junit
 * 
 * http://www.tzavellas.com/techblog/2016/01/12/jpa-mockito-answers/
 * 
 * 
 * https://github.com/jeffxor/jaymen-code-examples/blob/master/candidate-database-jpa/src/test/java/com/jaymen/candidate/dao/jpa/EmploymentDaoJpaTest.java
 * 
 * 
 * //org.mockito.exceptions.base.MockitoException: Only void methods can doNothing()!
 * //doNothing().when(usersRepository).save( any( Users.class ) );
 * doAnswer(new Answer<Void>() {
 * 		public Void answer(InvocationOnMock invocation) {
 * 			Users customer = invocation.getArgument(0);
 * 			customer.setId(123L);
 * 			return null;
 * 		}
 * 	}).when( templateService ).createUser( any( Users.class ) );
		
 * @author andrea
 * 
 * TEST CON JUNIT 4 MOCKANDO L'ENTITY MANAGER CON MOCKITO
 * 
 */
@RunWith(MockitoJUnitRunner.class)
public class UserServiceJUnit4MockitoTest {
	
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
	
    @Mock
    private TemplateService templateService;
    
    private Logger logger;
    
	@Before
    public void setUp() throws Exception {

		templateService = mock(TemplateService.class);
		
		logger = mock(Logger.class);
         
    }
    
    @Test
    public void findUserByIdTest() {
    	
    	USER_ID = 1L;
        
    	Users user = buildUsers();
    	
    	when( templateService.getUserById( USER_ID ) ).thenReturn( user );
        
    	Users result = templateService.getUserById( USER_ID );
    	
    	verify(templateService).getUserById( USER_ID );
        
        assertEquals( result.getId(), user.getId() );
        assertSame( user, result );
        assertNotNull( result );
        
    }
    
	@Test
	public void findUserByIdNotPresentInDb() {
		
		USER_ID = -1L;
		
		when( templateService.getUserById( USER_ID ) ).thenReturn( null );
	
		Users result = templateService.getUserById( USER_ID );
		
		verify(templateService).getUserById( USER_ID );
		
		assertEquals(null, result);
		assertNull( result );
		
	}
		
    @Test
    public void findAllUsersTest() {
    	
    	List<Users> usersList = new ArrayList<Users>();
    	
    	Users user = buildUsers();
    	
    	usersList.add(user);
    	
    	when( templateService.getAllUsers() ).thenReturn( usersList );
		
    	List<Users> actual = templateService.getAllUsers();
    	
		verify( templateService ).getAllUsers();
		
    	assertEquals(usersList, actual);
        
    }
    
    @Test
    public void createUserOKTest() throws Exception {
    	
		doAnswer(new Answer<Void>() {
			public Void answer(InvocationOnMock invocation) {
				Users customer = invocation.getArgument(0);
				customer.setId(123L);
				return null;
			}
		}).when(templateService).createUser( any( Users.class ) );
    	
    	Users user = buildUsers();
    	
		templateService.createUser(user);
		
		logger.info("Saved customer with id {}", 123L);
		
        verify(templateService).createUser( any( Users.class ) );
        verify(logger).info("Saved customer with id {}", 123L);
		
		assertEquals(user.getId(), (Long) 123L);
    	
    }
    
    @Test
    public void createUserInvalidSessoTest() throws Exception {
    	
    	DETAILS_SESSO = "sesso";
		
		doThrow(ConstraintViolationException.class).when( templateService ).createUser( any( Users.class ) );
    	
    	Users user = buildUsers();

    	assertThrows(ConstraintViolationException.class, () -> { 
    		templateService.createUser( user );
    	});
    	
    }
    
	@Test
	public void persist() throws Exception {		
		
		Users user = buildUsers();
		
		doAnswer(new Answer<Void>() {
			public Void answer(InvocationOnMock invocation) {
				Users customer = invocation.getArgument(0);
				customer.setId(123L);
				return null;
			}
		}).when( templateService ).createUser( any( Users.class ) );
		
		templateService.createUser( user );
		
		verify( templateService ).createUser( user );	
		
		assertEquals(user.getId(), (Long) 123L);
		
	}
	
	@Test
	public void persistDaoStoreException() throws Exception{		
		
		Users user = buildUsers();
		
		IllegalStateException illegalStateException = new IllegalStateException("");
				
		doThrow(illegalStateException).when( templateService ).createUser( user );
		
		try{
			templateService.createUser( user );
			fail("Should have thrown an EntityExistsException");
		}catch (Exception e) {
			assertSame(illegalStateException, e);
		}
		
		verify( templateService ).createUser( user );	
		
	}
    
    @Test
    public void updateUserTest() {
    	
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
    	DETAILS_ADDRESS = "New Address";
    	
		doAnswer(new Answer<Void>() {
			public Void answer(InvocationOnMock invocation) {
				Users customer = invocation.getArgument(0);
				customer.setId(123L);
				return null;
			}
		}).when( templateService ).updateUser( any( Users.class ) );
    	
    	Users user = buildUsers();
    	
		templateService.updateUser( user );
		
		logger.info("Saved customer with id {}", 123L);
		
        verify( templateService ).updateUser( any( Users.class ) );
        verify(logger).info("Saved customer with id {}", 123L);
		
		assertEquals(user.getId(), (Long) 123L);
//		verify(logger).info("Saved customer with id {}", 123L);
    	
    	assertEquals(user.getDetails().getAddress(), DETAILS_ADDRESS);
    	assertNotNull(user);

    }

    @Test
    public void deleteUserTest() {
    	
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
    	Users user = buildUsers();
    	
		doNothing().when( templateService ).deleteUser( user.getId() );
		
		templateService.deleteUser( user.getId() );
		
		verify(templateService).deleteUser( user.getId() );
    	
    }
    
	@Test
	public void deleteUserExceptionTest(){
		
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
    	Users user = buildUsers();
    	
		IllegalStateException illegalStateException = new IllegalStateException("");
				
		doThrow(illegalStateException).when( templateService ).deleteUser( user.getId() );

		try{
			templateService.deleteUser( user.getId() );
			fail("Should have thrown an EntityExistsException");
		}catch (Exception e) {
			assertSame(illegalStateException, e);
		}
		
		verify(templateService).deleteUser( user.getId() );
		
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
