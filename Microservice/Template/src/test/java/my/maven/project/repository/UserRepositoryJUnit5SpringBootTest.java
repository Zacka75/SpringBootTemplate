package my.maven.project.repository;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.sql.DataSource;
import javax.validation.ConstraintViolationException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.jdbc.core.JdbcTemplate;

import my.maven.project.entity.Details;
import my.maven.project.entity.Grants;
import my.maven.project.entity.Groups;
import my.maven.project.entity.Roles;
import my.maven.project.entity.Users;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 31 Luglio 2022
 * 
 */ 
@DataJpaTest
@DisplayName("TEST WITH JUNIT 5 JUPITER AND SPRING BOOT @DataJpaTest")
public class UserRepositoryJUnit5SpringBootTest {
	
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
	private DataSource dataSource;
	
	@Autowired 
	private JdbcTemplate jdbcTemplate;
	
	@Autowired 
	private EntityManager entityManager;
	
	@Autowired
	private TestEntityManager testEntityManager;
	
	@Autowired 
	private TemplateRepository usersRepository;
	
    @BeforeEach
    void init() {
        
    }
    
    @AfterEach
    public void tearDown() {
    	
    }
    
    @BeforeAll // VUOLE I METODI STATICI A MENO CHE NON SI DICHIARA L'ANNOTATION @TestInstance(Lifecycle.PER_CLASS)
    static void initAll() {
    	
    }  
    
	@Test
	void injectedComponentsAreNotNull(){
		org.assertj.core.api.Assertions.assertThat(dataSource).isNotNull();
		org.assertj.core.api.Assertions.assertThat(jdbcTemplate).isNotNull();
		org.assertj.core.api.Assertions.assertThat(entityManager).isNotNull();
		org.assertj.core.api.Assertions.assertThat(testEntityManager).isNotNull();
		org.assertj.core.api.Assertions.assertThat(usersRepository).isNotNull();
	}
    
	@Test
    @DisplayName("FIND ALL USERS TEST")
    public void findAllUsersTest() throws Exception {
    	
		List<Users> result = usersRepository.findAll();
	      
		org.assertj.core.api.Assertions.assertThat(result).isNotEmpty();
		org.assertj.core.api.Assertions.assertThat(result).hasSize(2);
		org.assertj.core.api.Assertions.assertThat(result).hasOnlyElementsOfType(Users.class);
		
		org.junit.Assert.assertEquals(result.size(), 2);
		org.junit.Assert.assertNotNull(result);
		org.junit.Assert.assertFalse(result.isEmpty());
		
		org.springframework.util.Assert.notEmpty(result, "message");
		org.springframework.util.Assert.hasLength("2", "message");
		org.springframework.util.Assert.noNullElements(result, "message");
		org.springframework.util.Assert.notEmpty(result, "message");
		org.springframework.util.Assert.notNull(result, "message");
		
		org.junit.jupiter.api.Assertions.assertEquals(result.size(), 2);
		org.junit.jupiter.api.Assertions.assertFalse(result.isEmpty());
		org.junit.jupiter.api.Assertions.assertNotNull(result);
		
		org.modelmapper.internal.util.Assert.notNull(result);

    }  
    
    @ParameterizedTest(name = "FIND USER BY ID: {0} ")
    @ValueSource(longs = { 1L, 2L })
    public void findUserByIdTest(Long userId) throws Exception {

    	Users result = usersRepository.findById( userId ).orElseThrow( () -> new NoSuchElementException( "Utente non trovato con id: ".concat( userId + "" ) ) ) ;
		
		org.assertj.core.api.Assertions.assertThat(result).isNotNull();
		org.assertj.core.api.Assertions.assertThat(result).isInstanceOf(Users.class);
		org.assertj.core.api.Assertions.assertThat(result.getEnable()).isTrue();
		
		org.junit.Assert.assertEquals(result.getId(), userId);
		org.junit.Assert.assertNotNull(result);
		
		org.springframework.util.Assert.notNull(result, "message");
		org.springframework.util.Assert.isInstanceOf(Users.class, result);
		org.springframework.util.Assert.isTrue(result.getEnable(), "message");
		
		org.junit.jupiter.api.Assertions.assertNotNull(result);
		org.junit.jupiter.api.Assertions.assertTrue(result.getEnable());
        
		org.modelmapper.internal.util.Assert.notNull(result);
		
    }  
    
