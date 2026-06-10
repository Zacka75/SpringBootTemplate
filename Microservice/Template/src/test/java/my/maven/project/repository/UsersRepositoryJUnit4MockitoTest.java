package my.maven.project.repository;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.validation.ConstraintViolationException;

import org.apache.logging.log4j.Logger;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.stubbing.Answer;

import my.maven.project.entity.Details;
import my.maven.project.entity.Grants;
import my.maven.project.entity.Groups;
import my.maven.project.entity.Roles;
import my.maven.project.entity.Users;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 31 Agosto 2022
 * 
 */ 
@RunWith(MockitoJUnitRunner.class)
public class UsersRepositoryJUnit4MockitoTest {
	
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
	private TemplateRepository usersRepository;
    
    private Logger logger;
	
	@Before
    public void setUp() throws Exception {

        logger = mock(Logger.class);
         
    }
	
	@Test
	public void countUsersTest(){
	
		when( usersRepository.count() ).thenReturn(123L);
		
		long userCount = usersRepository.count();

	    assertEquals(123L, userCount);
	    verify(usersRepository).count();
	    
	    usersRepository.findById( 123L );
        
	}
	
    @Test
    public void existUserByIdTest() {
    	
    	USER_ID = 1L;

        when( usersRepository.existsById( USER_ID ) ).thenReturn( true );
        
        Boolean exist = usersRepository.existsById( USER_ID );
        
        verify(usersRepository, Mockito.times(1)).existsById( USER_ID );
		
		assertTrue( exist ); 
		assertEquals(true, exist);
		
    }

    @Test
    public void findUserByIdTest() {
    	
    	USER_ID = 1L;
        
    	Users user = buildUser();
    	
    	when( usersRepository.findById( USER_ID ) ).thenReturn( Optional.of(user) );
        
    	Optional<Users> result = usersRepository.findById( USER_ID );
        
        assertEquals( result.get().getId(), user.getId() );
        assertSame( user, result.get() );
        assertNotNull( result.get() );
        
    }
    
	@Test
	public void findUserByIdNotPresentInDb() {
		
		USER_ID = -1L;
		
		when( usersRepository.findById( USER_ID ) ).thenReturn( null );
	
		Optional<Users> result = usersRepository.findById( USER_ID );
		
		verify(usersRepository).findById( USER_ID );
		
		assertEquals(null, result);
		assertNull( result );
		
	}
		
    @Test
    public void findAllUsersTest() {
    	
    	List<Users> usersList = new ArrayList<Users>();
    	
    	Users user = buildUser();
    	
    	usersList.add(user);
    	
    	when( usersRepository.findAll() ).thenReturn( usersList );
		
    	List<Users> actual = usersRepository.findAll();
    	
		verify( usersRepository ).findAll();
		
    	assertEquals(usersList, actual);
        
    }
    
    @Test
    public void createUserOKTest() {
    	
		doAnswer(new Answer<Void>() {
			public Void answer(InvocationOnMock invocation) {
				Users customer = invocation.getArgument(0);
				customer.setId(123L);
				return null;
			}
		}).when(usersRepository).save( any( Users.class ) );
    	
    	Users user = buildUser();
    	
		usersRepository.save(user);
		
		logger.info("Saved customer with id {}", 123L);
		
        verify(usersRepository).save( any( Users.class ) );
        verify(logger).info("Saved customer with id {}", 123L);
		
		assertEquals(user.getId(), (Long) 123L);
		
    }
    
    @Test
    public void createUserInvalidSessoTest() throws ConstraintViolationException {
    	
    	DETAILS_SESSO = "sesso";
		
		doThrow(ConstraintViolationException.class).when( usersRepository ).save( any( Users.class ) );
    	
    	Users user = buildUser();

    	assertThrows(ConstraintViolationException.class, () -> { 
    		usersRepository.save(user);
    	});
    	
    }
    
    @Test(expected = ConstraintViolationException.class)
    public void createUserInvalidSessoTest2() throws ConstraintViolationException {
    	
    	DETAILS_SESSO = "sesso";
		
		doThrow(ConstraintViolationException.class).when( usersRepository ).save( any( Users.class ) );
    	
    	Users user = buildUser();
    	
    	user.setDataCreazione(null);

    	usersRepository.save(user);
    	
    }
	
	@Test
	public void createUserWithException(){		
		
		Users user = buildUser();
		
		IllegalStateException illegalStateException = new IllegalStateException("");
				
		doThrow(illegalStateException).when( usersRepository ).save( user );
		
		try{
			usersRepository.save(user);
			fail("Should have thrown an EntityExistsException");
		}catch (Exception e) {
			assertSame(illegalStateException, e);
		}
		
		verify( usersRepository ).save( user );	
		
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
		}).when(usersRepository).save( any( Users.class ) );
    	
    	Users user = buildUser();
    	
		usersRepository.save(user);
		
		logger.info("Saved customer with id {}", 123L);
		
        verify(usersRepository).save( any( Users.class ) );
		
		assertEquals(user.getId(), (Long) 123L);
		verify(logger).info("Saved customer with id {}", 123L);
    	
		assertNotNull(user);
		assertEquals(user.getId(), (Long) 123L);
    	assertEquals(user.getDetails().getAddress(), DETAILS_ADDRESS);
		
    }
    
    @Test
    public void deleteUserTest() {
    	
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
    	Users user = buildUser();
    	
		doNothing().when( usersRepository ).delete( user );
		
		usersRepository.delete( user );
		
		verify(usersRepository).delete( user );
    	
    }
    
    @Test
    public void deleteUserByIdTest() {
    	
    	USER_ID = 1L;
    	
		doNothing().when( usersRepository ).deleteById( USER_ID );
		
		usersRepository.deleteById( USER_ID );
		
		verify(usersRepository).deleteById( USER_ID );
    	
    }
    
	@Test
	public void deleteUserExceptionTest(){
		
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
    	Users user = buildUser();
    	
		IllegalStateException illegalStateException = new IllegalStateException("");
				
		doThrow(illegalStateException).when( usersRepository ).delete( user );

		try{
			usersRepository.delete(user);
			fail("Should have thrown an EntityExistsException");
		}catch (Exception e) {
			assertSame(illegalStateException, e);
		}
		
		verify(usersRepository).delete(user);
		
	}
    
    private Users buildUser() {
    	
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
								 .dataDal(LocalDateTime.now())
								 .dataAl(LocalDateTime.now())
								 .info("{}")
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
    			.dataCreazione(LocalDate.now())
    			.details(details)
    			.groups(group)
    			.build();
    	
    	details.setUser(user);
    	
    	return user;
    	
    }

}
