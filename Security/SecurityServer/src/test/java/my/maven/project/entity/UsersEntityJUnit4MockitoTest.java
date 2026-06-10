//package my.maven.project.entity;
//
//import static org.junit.Assert.assertEquals;
////import static org.junit.Assert.assertNotNull;
//import static org.junit.Assert.assertNull;
//import static org.junit.Assert.assertSame;
////import static org.junit.Assert.assertThat;
//import static org.junit.Assert.assertThrows;
//import static org.junit.Assert.fail;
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
//
//import javax.persistence.EntityManager;
//import javax.persistence.Query;
////import javax.validation.ConstraintViolationException;
//
//import org.hibernate.exception.ConstraintViolationException;
//
//import org.junit.After;
//import org.junit.Before;
////import org.junit.Ignore;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.mockito.Mock;
////import org.mockito.Mockito;
//import org.mockito.invocation.InvocationOnMock;
//import org.mockito.junit.MockitoJUnitRunner;
//import org.mockito.stubbing.Answer;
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
//public class UsersEntityJUnit4MockitoTest {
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
////    @PersistenceContext //(unitName = "VMS", type = PersistenceContextType.TRANSACTION)
//    @Mock 
////    @InjectMocks // MockitoException: Cannot instantiate @InjectMocks field named 'entityManager'! Cause: the type 'EntityManager' is an interface
//    private EntityManager entityManager;
//    
////	private EntityTransaction transaction;
//	
//	private Query query;
//    
////    private Logger logger;
//    
//	@Before
//	public void setup(){
//		
//        // set up test data within the transaction
////    	assertThat(dataSource).isNotNull();
////        assertThat(entityManager).isNotNull();
//	
////		entityManager = mock(EntityManager.class); // ALTERNATIVA A @Mock
//		
////		transaction = mock(EntityTransaction.class);
//		
//		query = mock(Query.class);
//		
////		logger = mock(Logger.class);
////		customerDao.setLogger(logger);
//		
////		ReflectionTestUtils.setField(myService, "myCrudRepository", myCrudRepository);
//		
//	}
//    
////	@Test
////	public void happyPathScenario(){
////		
////		USER_ID = 1L;
////		
////		Users user = buildUser();
////	
//////		entityManager = mock(EntityManager.class);
////		when( entityManager.find( Users.class, 1L ) ).thenReturn( user );
////		when( usersRepository.count() ).thenReturn(123L);
////		
////		long userCount = usersRepository.count();
////
////	    assertEquals(123L, userCount);
////	    verify(usersRepository).count();
////
////        Users result = entityManager.find(Users.class, (long) 1);
////        
////        assertEquals(result.getId(), new Long(1L));
////        
////	}
//
//    @Test //(expected = GenericJDBCException.class)
////    @Ignore
////    @Priority(10)
//    public void findUserByIdTest() {
//    	
//    	USER_ID = 1L;
//        
//    	Users user = buildUser();
//    	
//    	when( entityManager.find( Users.class, user.getUsername() ) ).thenReturn( user );
////    	when( entityManager.find( Users.class, user.getId() ) ).thenReturn( user );
////      when(entityManager.createNamedQuery("getStudent")).thenReturn(query);
////      when(query.getSingleResult()).thenReturn(student);
////    	when(mockRepository.findById(1L)).thenReturn(Optional.of(book));
//        
//        Users result = entityManager.find( Users.class, user.getUsername() );
//        
//        assertEquals(result.getUsername(), user.getUsername());
//        assertSame(user, result);
//        
//    }
//    
//	@Test
//	public void findUserByIdNotPresentInDb() {
//		
//		Long id = -1L;
//		
//		when( entityManager.find( Users.class, id ) ).thenReturn( null );
//	
//		Users result = entityManager.find( Users.class, id);
//		
//		verify(entityManager).find(Users.class, id);
//		
//		assertEquals(null, result);
//		assertNull( result );
////      assertThat( result ).isNull(); // .isNotNull();
//		
//	}
//		
//    @Test
////    @Ignore
//    public void findAllUsersTest() {
//    	
//    	USER_ID = 1L;
//    	
//    	String queryString = "SELECT U FROM " + Users.class.getName() + " U"; // "SELECT * FROM USERS"
//    	
//    	List<Users> usersList = new ArrayList<Users>();
//    	
//    	Users user = buildUser();
//    	
//    	usersList.add(user);
//    	
//    	when(query.getResultList()).thenReturn( usersList );
////    	when( entityManager.find( Users.class, 1L ) ).thenReturn( user );
////      when(entityManager.createNamedQuery("getStudent")).thenReturn(query);
//    	when(entityManager.createNativeQuery( queryString )).thenReturn( query );
////      when(query.getSingleResult()).thenReturn(student);
////    	when(mockRepository.findById(1L)).thenReturn(Optional.of(book));
//    	
////		TypedQuery<List> query = entityManager.createQuery("SELECT U FROM USERS U", List.class); // USERS IS NOT MAPPED
////    	TypedQuery<List> query = entityManager.createQuery("SELECT * FROM USERS", List.class); // * TOKEN ERRATO
//    	Query query = entityManager.createNativeQuery( queryString ); // OK TORNA UN ECCESSIVO NUMERO DI RISULTATI
////    	Query query = entityManager.createNamedQuery("SELECT U FROM USERS U", List.class); // NOK java.lang.IllegalArgumentException: No query defined for that name [SELECT U FROM USERS U]
////    	Query query = entityManager.createQuery("SELECT U FROM USERS U", List.class); // NOK QuerySyntaxException: USERS is not mapped [SELECT U F 
//		
//    	@SuppressWarnings("unchecked")
//		List<Users> actual = query.getResultList();
//    	
////    	Wanted but not invoked:
////    		query.getResultList();
////    		-> at my.maven.project.entity.UsersEntityJUnit4MockitoTest.findAllUsersTest(UsersEntityJUnit4MockitoTest.java:214)
////    		Actually, there were zero interactions with this mock.
//		verify(query).getResultList();
//		
////		Wanted but not invoked:
////			entityManager.createQuery(
////			    "SELECT U FROM my.maven.project.entity.Users U"
////			);
////			-> at my.maven.project.entity.UsersEntityJUnit4MockitoTest.findAllUsersTest(UsersEntityJUnit4MockitoTest.java:221)
////
////			However, there was exactly 1 interaction with this mock:
////			entityManager.createNativeQuery(
////			    "SELECT U FROM my.maven.project.entity.Users U"
////			);
////			-> at my.maven.project.entity.UsersEntityJUnit4MockitoTest.findAllUsersTest(UsersEntityJUnit4MockitoTest.java:210)
//		verify(entityManager).createNativeQuery(queryString);
//		
//    	assertEquals(query.getResultList().size(), 1);
//    	assertEquals(usersList, actual);
//
//    }
//    
//    // ON TRANSACTION IN PROGRESS
//    @Test
////  @Ignore
////    @Transactional // NOK NO TRANSACTION IN PROGRESS
// // overrides the class-level defaultRollback setting
////    @Rollback(true)
//    public void createUserOKTest() {
//    	
//		doAnswer(new Answer<Void>() {
//			public Void answer(InvocationOnMock invocation) {
//				Users customer = invocation.getArgument(0);
//				customer.setUsername(DETAILS_NAME);
//				return null;
//			}
//		}).when(entityManager).persist(any(Users.class));
//    	
//    	Users user = buildUser();
//    	
////    	when( entityManager.persist( any( Users.class ) ) ).thenReturn( new Users() );
//    	
//		/* Users userNew = */entityManager.persist(user);
//		entityManager.flush();
//		
//		verify( entityManager ).persist( user );
////		verify(logger).info("Saved customer with id {}", 123L);
//		
//		assertEquals(user.getUsername(), DETAILS_NAME);
//    	
////    	assertEquals(userNew, user);
////    	assertEquals(userNew.getUsername(), user.getUsername());
////    	assertNotNull(userNew);
////    	assertSame(userNew, user);
//    	
////    	Users result = entityManager.find(Users.class, (long) 123);
//    	
////    	assertEquals(result.get(), user); // NON HA RISOLTO I GRUPPI, LazyInitializationException: NO SESSION
////    	assertEquals(result.getUsername(), user.getUsername());
////    	assertNotNull(result);
////    	assertSame(result.get(), user);
//    	
//
////    	when(dao.save(customer)).thenReturn(true);
////    	OngoingStubbing<Users> stub = when( usersRepository.save(user) );
////    	when( usersRepository.save( any( Users.class ) ) ).thenReturn( new Users() );
////    	when( usersRepository.save(any(Users.class)) ).thenThrow(RuntimeException.class);
////    	when( usersRepository.save( user ) ).thenReturn( new Users() );
////    	when( usersRepository.save( user ) ).thenThrow(RuntimeException.class);
//    	
////		when(userRepository.saveCustomer(anyString(), 
////						anyString())).thenAnswer(new Answer<Customer>() {
////			public Customer answer(InvocationOnMock invocation) throws Throwable {
////				String firstName = invocation.getArgument(0);
////				String lastName = invocation.getArgument(1);
////				Customer newCustomer = new Customer(firstName, lastName);
////				newCustomer.setFullName(firstName+" "+lastName);
////				newCustomer.setSince(LocalDate.now());
////				return newCustomer;
////			}
////		});
//
////        verify(usersRepository).save( any( Users.class ) );
//
////        verify(usersRepository, times(1)).existsById( 1L );//(anyString());
//
////        verify(usersRepository, never()).delete( any( Users.class ) );
//        
////        when( entityManager.merge( any( Users.class ) ) ).thenReturn( new Users() );
////        when( entityManager.merge( result ) ).thenReturn( new Users() );
//        
////        verify(entityManager).persist( any( Users.class ) );
//    	
//    }
//    
//	@Test
//	public void persist() /* throws DaoStoreException */ {		
//		
//		Users user = buildUser();
//		
////    	org.mockito.exceptions.misusing.UnnecessaryStubbingException: 
////		Unnecessary stubbings detected in test class: UsersEntityJUnit4MockitoTest
////		Clean & maintainable test code requires zero unnecessary code.
////		when(entityManager.getTransaction()).thenReturn(transaction);
//		doNothing().when(entityManager).persist( user );
//		
////		EmploymentDaoJpa daoJpa = new EmploymentDaoJpa();
////		daoJpa.setEntityManager(entityManager);
////		Employment actual = daoJpa.persist(employment);
//		
//		entityManager.persist(user);
//		
////		assertSame(user, actual);		
//		verify(entityManager).persist(user);		
//	}
//	
//	@Test
//	public void persistDaoStoreException(){		
//		
//		Users user = buildUser();
//		
//		IllegalStateException illegalStateException = new IllegalStateException("");
//				
////    	org.mockito.exceptions.misusing.UnnecessaryStubbingException: 
////		Unnecessary stubbings detected in test class: UsersEntityJUnit4MockitoTest
////		Clean & maintainable test code requires zero unnecessary code.
////		when(entityManager.getTransaction()).thenReturn(transaction);
//		doThrow(illegalStateException).when(entityManager).persist( user );
//		
////		EmploymentDaoJpa daoJpa = new EmploymentDaoJpa();
////		daoJpa.setEntityManager(entityManager);
//		try{
//			//Test
////			daoJpa.persist(employment);
//			entityManager.persist(user);
//			fail("Should have thrown an EntityExistsException");
//		}catch (Exception e) {
//			assertSame(illegalStateException, e/* .getCause() */);
//		}		
//		verify(entityManager).persist( user );		
//	}
//    
////	@Test
////	public void happyPath() {
////		doAnswer(new Answer<Void>() {
////			public Void answer(InvocationOnMock invocation) {
////				Users customer = invocation.getArgument(0);
////				customer.setId(123L);
////				return null;
////			}
////		}).when(entityManager).persist(any(Users.class));
////
//////		customerDao.saveCustomer("Suzan", "Ivanova");
////		Users user = buildUser();
////		entityManager.persist( user );
////
//////		Wanted but not invoked:
//////		logger.info(
//////		    "Saved customer with id {}",
//////		    123L
//////		);
//////		-> at my.maven.project.entity.UsersEntityJUnit4MockitoTest2.happyPath(UsersEntityJUnit4MockitoTest2.java:162)
//////		Actually, there were zero interactions with this mock.
//////		verify(logger).info("Saved customer with id {}", 123L);
////	}
//
////	@Test(expected = IllegalArgumentException.class)
////	public void missingInformation() {
//////		customerDao.saveCustomer("Suzan", null);
////		entityManager.persist( null );
////	}
//    
//    @Test
////    @Ignore
//    public void createUserInvalidSessoTest() {
//    	
//    	DETAILS_SESSO = "sesso";
//    	
////		doAnswer(new Answer<Void>() {
////			public Void answer(InvocationOnMock invocation) {
////				Users customer = invocation.getArgument(0);
////				customer.setId(123L);
////				return null;
////			}
////		}).when(entityManager).persist(any(Users.class));
//    	
//    	doThrow(ConstraintViolationException.class).when( entityManager ).persist( any( Users.class ) );
//    	
//    	Users user = buildUser();
//
////      assertThrows(expectedThrowable, runnable)
//    	assertThrows(ConstraintViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
////    	assertThrows(DataIntegrityViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
////    	assertThrows(PersistenceException.class, () -> {
//    		entityManager.persist(user);
//	        entityManager.flush();
//    	});
//    	
//    }
//    
//    @Test
////    @Ignore
//    public void updateUserTest() {
//    	
////    	DETAILS_ID = 1L;
////    	GRANT_ID = 1L;
////    	ROLE_ID = 1L;
////    	GROUP_ID = 1L;
////    	USER_ID = 1L;
////    	
////    	DETAILS_ADDRESS = "New Address";
//    	
//		doAnswer(new Answer<Void>() {
//			public Void answer(InvocationOnMock invocation) {
//				Users customer = invocation.getArgument(0);
//				customer.setUsername(DETAILS_NAME);
//				return null;
//			}
//		}).when(entityManager).merge(any(Users.class));
//    	
//    	Users user = buildUser();
//    	
//		/* Users userNew = */entityManager.merge(user);
//		entityManager.flush();
//		
//		verify( entityManager ).merge( user );
////		verify(logger).info("Saved customer with id {}", 123L);
//		
//		assertEquals(user.getUsername(), DETAILS_NAME);
//    	
////    	assertEquals(userNew, user);
////    	assertEquals(userNew.getDetails().getAddress(), DETAILS_ADDRESS);
////    	assertNotNull(userNew);
////    	assertSame(userNew, user);
//    	
////    	Optional<Users> result = usersRepository.findById( userNew.getId() );
////		Users result = entityManager.find(Users.class, (long) 1);
//		
////		Users result = entityManager.merge(user);
//    	
////    	assertEquals(result.get(), user); // NON HA RISOLTO I GRUPPI, LazyInitializationException: NO SESSION
////    	assertEquals(result.getDetails().getAddress(), DETAILS_ADDRESS);
////    	assertNotNull(result);
////    	assertSame(result.get(), user);
//    	
//    }
//    
////    //works (as expected? not sure)
////    @Test(expected = Exception.class)
////    public void testRemoveSomethingThrowsException() throws Exception {
////        doThrow(Exception.class).when(myCrudRepository).delete(anyLong());
////        myService.removeSomething(0l, USERID);
////    }
//    
//    @Test
////    @Ignore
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
////    	Users result = entityManager.merge(user);
//    	
////    	when( entityManager.find( Users.class, 1L )).thenReturn( user );
//    	
////    	usersRepository.delete(user);
////    	entityManager.remove(user);
//    	
////    	verify(entityManager, times(1)).remove(1L);
//    	
////    	Argument(s) are different! Wanted:
////    		entityManager.remove(
////    		    1L
////    		);
////    		-> at my.maven.project.entity.UsersEntityJUnit4MockitoTest.deleteUserTest(UsersEntityJUnit4MockitoTest.java:396)
////    		Actual invocations have different arguments:
////    		entityManager.remove(
////    		    Users(id=1, username=username, password=password, enable=true, details=Details(id=1, name=name, surname=surname, dataNascita=Tue Jan 25 00:00:00 CET 2000, eta=45, sesso=M, cf=cf, address=address, phoneNumber=phoneNumber, email=qwerty@asdfgh.com), groupList=[Groups(id=1, code=code, description=description, enable=true, userList=null, roleList=[Roles(id=1, code=code, description=description, enable=true, groupList=null, grantList=[Grants(id=1, code=code, description=description, enabled=true, roleList=null)])])])
////    		);
////    		-> at my.maven.project.entity.UsersEntityJUnit4MockitoTest.deleteUserTest(UsersEntityJUnit4MockitoTest.java:394
//    	
//    	
////	Employment employment = createEmployment(1, "test user");
//		
////    	org.mockito.exceptions.misusing.UnnecessaryStubbingException: 
////    		Unnecessary stubbings detected in test class: UsersEntityJUnit4MockitoTest
////    		Clean & maintainable test code requires zero unnecessary code.
////		when(entityManager.getTransaction()).thenReturn(transaction);
//		
//		doNothing().when(entityManager).remove(user);
//		
////		EmploymentDaoJpa daoJpa = new EmploymentDaoJpa();
////		daoJpa.setEntityManager(entityManager);
////		daoJpa.remove(employment);
//		entityManager.remove(user);
//		
//		verify(entityManager).remove(user);
//		
//    	
////    	Optional<Users> result = usersRepository.findById((long) 1);
////    	Users result2 = entityManager.find(Users.class, (long) 1);
//    	
////    	assertNull(result2);
////    	assertThrows(NoSuchElementException.class, () -> { 
////    		result;
////    	});
//    	
////    	when(myCrudRepository.findOne(0L)).thenReturn(new TableEntry());
////
////        myService.removeTableEntry(0l, USERID);
////
////        verify(myCrudRepository, times(1)).delete(0L);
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
////    	org.mockito.exceptions.misusing.UnnecessaryStubbingException: 
////		Unnecessary stubbings detected in test class: UsersEntityJUnit4MockitoTest
////		Clean & maintainable test code requires zero unnecessary code.
////		when(entityManager.getTransaction()).thenReturn(transaction);
//		
//		doThrow(illegalStateException).when(entityManager).remove(user);
//
//		try{
//			entityManager.remove(user);
//			fail("Should have thrown an EntityExistsException");
//		}catch (Exception e) {
//			assertSame(illegalStateException, e/* .getCause() */);
//		}		
//		verify(entityManager).remove(user);		
//	}
//    
//    // NON C'E' IL removeById
//    // COLLIDE CON IL DELETE PRECEDENTE
////    @Test
////    @Ignore
////      @Order(6)
////    public void deleteUserByIdTest() {
////    	
////    	usersRepository.deleteById((long) 1);
////    	
////    	Optional<Users> result = usersRepository.findById((long) 1);
////    	
////    	assertThrows(NoSuchElementException.class, () -> { 
////    		result.get();
////    	});
////    	
////    }
//    
//	// SPRING BOOT @RunWith(SpringRunner.class)
////  @MockBean
////  UserRepository mockRepository;
////  
////  @Autowired
////  ApplicationContext context;
////  
////  @Test
////  public void givenCountMethodMocked_WhenCountInvoked_ThenMockValueReturned() {
////      Mockito.when(mockRepository.count()).thenReturn(123L);
////
////      UserRepository userRepoFromContext = context.getBean(UserRepository.class);
////      long userCount = userRepoFromContext.count();
////
////      Assert.assertEquals(123L, userCount);
////      Mockito.verify(mockRepository).count();
////  }
//    
//    @After
//    public void tearDownWithinTransaction() {
//        // execute "tear down" logic within the transaction
//    }
//
////    @AfterTransaction
////    public void verifyFinalDatabaseState() {
////        // logic to verify the final state after transaction has rolled back
////    }
//    
////    private Users buildUser() {
////		
//////        /***** PROVA CON SYSDATE *****/
//////		Date dataScassettamento = null;
//////		dataScassettamento = new Date();
//////		dataScassettamento = new Date(System.currentTimeMillis() );
//////		dataScassettamento = Calendar.getInstance().getTime();
//////		dataScassettamento = Calendar.getInstance(TimeZone.getTimeZone("Europe/Rome")).getTime();
////    	
////    	Date dataNascita = null;
////		try {
//////			dataNascita = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").parse("27/01/2020 17:56:01");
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
// // * mvn clean test -P\!h2db -Ph2srv -Dtest=myorg.relex.One2ManyBiTest#testOneToManyBiFK
//    
////  Borrower borrower = new Borrower();
////  borrower.setName("fred");
////
////  em.persist(borrower);
////
////  em.flush();
////
////
////  log.debug("persisting loan");
////
////  Loan loan = new Loan(borrower);
////  borrower.getLoans().add(loan);
////
////  em.persist(borrower); //cascade.PERSIST
////
////  em.flush();
////  
////  log.debug("getting new instances from parent side");
////
////  em.detach(borrower);
////
////  Borrower borrower2 = em.find(Borrower.class, borrower.getId());
////
////  log.debug("checking parent");
////
////  assertNotNull("borrower not found", borrower2);
////
////  log.debug("checking parent collection");
////
////  assertEquals("no loans found", 1, borrower2.getLoans().size());
////
////  log.debug("checking child");
////
////  assertEquals("unexpected child id", loan.getId(), borrower2.getLoans().get(0).getId());
////  
////  log.debug("adding new child");
////
////  Loan loanB = new Loan(borrower2);
////
////  borrower2.getLoans().add(loanB);
////
////  em.persist(borrower2);
////
////  em.flush();
////  
////  log.debug("getting new instances from child side");
////
////  em.detach(borrower2);
////
////  Loan loan2 = em.find(Loan.class, loan.getId());
////
////  log.debug("checking child");
////
////  assertNotNull("child not found", loan2);
////
////  assertNotNull("parent not found", loan2.getBorrower());
////
////  log.debug("checking parent");
////
////  assertEquals("unexpected number of children", 2, loan2.getBorrower().getLoans().size());
////  
////  log.debug("orphaning one of the children");
////
////  int startCount = em.createQuery("select count(l) from Loan l", Number.class).getSingleResult().intValue();
////
////  Borrower borrower3 = loan2.getBorrower();
////
////  borrower3.getLoans().remove(loan2);
////
////  em.flush();
////
////  assertEquals("orphaned child not deleted", startCount-1,
////
////          em.createQuery("select count(l) from Loan l", Number.class).getSingleResult().intValue());
////  
////  log.debug("deleting parent");
////
////  em.remove(borrower3);
////
////  em.flush();
////
////  assertEquals("orphaned child not deleted", startCount-2,
////
////          em.createQuery("select count(l) from Loan l", Number.class).getSingleResult().intValue());
//
//    
////	private Date convertDate(String dateStr) {
////		Date date = null;
////		try {
////			date = new SimpleDateFormat(/*"dd/MM/yyyy HH:mm:ss"*/"yyyy-MM-dd").parse(dateStr);
////		} catch (ParseException e) {
////			System.out.println(e);
////		}
////		return date;
////	}
////	
////	private void checkAssert(int resultSize, int expectedSize) {
//////		try {
////			assertEquals(resultSize, expectedSize);
//////		} catch (Throwable e) {
//////			System.err.println(e);
//////		}
////	}
////	
////    private String convertDateWithoutHHMMSS(Date data) {
////    	Calendar calendar = Calendar.getInstance();
////    	calendar.setTime(data);
////    	calendar.set(getAnno(data), getMese(data), getGiorno(data), 0, 0, 0);
////    	Date date = calendar.getTime();
////    	
////    	String dateStr = new SimpleDateFormat("dd/MM/yyyy").format(date);
////    	
////        return dateStr;
////    }
////    
////    public int getGiorno(Date data) {
////    	return getDateField(data, Calendar.DAY_OF_MONTH); // 5
////    }
////
////    public int getMese(Date data) {
////    	return getDateField(data, Calendar.MONTH); // 2
////    }
////
////    public int getAnno(Date data) {
////    	return getDateField(data, Calendar.YEAR); // 1
////    }
////
////    private int getDateField(Date data, int CALENDAR_FIELD) {
////    	GregorianCalendar cal = new GregorianCalendar();
////    	cal.setTime(data);
////    	return cal.get(CALENDAR_FIELD);
////    }
//
//}
