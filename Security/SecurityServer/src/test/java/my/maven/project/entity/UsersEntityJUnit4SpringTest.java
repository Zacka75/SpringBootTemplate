//package my.maven.project.entity;
//
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertNotNull;
//import static org.junit.Assert.assertNull;
//import static org.junit.Assert.assertThrows;
//
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.util.Calendar;
//import java.util.Date;
//import java.util.GregorianCalendar;
//
//import javax.persistence.EntityManager;
//import javax.persistence.PersistenceContext;
//import javax.persistence.Query;
////import javax.validation.ConstraintViolationException;
//
//import org.hibernate.exception.ConstraintViolationException;
//
//import org.junit.After;
//import org.junit.Before;
//import org.junit.Test;
//import org.junit.runner.RunWith;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.dao.DataIntegrityViolationException;
//import org.springframework.test.annotation.Rollback;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.context.ContextConfiguration;
////import org.springframework.test.context.junit4.AbstractTransactionalJUnit4SpringContextTests;
//import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
//import org.springframework.test.context.transaction.AfterTransaction;
//import org.springframework.test.context.transaction.BeforeTransaction;
//import org.springframework.test.context.web.WebAppConfiguration;
//import org.springframework.transaction.annotation.Transactional;
////import javax.transaction.Transactional;
//
//import my.maven.project.config.DatasourceConfig;
//import my.maven.project.config.PersistenceConfig;
//
///**
// * https://reflectoring.io/spring-boot-data-jpa-test/
// * 
// * https://www.xspdf.com/resolution/53061043.html
// * 
// */
//@RunWith(SpringJUnit4ClassRunner.class)
//@ContextConfiguration(classes = { PersistenceConfig.class, DatasourceConfig.class })
//@WebAppConfiguration
//@ActiveProfiles("mysql")
////@DataJpaTest
////AbstractTransactionalJUnit4SpringContextTests
////@TransactionConfiguration(transactionManager="txMgr", defaultRollback=false)
//@Transactional // OK javax.persistence.TransactionRequiredException: No EntityManager with actual transaction available for current thread - cannot reliably process 'persist' call // NOK NO TRANSACTION IN PROGRESS
//public class UsersEntityJUnit4SpringTest /* extends AbstractTransactionalJUnit4SpringContextTests /* OK javax.persistence.TransactionRequiredException */ {
//    
//	private Long DETAILS_ID = null;
//	private Long GRANT_ID = null;
//	private Long ROLE_ID = null;
//	private Long GROUP_ID = null;
//	private Long USER_ID = null;
//	
//	private String USER_PASSWORD = "password";
//	private String USER_USERNAME = "username";
////	private String DETAILS_PHONE_NUMBER = "phoneNumber";
//	private String DETAILS_EMAIL = "qwerty@asdfgh.com";
//	private String DETAILS_ADDRESS = "address";
////	private String DETAILS_CF = "cf";
//	private String DETAILS_SESSO = "M";
////	private int    DETAILS_ETA = 45;
////	private String DETAILS_DATA_NASCITA = "25/01/2000";
////	private String DETAILS_SURNAME = "surname";
////	private String DETAILS_NAME = "name";
//
////    @Autowired
////    @Resource
////    private UsersRepository usersRepository;
//    
////    @Autowired
////    private ValidatingRepository repository;
//
////    @Autowired
//    @PersistenceContext//(unitName = "VMS", type = PersistenceContextType.TRANSACTION)
//    private EntityManager entityManager;
//    
//    @BeforeTransaction
//    public void verifyInitialDatabaseState() {
//        // logic to verify the initial state before a transaction is started
//    }
//
//    @Before
//    public void setUpTestDataWithinTransaction() {
//        // set up test data within the transaction
//    }
//
//    // NON CARICA I DATI DALLO SCRIPT data.sql, DA VEDERE PERCHé
//    @Test
////    @Test(expected = GenericJDBCException.class)
////    @Ignore
////    @Sql("sql/data.sql")
//    @Rollback(true)
//    public void findUserByIdTest() {
//    	
//    	Users user = buildUser();
//    	
//		/* Users userNew = */entityManager.persist(user);
//        
//        Users result = entityManager.find(Users.class, USER_USERNAME); //(long) 2);
//        
//        assertEquals(result.getUsername(), USER_USERNAME); //new Long(2L));
//
////        assertThat( result.get() ).isNotNull();
//        
//    }
//		
//    // NON CARICA I DATI DALLO SCRIPT data.sql, DA VEDERE PERCHé
//    @Test
////    @Ignore
//    @Rollback(true)
//    public void findAllUsersTest() {
//    	
//    	Users user = buildUser();
//    	
//		/* Users userNew = */entityManager.persist(user);
//		
////		TypedQuery<List> result = entityManager.createQuery("SELECT U FROM USERS U", List.class); // USERS IS NOT MAPPED
////    	TypedQuery<List> result = entityManager.createQuery("SELECT * FROM USERS", List.class); // * TOKEN ERRATO
//    	Query result = entityManager.createNativeQuery("SELECT * FROM USERS"); // OK TORNA UN ECCESSIVO NUMERO DI RISULTATI
////    	Query result = entityManager.createNamedQuery("SELECT U FROM USERS U", List.class); // NOK java.lang.IllegalArgumentException: No query defined for that name [SELECT U FROM USERS U]
////    	Query result = entityManager.createQuery("SELECT U FROM USERS U", List.class); // NOK QuerySyntaxException: USERS is not mapped [SELECT U F 
//		
////        checkAssert(result.getMaxResults(), 1); // NOK RITORNA 2147483647 RISULTATI
//        checkAssert(result.getResultList().size(), 1);
//        
//    }
//    
//    // ON TRANSACTION IN PROGRESS
//    @Test
////  @Ignore
////    @Transactional // NOK NO TRANSACTION IN PROGRESS
// // overrides the class-level defaultRollback setting
//    @Rollback(true)
//    public void createUserOKTest() {
//    	
//    	Users user = buildUser();
//    	
//		/* Users userNew = */entityManager.persist(user);
////		entityManager.flush();
//    	
////    	assertEquals(userNew, user);
////    	assertEquals(userNew.getUsername(), user.getUsername());
////    	assertNotNull(userNew);
////    	assertSame(userNew, user);
//    	
//    	Users result = entityManager.find(Users.class, USER_USERNAME); //(long) 1);
//    	
////    	assertEquals(result.get(), user); // NON HA RISOLTO I GRUPPI, LazyInitializationException: NO SESSION
//    	assertEquals(result.getUsername(), USER_USERNAME); //user.getUsername());
//    	assertNotNull(result);
////    	assertSame(result.get(), user);
//    	
//    }
//    
//    @Test
////  @Ignore
//    public void createUserInvalidSessoTest() {
//    	
//    	DETAILS_SESSO = "sesso";
//    	
//    	Users user = buildUser();
//
////      assertThrows(expectedThrowable, runnable)
//    	assertThrows(ConstraintViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
////    	assertThrows(DataIntegrityViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
////    	assertThrows(PersistenceException.class, () -> {
//    		entityManager.persist(user);
////	        entityManager.flush();
//    	});
//    	
//    }
//    
//    @Test
////    @Ignore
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
//    	Users user = buildUser();
//    	
////		/* Users userNew = */entityManager.persist(user);
//    	
////    	assertEquals(userNew, user);
////    	assertEquals(userNew.getDetails().getAddress(), DETAILS_ADDRESS);
////    	assertNotNull(userNew);
////    	assertSame(userNew, user);
//    	
////    	Optional<Users> result = usersRepository.findById( userNew.getId() );
////		Users result = entityManager.find(Users.class, (long) 1);
//		
//		Users result = entityManager.merge(user);
//    	
////    	assertEquals(result.get(), user); // NON HA RISOLTO I GRUPPI, LazyInitializationException: NO SESSION
//    	assertEquals(result.getEmail(), DETAILS_EMAIL);
//    	assertNotNull(result);
////    	assertSame(result.get(), user);
//    	
//    }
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
//    	Users result = entityManager.merge(user);
//    	
////    	usersRepository.delete(user);
//    	entityManager.remove(result);
//    	
////    	Optional<Users> result = usersRepository.findById((long) 1);
//    	Users result2 = entityManager.find(Users.class, USER_USERNAME); //(long) 1);
//    	
//    	assertNull(result2);
////    	assertThrows(NoSuchElementException.class, () -> { 
////    		result;
////    	});
//    	
//    }
//    
//    // NON C'E' IL removeById
//    // COLLIDE CON IL DELETE PRECEDENTE
////    @Test
////    @Ignore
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
//    @After
//    public void tearDownWithinTransaction() {
//        // execute "tear down" logic within the transaction
//    }
//
//    @AfterTransaction
//    public void verifyFinalDatabaseState() {
//        // logic to verify the final state after transaction has rolled back
//    }
//    
////    private Users buildUser() {
////    	
//////		String terminalCode = "16";
//////		
//////		List<String> terminalCodeList = Stream.of( terminalCode.split(",") ).map(String::valueOf).collect(Collectors.toList());
////		
//////    	Date dateFrom = null;
//////    	Date dateTo = null;
//////		try {
//////			dateFrom = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").parse("27/01/2020 17:56:01");
//////			dateTo = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").parse("29/01/2020 17:56:01");
//////		} catch (ParseException e) {
//////			System.out.println(e);
//////		}
////		
//////		Date dateFrom = convertDate( "27/01/2020 17:56:01" );
//////		Date dateTo = convertDate( "27/01/2020 17:56:01" );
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
//	private Date convertDate(String dateStr) {
//		Date date = null;
//		try {
//			date = new SimpleDateFormat(/*"dd/MM/yyyy HH:mm:ss"*/"yyyy-MM-dd").parse(dateStr);
//		} catch (ParseException e) {
//			System.out.println(e);
//		}
//		return date;
//	}
//	
//	private void checkAssert(int resultSize, int expectedSize) {
////		try {
//			assertEquals(resultSize, expectedSize);
////		} catch (Throwable e) {
////			System.err.println(e);
////		}
//	}
//	
//    private String convertDateWithoutHHMMSS(Date data) {
//    	Calendar calendar = Calendar.getInstance();
//    	calendar.setTime(data);
//    	calendar.set(getAnno(data), getMese(data), getGiorno(data), 0, 0, 0);
//    	Date date = calendar.getTime();
//    	
//    	String dateStr = new SimpleDateFormat("dd/MM/yyyy").format(date);
//    	
//        return dateStr;
//    }
//    
//    public int getGiorno(Date data) {
//    	return getDateField(data, Calendar.DAY_OF_MONTH); // 5
//    }
//
//    public int getMese(Date data) {
//    	return getDateField(data, Calendar.MONTH); // 2
//    }
//
//    public int getAnno(Date data) {
//    	return getDateField(data, Calendar.YEAR); // 1
//    }
//
//    private int getDateField(Date data, int CALENDAR_FIELD) {
//    	GregorianCalendar cal = new GregorianCalendar();
//    	cal.setTime(data);
//    	return cal.get(CALENDAR_FIELD);
//    }
//
//}
