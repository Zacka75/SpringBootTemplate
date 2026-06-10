package my.maven.project.entity;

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
import static org.mockito.Mockito.spy;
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
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;
import javax.validation.ConstraintViolationException;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.stubbing.Answer;
import org.slf4j.Logger;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 31 Agosto 2022
 * 
 * TEST CON JUNIT 4 MOCKANDO L'ENTITY MANAGER CON MOCKITO
 * 
 * 
 * //@ExtendWith(MockitoExtension.class)
 *
 * when( entityManager.persist( any( Users.class ) ) ).thenReturn( new Users() ); // The method when(T) in the type Mockito is not applicable for the arguments (void)
 *     	when( entityManager.find( Users.class, user.getId() ) ).thenReturn( user );
 *      when(entityManager.createNamedQuery("getStudent")).thenReturn(query);
 *      when(query.getSingleResult()).thenReturn(student);
 *    	when(mockRepository.findById(1L)).thenReturn(Optional.of(book));
 *      when( entityManager.find( Users.class, id ) ).thenReturn( null );
 *      when( entityManager.find( Users.class, 1L ) ).thenReturn( user );
 *      when(entityManager.createNamedQuery("getStudent")).thenReturn(query);
 *      when(query.getSingleResult()).thenReturn(student);
 *    	when(mockRepository.findById(1L)).thenReturn(Optional.of(book));
 * 		when( usersRepository.count() ).thenReturn(123L);
 * //    	when(dao.save(customer)).thenReturn(true);
 * //    	OngoingStubbing<Users> stub = when( usersRepository.save(user) );
 * //    	when( usersRepository.save( any( Users.class ) ) ).thenReturn( new Users() );
 * //    	when( usersRepository.save(any(Users.class)) ).thenThrow(RuntimeException.class);
 * //    	when( usersRepository.save( user ) ).thenReturn( new Users() );
 * //    	when( usersRepository.save( user ) ).thenThrow(RuntimeException.class);
 *     	
 * //		org.mockito.exceptions.base.MockitoException: Only void methods can doNothing()!
 * //		doNothing().when(usersRepository).save( any( Users.class ) );
 * //		when(userRepository.saveCustomer(anyString(), anyString())).thenAnswer(new Answer<Customer>() {
 * //			public Customer answer(InvocationOnMock invocation) throws Throwable {
 * //				String firstName = invocation.getArgument(0);
 * //				String lastName = invocation.getArgument(1);
 * //				Customer newCustomer = new Customer(firstName, lastName);
 * //				newCustomer.setFullName(firstName+" "+lastName);
 * //				newCustomer.setSince(LocalDate.now());
 * //				return newCustomer;
 * //			}
 * //		});
 * 
 * //    	org.mockito.exceptions.misusing.UnnecessaryStubbingException: 
 * //		Unnecessary stubbings detected in test class: UsersEntityJUnit4MockitoTest
 * //		Clean & maintainable test code requires zero unnecessary code.
 * //		when(entityManager.getTransaction()).thenReturn(transaction);
 * 
 * doThrow(Exception.class).when(myCrudRepository).delete(anyLong());
 * 
 *      verify(entityManager).find(Users.class, USER_ID);
 *      verify(usersRepository).count(), 1L);
 *      //        verify(usersRepository).save( any( Users.class ) );
 * 
 * //        verify(usersRepository, times(1)).existsById( 1L );//(anyString());
 * 
 * //        verify(usersRepository, never()).delete( any( Users.class ) );
 *         
 * //        when( entityManager.merge( any( Users.class ) ) ).thenReturn( new Users() );
 * //        when( entityManager.merge( result ) ).thenReturn( new Users() );
 * 
 * //    	when(myCrudRepository.findOne(0L)).thenReturn(new TableEntry());
 * //        myService.removeTableEntry(0l, USERID);
 * //        verify(myCrudRepository, times(1)).delete(0L);
 * 
 * verify(usersRepository, Mockito.times(1)).existsById(anyString()); // import static org.mockito.ArgumentMatchers.anyString; import org.mockito.Mockito;
 * verify(usersRepository, Mockito.times(1)).existsById(anyBoolean()); // import static org.mockito.ArgumentMatchers.anyBoolean; import org.mockito.Mockito;
 * 
 * 
 * org.mockito.Spy o org.mockito.Mock
 * 
 * @InjectMocks // MockitoException: Cannot instantiate @InjectMocks field named 'entityManager'! Cause: the type 'EntityManager' is an interface //import org.mockito.InjectMocks;
 * private EntityManager entityManager;
 * 
 * MockitoAnnotations.initMocks(this); // DEPRECATO
 * 
 * templateService = mock(TemplateService.class); // ALTERNATIVA A @Mock 
 * 
 * 