    @ParameterizedTest(name = "FIND USER BY ID: {0} ")
    @ValueSource(longs = { 3L })
    public void findUserByIdNotExistTest(Long userId) throws Exception {
    	
    	org.junit.Assert.assertThrows(NoSuchElementException.class, () -> { 
    		usersRepository.findById( userId ).orElseThrow( () -> new NoSuchElementException( "Utente non trovato con id: ".concat( userId + "" ) ) ) ;
	  	});
    	
    	org.assertj.core.api.Assertions.assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(() -> {
    		usersRepository.findById( userId ).orElseThrow( () -> new NoSuchElementException( "Utente non trovato con id: ".concat( userId + "" ) ) ) ;
    	});
    	
    	org.junit.jupiter.api.Assertions.assertThrows(NoSuchElementException.class, () -> { 
    		usersRepository.findById( userId ).orElseThrow( () -> new NoSuchElementException( "Utente non trovato con id: ".concat( userId + "" ) ) ) ;
	  	});
    	
    }
    
    @Test
    public void findUserByIdTest() throws Exception {
    	
    	Users user = buildUser();
    	
    	org.junit.jupiter.api.Assertions.assertNull( user.getId() );

    	Users result = usersRepository.save(user);
    	
    	org.springframework.util.Assert.notNull(result, "message");
    	org.junit.jupiter.api.Assertions.assertNotNull( user.getId() );
    	org.assertj.core.api.Assertions.assertThat( user ).hasFieldOrPropertyWithValue("username", "username");

		Users result1 = usersRepository.findById( result.getId() ).get();
		
		org.assertj.core.api.Assertions.assertThat(result).isEqualTo(result1);
		org.junit.Assert.assertEquals(result, result1);
		org.junit.jupiter.api.Assertions.assertEquals(result, result1);
    	
		org.assertj.core.api.Assertions.assertThat(result).isNotNull();
		org.assertj.core.api.Assertions.assertThat(result).isInstanceOf(Users.class);
		org.assertj.core.api.Assertions.assertThat(result.getEnable()).isTrue();
		
		org.junit.Assert.assertEquals(result.getId(), new Long(5L));
		org.junit.Assert.assertEquals(result.getUsername(), USER_USERNAME);
		org.junit.Assert.assertNotNull(result);
		
		org.springframework.util.Assert.notNull(result, "message");
		org.springframework.util.Assert.isInstanceOf(Users.class, result);
		org.springframework.util.Assert.isTrue(result.getEnable(), "message");
		
		org.junit.jupiter.api.Assertions.assertNotNull(result);
		org.junit.jupiter.api.Assertions.assertTrue(result.getEnable());
        
		org.modelmapper.internal.util.Assert.notNull(result);
		
    } 
    
    @Test
    public void createUserOKTest() {
    	
    	GROUP_ID = 1L;
    	ROLE_ID = 1L;
    	GRANT_ID = 1L;

    	Users user = buildUser();
    	
    	org.junit.jupiter.api.Assertions.assertNull( user.getId() );

    	Users result1 = usersRepository.save/*AndFlush*/(user);
    	
    	org.junit.jupiter.api.Assertions.assertNotNull( user.getId() );
    	org.assertj.core.api.Assertions.assertThat( user ).hasFieldOrPropertyWithValue("username", "username");

    	Users result = usersRepository.findById( result1.getId() ).orElseThrow( () -> new NoSuchElementException( "Utente non trovato con id: ".concat( result1.getId() + "" ) ) );

		org.assertj.core.api.Assertions.assertThat(result).isNotNull();
		org.assertj.core.api.Assertions.assertThat(result).isInstanceOf(Users.class);
		org.assertj.core.api.Assertions.assertThat(result.getEnable()).isTrue();
		
    	org.junit.Assert.assertEquals(result.getId(), user.getId());
    	org.junit.Assert.assertEquals(result.getId(), result1.getId());
		org.junit.Assert.assertEquals(result.getId(), new Long(4L));
		org.junit.Assert.assertEquals(result.getUsername(), USER_USERNAME);
    	org.junit.Assert.assertEquals(result.getUsername(), user.getUsername());
    	org.junit.Assert.assertNotNull(result);
    	org.junit.Assert.assertNotNull(result.getId());
        org.junit.Assert.assertTrue(result.getId() > 0);
		
		org.springframework.util.Assert.notNull(result, "message");
		org.springframework.util.Assert.isInstanceOf(Users.class, result);
		org.springframework.util.Assert.isTrue(result.getEnable(), "message");
		
		org.junit.jupiter.api.Assertions.assertNotNull(result);
		org.junit.jupiter.api.Assertions.assertTrue(result.getEnable());
        
		org.modelmapper.internal.util.Assert.notNull(result);
		
        List<Users> results = usersRepository.findAll();
        org.assertj.core.api.Assertions.assertThat(results).hasSize(3).contains( result );
        
    }
    
