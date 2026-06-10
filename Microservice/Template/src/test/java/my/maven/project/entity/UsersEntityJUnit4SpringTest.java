package my.maven.project.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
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
import org.springframework.transaction.annotation.Transactional; // OK ANCHE import javax.transaction.Transactional;

import my.maven.project.config.DatasourceConfig;
import my.maven.project.config.PersistenceConfig;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 31 Luglio 2022
 * 
 * TEST CON JUNIT 4 RECUPERANDO I PUNTAMENTI DEL DATASOURCE DALL'application.properties E DAGLI SQL
 * 
 * 
 * @Transactional // OK javax.persistence.TransactionRequiredException: No EntityManager with actual transaction available for current thread - cannot reliably process 'persist' call // NOK NO TRANSACTION IN PROGRESS
 * @ActiveProfiles("test")
 * @Ignore
 * @Rollback(true) // overrides the class-level defaultRollback setting
 * @TestPropertySource("classpath:sql/data.sql")
 * 
 * org.springframework.test.util.ReflectionTestUtils.setField(myService, "myCrudRepository", myCrudRepository)
 * 
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = { PersistenceConfig.class, DatasourceConfig.class })
@Transactional
public class UsersEntityJUnit4SpringTest /* extends AbstractTransactionalJUnit4SpringContextTests /* OK javax.persistence.TransactionRequiredException */ {
    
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

    @PersistenceContext//(unitName = "PU", type = PersistenceContextType.TRANSACTION)
    private EntityManager entityManager;
    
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
    	
        Users result = entityManager.find(Users.class, (long) 1);
        
        assertEquals(result.getId(), new Long(1L));
    	assertEquals(result.getUsername(), "Admin1");
    	assertNotNull(result);
        
    }
		
    @Test
    public void findAllUsersTest() {
		
		Query result = entityManager.createQuery("SELECT U FROM Users U"); // USERS -> USERS IS NOT MAPPED
		
        assertEquals(result.getResultList().size(), 2);
        
        TypedQuery<Users> result2 = entityManager.createQuery("SELECT U FROM Users U", Users.class);
        
        assertEquals(result2.getResultList().size(), 2);
        
    }
    
    @Test
    public void findAllUsersNamedTest() {

    	Query result = entityManager.createNamedQuery("Users.findAll");

    	assertEquals(result.getResultList().size(), 2);
    	
    	TypedQuery<Users> result2 = entityManager.createNamedQuery("Users.findAll", Users.class);

    	assertEquals(result2.getResultList().size(), 2);

    }
    
    @Test
    public void findAllUsersNativeTest() {

    	Query result = entityManager.createNativeQuery("SELECT * FROM USERS");

    	assertEquals(result.getResultList().size(), 2);
    	
    	Query result2 = entityManager.createNativeQuery("SELECT * FROM USERS", Users.class);

    	assertEquals(result2.getResultList().size(), 2);

    }
    
    @Test
    @Rollback(true)
    public void createUserOKTest() {
    	
    	Users user = buildUser();
    	
		entityManager.persist(user);
    	
    	Users result = entityManager.find(Users.class, (long) 4);
    	
    	assertEquals(result.getUsername(), user.getUsername());
    	assertNotNull(result);
    	
    }
    
    @Test
//    @Test(expected = ConstraintViolationException.class)
    public void createUserInvalidSessoTest() {
    	
    	DETAILS_SESSO = "sesso";
    	
    	Users user = buildUser();

    	assertThrows(ConstraintViolationException.class, () -> { 
    		entityManager.persist(user);
    	});
    	
    }
    
    @Test
    @Rollback(true)
    public void updateUserTest() {
    	
    	DETAILS_ADDRESS = "New Address";
    	
		Users user = entityManager.find(Users.class, (long) 1);
		
		user.getDetails().setAddress(DETAILS_ADDRESS);
		
		Users result = entityManager.merge(user);
    	
    	assertEquals(result.getDetails().getAddress(), DETAILS_ADDRESS);
    	assertNotNull(user);
    	assertSame(result, user);
    	
    }
    
    @Test
    @Rollback(true)
    public void deleteUserTest() {
    	
    	Users user = entityManager.find(Users.class, (long) 1);
    	
    	entityManager.remove(user);
    	
    	Users result = entityManager.find(Users.class, (long) 1);
    	
    	assertNull(result);
    	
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