// import org.springframework.boot.test.mock.mockito.MockBean;
//
// SPRING BOOT @RunWith(SpringRunner.class)
//
//  @MockBean
//  UserRepository mockRepository;
//  
//  @Autowired
//  ApplicationContext context;
//  
//  @Test
//  public void givenCountMethodMocked_WhenCountInvoked_ThenMockValueReturned() {
//      Mockito.when(mockRepository.count()).thenReturn(123L);
//
//      UserRepository userRepoFromContext = context.getBean(UserRepository.class);
//      long userCount = userRepoFromContext.count();
//
//      Assert.assertEquals(123L, userCount);
//      Mockito.verify(mockRepository).count();
//  }
	
	
//	@Configuration
//	@EnableJpaRepositories(basePackages = "my.maven.project.repository")
//	static class TestConfiguration {
//
//	    @Bean
//	    public EntityManagerFactory entityManagerFactory() {
//	        return mock(EntityManagerFactory.class);
//	    }
//
//	    @Bean
//	    public EntityManager entityManager() {
//	        EntityManager entityManagerMock = mock(EntityManager.class);
//	        //when(entityManagerMock.getMetamodel()).thenReturn(mock(Metamodel.class));
//	        when(entityManagerMock.getMetamodel()).thenReturn(mock(MetamodelImpl.class));
//	        return entityManagerMock;
//	    }
//
//	    @Bean
//	    public PlatformTransactionManager transactionManager() {
//	        return mock(JpaTransactionManager.class);
//	    }
//
//	}
 * 
 */
@RunWith(MockitoJUnitRunner.class) 
public class UsersEntityJUnit4MockitoTest {
    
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
    private EntityManager entityManager;
    
	private EntityTransaction transaction;
	
	@Spy
	private Query query;
    
    private Logger logger;
    
	@Before
	public void setup(){
		
		assertNotNull( entityManager );
		
		transaction = mock(EntityTransaction.class); // ALTERNATIVA A @Mock o @Spy
		
		assertNotNull( transaction );
		
		assertNotNull( query );
		
		logger = spy(Logger.class);
		
		assertNotNull( logger );
		
	}

    @Test
    public void findUserByIdTest() {
    	
    	USER_ID = 1L;
        
    	Users user = buildUser();
    	
    	when( entityManager.find( Users.class, user.getId() ) ).thenReturn( user );
        
        Users result = entityManager.find( Users.class, user.getId() );
        
        verify(entityManager).find(Users.class, USER_ID);
        
        assertEquals(result.getId(), USER_ID);
        assertSame(user, result);
        
    }
    
	@Test
	public void findUserByIdNotPresentInDb() {
		
		Long id = -1L;
		
		when( entityManager.find( Users.class, id ) ).thenReturn( null );
	
		Users result = entityManager.find( Users.class, id);
		
		verify(entityManager).find(Users.class, id);
		
		assertEquals(null, result);
		assertNull( result );
		
	}
		