    @Test
    public void createUserInvalidSessoTest() {

    	DETAILS_SESSO = "sesso";

    	Users user = buildUser();

    	org.junit.Assert.assertThrows(ConstraintViolationException.class, () -> { 
    		usersRepository.save(user);
    	});
    	
    	org.assertj.core.api.Assertions.assertThatExceptionOfType(ConstraintViolationException.class).isThrownBy(() -> {
    		usersRepository.save(user);
    	});
    	
    	org.junit.jupiter.api.Assertions.assertThrows(ConstraintViolationException.class, () -> { 
    		usersRepository.save(user);
	  	});

    }

    @ParameterizedTest(name = "UPDATE USER ID: {0} ")
    @ValueSource(longs = { 1L, 2L })
    public void updateUserTest(Long userId) {

    	DETAILS_ADDRESS = "New Address";

    	Users user = usersRepository.findById( userId ).orElseThrow( () -> new NoSuchElementException( "Utente non trovato con id: ".concat( userId + "" ) ) ) ;

    	user.getDetails().setAddress(DETAILS_ADDRESS);

    	Users result = usersRepository.save(user);     
        
		org.assertj.core.api.Assertions.assertThat(result).isNotNull();
		org.assertj.core.api.Assertions.assertThat(result).isInstanceOf(Users.class);
		org.assertj.core.api.Assertions.assertThat(result.getEnable()).isTrue();
		
    	org.junit.Assert.assertNotNull(result);
    	org.junit.Assert.assertNotNull(result.getId());
        org.junit.Assert.assertTrue(result.getId() > 0);
    	org.junit.Assert.assertEquals(result.getId(), user.getId());
		org.junit.Assert.assertEquals(result.getId(), userId);
		org.junit.Assert.assertEquals(result.getDetails().getAddress(), DETAILS_ADDRESS);
		org.junit.Assert.assertSame(result, user);
		
		org.springframework.util.Assert.notNull(result, "message");
		org.springframework.util.Assert.isInstanceOf(Users.class, result);
		org.springframework.util.Assert.isTrue(result.getEnable(), "message");
		
		org.junit.jupiter.api.Assertions.assertNotNull(result);
		org.junit.jupiter.api.Assertions.assertTrue(result.getEnable());
        
		org.modelmapper.internal.util.Assert.notNull(result);
		
    }

    @ParameterizedTest(name = "DELETE USER ID: {0} ")
    @ValueSource(longs = { 1L, 2L })
    public void deleteUserTest(Long userId) {

    	Users user = usersRepository.findById( userId ).get();
    	
    	org.junit.Assert.assertNotNull( user );
    	org.junit.jupiter.api.Assertions.assertNotNull( user );
    	org.assertj.core.api.Assertions.assertThat( user ).isNotNull();
    	org.springframework.util.Assert.notNull(user, "message");
    	org.junit.jupiter.api.Assertions.assertNotNull( user );
    	org.modelmapper.internal.util.Assert.notNull( user );

    	usersRepository.delete(user);

    	Optional<Users> result = usersRepository.findById( userId );
    	
    	org.junit.Assert.assertFalse( result.isPresent() );
    	org.junit.jupiter.api.Assertions.assertFalse( result.isPresent() );
    	org.assertj.core.api.Assertions.assertThat( result.isPresent() ).isFalse();
    	org.junit.jupiter.api.Assertions.assertFalse( result.isPresent() );

    	org.junit.jupiter.api.Assertions.assertEquals(result, Optional.empty());
    	org.junit.Assert.assertEquals(result, Optional.empty());
    	org.junit.jupiter.api.Assertions.assertEquals(result, Optional.empty());
    	org.assertj.core.api.Assertions.assertThat(result).isEqualTo(Optional.empty());
    	org.junit.jupiter.api.Assertions.assertEquals(result, Optional.empty());
    	
    }  
    
    @ParameterizedTest(name = "DELETE USER ID: {0} ")
    @ValueSource(longs = { 3L })
    public void deleteUserNotExistTest(Long userId) {
    	
    	USER_ID = userId;
    	
    	Users user = buildUser();
    	
    	usersRepository.delete(user);
    	
    }
    
    @ParameterizedTest(name = "DELETE USER BY ID: {0} ")
    @ValueSource(longs = { 1L })
    public void deleteUserByIdTest(Long userId) {
    	
    	usersRepository.deleteById( userId );
    	
    	Optional<Users> result = usersRepository.findById( userId );
    	
    	org.junit.Assert.assertThrows(NoSuchElementException.class, () -> { 
    		result.get();
    	});
    	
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
