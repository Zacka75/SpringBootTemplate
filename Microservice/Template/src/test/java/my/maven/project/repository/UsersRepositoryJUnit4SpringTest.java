package my.maven.project.repository;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

import javax.annotation.Resource;
import javax.validation.ConstraintViolationException;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.transaction.AfterTransaction;
import org.springframework.test.context.transaction.BeforeTransaction;
import org.springframework.transaction.annotation.Transactional;

import my.maven.project.config.DatasourceConfig;
import my.maven.project.config.PersistenceConfig;
import my.maven.project.entity.Details;
import my.maven.project.entity.Grants;
import my.maven.project.entity.Groups;
import my.maven.project.entity.Roles;
import my.maven.project.entity.Users;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 31 Settembre 2022
 * 
 */ 
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = { PersistenceConfig.class, DatasourceConfig.class })
@Transactional
public class UsersRepositoryJUnit4SpringTest {
    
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

    @Resource  // @Autowired OK
    private TemplateRepository usersRepository;
    
    @BeforeTransaction
    public void verifyInitialDatabaseState() {
        // logic to verify the initial state before a transaction is started
    }
    
    @Before
    public void setUpTestDataWithinTransaction() {
        // set up test data within the transaction
    }

    @Test
    public void findUserByIdTest() {
        
        Optional<Users> result = usersRepository.findById((long) 1);
        
        assertEquals(result.get().getId(), new Long(1L));
        assertNotNull(result.get());
        
    }
		
    @Test
    public void findAllUsersTest() {
		
		List<Users> result = usersRepository.findAll();
      
		assertEquals(result.size(), 2);
        
    }
    
    @Test
    @Rollback(true)
    public void createUserOKTest() {
    	
    	Users user = buildUser();
    	
    	Users userNew = usersRepository.save(user);
    	
    	assertNotNull(userNew);
    	assertEquals(userNew, user);
    	assertEquals(userNew.getUsername(), user.getUsername());
    	assertSame(userNew, user);
    	
    	Optional<Users> result = usersRepository.findById( userNew.getId() );
    	
    	assertNotNull(result.get());
    	assertEquals(result.get().getUsername(), user.getUsername());
    	assertSame(result.get().getUsername(), user.getUsername());
    	
    }
    
    @Test
    public void createUserInvalidSessoTest() {
    	
    	DETAILS_SESSO = "sesso";
    	
    	Users user = buildUser();

    	assertThrows(ConstraintViolationException.class, () -> {
    		usersRepository.save(user);
    	});
    	
    }
    
    @Test
    @Rollback(true)
    public void updateUserTest() {
    	
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
    	DETAILS_ADDRESS = "New Address";
    	
    	Users user = buildUser();
    	
    	Users userNew = usersRepository.save(user);
    	
    	assertNotNull(userNew);
    	assertEquals(userNew.getDetails().getAddress(), DETAILS_ADDRESS);
    	assertSame(userNew.getDetails().getAddress(), DETAILS_ADDRESS);
    	
    	Optional<Users> result = usersRepository.findById( userNew.getId() );
    	
    	assertNotNull(result.get());
    	assertEquals(userNew.getDetails().getAddress(), DETAILS_ADDRESS);
    	assertSame(userNew.getDetails().getAddress(), DETAILS_ADDRESS);
    	
    }
    
    @Test
    @Rollback(true)
    public void deleteUserTest() {
    	
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
    	Users user = buildUser();
    	
    	usersRepository.delete(user);
    	
    	Optional<Users> result = usersRepository.findById((long) 1);
    	
    	assertThrows(NoSuchElementException.class, () -> { 
    		result.get();
    	});
    	
    }
    
    @Test
    @Rollback(true)
    public void deleteUserByIdTest() {
    	
    	usersRepository.deleteById((long) 1);
    	
    	Optional<Users> result = usersRepository.findById((long) 1);
    	
    	assertThrows(NoSuchElementException.class, () -> { 
    		result.get();
    	});
    	
    }
    
    @After
    public void tearDownWithinTransaction() {
        // execute "tear down" logic within the transaction
    }

    @AfterTransaction
    public void verifyFinalDatabaseState() {
        // logic to verify the final state after transaction has rolled back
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