    @Test
    public void findAllUsersTest() {
    	
    	USER_ID = 1L;
    	
    	String queryString = "SELECT U FROM " + Users.class.getName() + " U";
    	
    	List<Users> usersList = new ArrayList<Users>();
    	
    	Users user = buildUser();
    	
    	usersList.add(user);
    	
    	when(query.getResultList()).thenReturn( usersList );
    	when(entityManager.createNativeQuery( queryString )).thenReturn( query );   	
    	
    	Query query = entityManager.createNativeQuery( queryString );
		
    	@SuppressWarnings("unchecked")
		List<Users> actual = query.getResultList();
    	
		verify(query).getResultList();
		verify(entityManager).createNativeQuery(queryString);
		
    	assertEquals(query.getResultList().size(), 1);
    	assertEquals(usersList, actual);

    }
    
    @Test
    public void findAllUsersNamedTest() {

    	USER_ID = 1L;

    	Users user = buildUser();

    	List<Users> usersList = new ArrayList<Users>();
    	usersList.add(user);

    	when(query.getResultList()).thenReturn( usersList );
    	when(entityManager.createNamedQuery("Users.findAll")).thenReturn(query);

    	Query query = entityManager.createNamedQuery("Users.findAll");

    	@SuppressWarnings("unchecked")
    	List<Users> actual = query.getResultList();

    	verify(query).getResultList();
    	verify(entityManager).createNamedQuery("Users.findAll");

    	assertEquals(query.getResultList().size(), 1);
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
		}).when(entityManager).persist( any( Users.class ) );
    	
    	Users user = buildUser();
    	
		entityManager.persist(user);
		
		logger.info("Saved customer with id {}", 123L);
		
		verify(entityManager).persist( user );
        verify(entityManager).persist( any( Users.class ) );
		verify(logger).info("Saved customer with id {}", 123L);
		
		assertEquals(user.getId(), (Long) 123L);

    }
    
	@Test
	public void persist() {		
		
		Users user = buildUser();
		
		doNothing().when(entityManager).persist( user );
		
		entityManager.persist(user);
		
		verify(entityManager).persist(user);		

	}
	
	@Test
	public void persistDaoStoreException(){		
		
		Users user = buildUser();
		
		IllegalStateException illegalStateException = new IllegalStateException("");
				
		doThrow(illegalStateException).when(entityManager).persist( user );
		
		try{
			entityManager.persist(user);
			fail("Should have thrown an EntityExistsException");
		}catch (Exception e) {
			assertSame(illegalStateException, e);
		}
		
		verify(entityManager).persist( user );	
		
	}
    
    @Test
    public void createUserInvalidSessoTest() {
    	
    	DETAILS_SESSO = "sesso";
    	
    	doThrow(ConstraintViolationException.class).when( entityManager ).persist( any( Users.class ) );
    	
    	Users user = buildUser();

    	assertThrows(ConstraintViolationException.class, () -> { 
    		entityManager.persist(user);
    	});
    	
    }
    
    @Test(expected = ConstraintViolationException.class)
    public void createUserInvalidSessoTest2() {
    	
    	DETAILS_SESSO = "sesso";
    	
    	doThrow(ConstraintViolationException.class).when( entityManager ).persist( any( Users.class ) );
    	
    	Users user = buildUser();
    	
    	user.setDataCreazione(null);

    	entityManager.persist(user);
    	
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
		}).when(entityManager).merge(any(Users.class));
    	
    	Users user = buildUser();
    	
		entityManager.merge(user);
		
		verify( entityManager ).merge( user );
//		verify(logger).info("Saved customer with id {}", 123L);
		
		assertEquals(user.getId(), (Long) 123L);
    	
    }
    
    @Test
    public void deleteUserTest() {
    	
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
    	Users user = buildUser();
    	
		doNothing().when(entityManager).remove(user);
		
		entityManager.remove(user);
		
		verify(entityManager).remove(user);
		
    	
    	Users result2 = entityManager.find(Users.class, (long) 1);
    	
    	assertNull(result2);
    	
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
		
		doThrow(illegalStateException).when(entityManager).remove(user);

		try{
			entityManager.remove(user);
			fail("Should have thrown an EntityExistsException");
		}catch (Exception e) {
			assertSame(illegalStateException, e/* .getCause() */);
		}		
		verify(entityManager).remove(user);		
	}
    
    @After
    public void tearDownWithinTransaction() {
        // execute "tear down" logic within the transaction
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
