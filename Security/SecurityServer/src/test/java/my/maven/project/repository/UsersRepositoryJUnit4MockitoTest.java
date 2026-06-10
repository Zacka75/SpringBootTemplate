//package my.maven.project.repository;
//
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertNotNull;
//import static org.junit.Assert.assertNull;
//import static org.junit.Assert.assertSame;
////import static org.junit.Assert.assertThat;
//import static org.junit.Assert.assertThrows;
//import static org.junit.Assert.assertTrue;
//import static org.junit.Assert.fail;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.doAnswer;
//import static org.mockito.Mockito.doNothing;
//import static org.mockito.Mockito.doThrow;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.List;
//import java.util.Optional;
//
////import javax.validation.ConstraintViolationException;
//
//import org.apache.logging.log4j.Logger;
//import org.hibernate.exception.ConstraintViolationException;
//import org.junit.Before;
////import org.junit.Ignore;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//
////import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.invocation.InvocationOnMock;
//import org.mockito.junit.MockitoJUnitRunner;
//import org.mockito.stubbing.Answer;
//
//import my.maven.project.entity.Users;
//
///**
// * https://reflectoring.io/spring-boot-data-jpa-test/
// * 
// * https://www.xspdf.com/resolution/53061043.html
// * 
// * 
// * https://semaphoreci.com/community/tutorials/stubbing-and-mocking-with-mockito-2-and-junit
// * 
// * http://www.tzavellas.com/techblog/2016/01/12/jpa-mockito-answers/
// * 
// * 
// * https://github.com/jeffxor/jaymen-code-examples/blob/master/candidate-database-jpa/src/test/java/com/jaymen/candidate/dao/jpa/EmploymentDaoJpaTest.java
// * 
// */
//@RunWith(MockitoJUnitRunner.class) // (SpringJUnit4ClassRunner.class)
////@ContextConfiguration(classes = { DataSourceH2ConfigTest.class, PersistenceConfig.class })
////@WebAppConfiguration
////@ActiveProfiles("test")
////@DataJpaTest
////@WebMvcTest(EmployeeRestController.class)
////@AutoConfigureMockMvc
////@Transactional
////@TransactionConfiguration(defaultRollback = true)
////@EnableJpaRepositories(basePackageClasses = UsersRepository.class)
////@EntityScan(basePackageClasses = Users.class)
////@TestPropertySource("classpath:sql/data.sql")
////@JdbcTest
////@Sql({"sql/schema.sql", "sql/data.sql"}) // java.lang.NoSuchFieldError: DEFAULT_COMMENT_PREFIXES
//public class UsersRepositoryJUnit4MockitoTest {
//	
////	@Configuration
////	@EnableJpaRepositories(basePackages = "my.maven.project.repository")
////	static class TestConfiguration {
////
////	    @Bean
////	    public EntityManagerFactory entityManagerFactory() {
////	        return mock(EntityManagerFactory.class);
////	    }
////
////	    @Bean
////	    public EntityManager entityManager() {
////	        EntityManager entityManagerMock = mock(EntityManager.class);
////	        //when(entityManagerMock.getMetamodel()).thenReturn(mock(Metamodel.class));
////	        when(entityManagerMock.getMetamodel()).thenReturn(mock(MetamodelImpl.class));
////	        return entityManagerMock;
////	    }
////
////	    @Bean
////	    public PlatformTransactionManager transactionManager() {
////	        return mock(JpaTransactionManager.class);
////	    }
////
////	}
//    
//	private Long DETAILS_ID = null;
//	private Long GRANT_ID = null;
//	private Long ROLE_ID = null;
//	private Long GROUP_ID = null;
//	private Long USER_ID = null;
//	private String USER_PASSWORD = "password";
//	private String USER_USERNAME = "username";
//	private String DETAILS_PHONE_NUMBER = "phoneNumber";
//	private String DETAILS_EMAIL = "qwerty@asdfgh.com";
//	private String DETAILS_ADDRESS = "address";
//	private String DETAILS_CF = "cf";
//	private String DETAILS_SESSO = "M";
//	private int    DETAILS_ETA = 45;
//	private String DETAILS_DATA_NASCITA = "25/01/2000";
//	private String DETAILS_SURNAME = "surname";
//	private String DETAILS_NAME = "name";
//
////	@Autowired
////	@Mock 
////	@Spy
////	@InjectMocks // MockitoException: Cannot instantiate @InjectMocks field named 'usersRepository'! Cause: the type 'UsersRepository' is an interface
//    private UsersRepository usersRepository;
//    
//    private Logger logger;
//	
//	@Before
//    public void setUp() throws Exception {
//
////         MockitoAnnotations.initMocks(this); // DEPRECATO
//         
//         usersRepository = mock(UsersRepository.class); // ALTERNATIVA A @Mock 
////         usersService.setUsersRepository( usersRepository );
//         
//         logger = mock(Logger.class);
//         
//    }
//	
//	@Test
//	public void countUsersTest(){
//	
//		when( usersRepository.count() ).thenReturn(123L);
//		
//		long userCount = usersRepository.count();
//
//	    assertEquals(123L, userCount);
//	    verify(usersRepository).count();
//	    
////	    usersRepository.findById( 123L );
//	    usersRepository.findByUsername( USER_USERNAME );
//        
//	}
//	
//    @Test
//    public void existUserByIdTest() {
//    	
//    	USER_ID = 1L;
//
//        when( usersRepository.existsById( /*USER_ID*/USER_USERNAME ) ).thenReturn( true );
//        
//        Boolean exist = usersRepository.existsById( /*USER_ID*/USER_USERNAME );
//        
//        verify(usersRepository, Mockito.times(1)).existsById( /*USER_ID*/USER_USERNAME );//(anyString());
//		
//		assertTrue( exist ); 
//		assertEquals(true, exist);
//		
//    }
//
//    @Test
//    public void findUserByIdTest() {
//    	
//    	USER_ID = 1L;
//        
//    	Users user = buildUser();
//    	
//    	when( usersRepository.findById( /*USER_ID*/USER_USERNAME ) ).thenReturn( Optional.of(user) );
//        
//    	Optional<Users> result = usersRepository.findById( /*USER_ID*/USER_USERNAME );
//        
//        assertEquals( result.get().getUsername(), USER_USERNAME );
//        assertSame( user, result.get() );
//        assertNotNull( result.get() );
//        
//    }
//    
//	@Test
//	public void findUserByIdNotPresentInDb() {
//		
//		USER_ID = -1L;
//		
//		when( usersRepository.findById( /*USER_ID*/USER_USERNAME ) ).thenReturn( null );
//	
//		Optional<Users> result = usersRepository.findById( /*USER_ID*/USER_USERNAME );
//		
//		verify(usersRepository).findById( /*USER_ID*/USER_USERNAME );
//		
//		assertEquals(null, result);
//		assertNull( result );
//		
//	}
//		
//    @Test
//    public void findAllUsersTest() {
//    	
//    	List<Users> usersList = new ArrayList<Users>();
//    	
//    	Users user = buildUser();
//    	
//    	usersList.add(user);
//    	
//    	when( usersRepository.findAll() ).thenReturn( usersList );
//		
//    	Iterable<Users> actual = usersRepository.findAll();
//    	
//		verify( usersRepository ).findAll();
//		
//    	assertEquals(usersList, actual);
//        
//    }
//    
//    @Test
//    public void createUserOKTest() {
//    	
//		doAnswer(new Answer<Void>() {
//			public Void answer(InvocationOnMock invocation) {
//				Users customer = invocation.getArgument(0);
//				customer.setUsername(USER_USERNAME);
//				return null;
//			}
//		}).when(usersRepository).save( any( Users.class ) );
//    	
//    	Users user = buildUser();
//    	
//		/* Users userNew = */usersRepository.save(user);
//		
//		logger.info("Saved customer with id {}", USER_USERNAME /*123L*/);
//		
//        verify(usersRepository).save( any( Users.class ) );
//        verify(logger).info("Saved customer with id {}", USER_USERNAME /*123L*/);
//		
//		assertEquals(user.getUsername(), USER_USERNAME/*(Long) 123L*/);
//    	
//    }
//    
//    @Test//(expected = ConstraintViolationException.class)
//    public void createUserInvalidSessoTest() throws ConstraintViolationException {
//    	
//    	DETAILS_SESSO = "sesso";
//		
//		doThrow(ConstraintViolationException.class).when( usersRepository ).save( any( Users.class ) );
//    	
//    	Users user = buildUser();
//
////      assertThrows(expectedThrowable, runnable)
//    	assertThrows(ConstraintViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
////    	assertThrows(DataIntegrityViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
////    	assertThrows(PersistenceException.class, () -> {
//    		usersRepository.save(user);
//    	});
//    	
//    }
//    
////  //works (as expected? not sure)
////  @Test(expected = Exception.class)
////  public void testRemoveSomethingThrowsException() throws Exception {
////      doThrow(Exception.class).when(myCrudRepository).delete(anyLong());
////      myService.removeSomething(0l, USERID);
////  }
//    
////	@Test(expected = IllegalArgumentException.class)
////	public void missingInformation() {
//////		customerDao.saveCustomer("Suzan", null);
////		entityManager.persist( null );
////	}
//    
//	@Test
//	public void persist() /* throws DaoStoreException */ {		
//		
//		Users user = buildUser();
//		
////		org.mockito.exceptions.base.MockitoException: Only void methods can doNothing()!
////		doNothing().when(usersRepository).save( any( Users.class ) );
//		doAnswer(new Answer<Void>() {
//			public Void answer(InvocationOnMock invocation) {
//				Users customer = invocation.getArgument(0);
//				customer.setUsername(USER_USERNAME); //setId(123L);
//				return null;
//			}
//		}).when(usersRepository).save( any( Users.class ) );
//		
//		/* Users actual = */usersRepository.save(user);
//		
//		verify(usersRepository).save(user);	
//		
//		assertEquals(user.getUsername(), USER_USERNAME /*(Long) 123L*/);
//		
//	}
//	
//	@Test
//	public void persistDaoStoreException(){		
//		
//		Users user = buildUser();
//		
//		IllegalStateException illegalStateException = new IllegalStateException("");
//				
//		doThrow(illegalStateException).when( usersRepository ).save( user );
//		
//		try{
//			usersRepository.save(user);
//			fail("Should have thrown an EntityExistsException");
//		}catch (Exception e) {
//			assertSame(illegalStateException, e/* .getCause() */);
//		}
//		
//		verify( usersRepository ).save( user );	
//		
//	}
//    
//    @Test
//    public void updateUserTest() {
//    	
//    	DETAILS_ID = 1L;
//    	GRANT_ID = 1L;
//    	ROLE_ID = 1L;
//    	GROUP_ID = 1L;
//    	USER_ID = 1L;
//    	
//    	DETAILS_ADDRESS = "New Address";
//    	
//		doAnswer(new Answer<Void>() {
//			public Void answer(InvocationOnMock invocation) {
//				Users customer = invocation.getArgument(0);
//				customer.setUsername(USER_USERNAME); // setId(123L);
//				return null;
//			}
//		}).when(usersRepository).save( any( Users.class ) );
//    	
//    	Users user = buildUser();
//    	
//		/* Users userNew = */usersRepository.save(user);
//		
//        verify(usersRepository).save( any( Users.class ) );
//		
//		assertEquals(user.getUsername(), USER_USERNAME /*(Long) 123L*/);
////		verify(logger).info("Saved customer with id {}", 123L);
//    	
////    	assertEquals(userNew, user);
//    	assertEquals(user.getEmail(), DETAILS_EMAIL);
//    	assertNotNull(user);
////    	assertSame(userNew, user);
//    	
//    }
//    
//    @Test
//    public void deleteUserTest() {
//    	
//    	DETAILS_ID = 1L;
//    	GRANT_ID = 1L;
//    	ROLE_ID = 1L;
//    	GROUP_ID = 1L;
//    	USER_ID = 1L;
//    	
//    	Users user = buildUser();
//    	
//		doNothing().when( usersRepository ).delete( user );
//		
//		usersRepository.delete( user );
//		
//		verify(usersRepository).delete( user );
//    	
//    }
//    
//    @Test
//    public void deleteUserByIdTest() {
//    	
//    	USER_ID = 1L;
//    	
//		doNothing().when( usersRepository ).deleteById( USER_USERNAME /*USER_ID*/ );
//		
//		usersRepository.deleteById( USER_USERNAME /*USER_ID*/ );
//		
//		verify(usersRepository).deleteById( USER_USERNAME /*USER_ID*/ );
//    	
//    }
//    
//	@Test
//	public void deleteUserExceptionTest(){
//		
//    	DETAILS_ID = 1L;
//    	GRANT_ID = 1L;
//    	ROLE_ID = 1L;
//    	GROUP_ID = 1L;
//    	USER_ID = 1L;
//    	
//    	Users user = buildUser();
//    	
//		IllegalStateException illegalStateException = new IllegalStateException("");
//				
//		doThrow(illegalStateException).when( usersRepository ).delete( user );
//
//		try{
//			usersRepository.delete(user);
//			fail("Should have thrown an EntityExistsException");
//		}catch (Exception e) {
//			assertSame(illegalStateException, e/* .getCause() */);
//		}
//		
//		verify(usersRepository).delete(user);
//		
//	}
//    
////    private Users buildUser() {
////    	
////    	Date dataNascita = null;
////		try {
////			dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
////		} catch (ParseException e) {
////			System.out.println(e);
////		}
////    	
////    	Details details = Details.builder()
////					   			 .id(DETAILS_ID)
////					   			 .name(DETAILS_NAME)
////					   			 .surname(DETAILS_SURNAME)
////					   			 .dataNascita(dataNascita)
////					   			 .eta(DETAILS_ETA)
////					   			 .sesso(DETAILS_SESSO) // org.springframework.dao.DataIntegrityViolationException
////					   			 .cf(DETAILS_CF)
////								 .address(DETAILS_ADDRESS)
////								 .email(DETAILS_EMAIL)
////								 .phoneNumber(DETAILS_PHONE_NUMBER)
////							  .build();
////    	
////    	Grants grant = Grants.builder()
////				  .id(GRANT_ID)
////				  .code("code")
////				  .description("description")
////				  .enabled(true)
////		     .build();
////
////		List<Grants> grants = new ArrayList<Grants>();
////		
////		grants.add(grant);
////    	
////    	Roles role = Roles.builder()
////						  .id(ROLE_ID)
////						  .code("code")
////						  .description("description")
////						  .enable(true)
////						  .grantList(grants)
////				     .build();
////    	
////    	List<Roles> roles = new ArrayList<Roles>();
////    	
////    	roles.add(role);
////    	
////    	Groups group = Groups.builder()
////    						 .id(GROUP_ID)
////    						 .code("code")
////    						 .description("description")
////    						 .enable(true)
////    						 .roleList(roles)
////    				   .build();
////    	
////    	List<Groups> groups = new ArrayList<Groups>();
////    	
////    	groups.add(group);
////    	
////    	Users user = Users.builder()
////    					  .id(USER_ID)
////    					  .username(USER_USERNAME)
////    					  .password(USER_PASSWORD)
////    					  .enable(true)
////    					  .details(details)
////    					  .groupList(groups)
////    				 .build();
////    	
////    	return user;
////    	
////    }
//	
//    private Users buildUser() {
//
//    	Users user = new Users();
//    	user.setUsername(USER_USERNAME);
//    	user.setPassword(USER_PASSWORD);
//    	user.setEnabled(true);
//    	user.setEmail(DETAILS_EMAIL);
//    	user.setAuthorities(null);
//
//    	return user;
//
//    }
//
//}
