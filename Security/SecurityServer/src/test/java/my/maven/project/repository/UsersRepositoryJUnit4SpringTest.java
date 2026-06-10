//package my.maven.project.repository;
//
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertNotNull;
//import static org.junit.Assert.assertSame;
//import static org.junit.Assert.assertThrows;
//
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.List;
//import java.util.NoSuchElementException;
//import java.util.Optional;
//
//import javax.annotation.Resource;
////import javax.validation.ConstraintViolationException;
//
//import org.hibernate.exception.ConstraintViolationException;
////import org.junit.Before;
//import org.junit.Ignore;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.core.annotation.Order;
////import org.springframework.dao.DataIntegrityViolationException;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.context.ContextConfiguration;
//import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
//import org.springframework.test.context.transaction.BeforeTransaction;
//import org.springframework.test.context.web.WebAppConfiguration;
//
//import my.maven.project.config.DataSourceH2ConfigTest;
//import my.maven.project.config.DatasourceConfig;
////import my.maven.project.config.DataSourceH2Config;
//import my.maven.project.config.PersistenceConfig;
//
//import my.maven.project.entity.Users;
//
///**
// * https://reflectoring.io/spring-boot-data-jpa-test/
// */
//@RunWith(SpringJUnit4ClassRunner.class)
//@ContextConfiguration(classes = { PersistenceConfig.class, DatasourceConfig.class })
//@WebAppConfiguration
//@ActiveProfiles("test")
////@DataJpaTest
//public class UsersRepositoryJUnit4SpringTest {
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
////    @Autowired
//    @Resource
//    private UsersRepository usersRepository;
//    
////    @Autowired
////    private ValidatingRepository repository;
//
////    @Autowired
////    private EntityManager entityManager;
//    
//    @BeforeTransaction // @Before
//    public void verifyInitialDatabaseState() {
//        // logic to verify the initial state before a transaction is started
//    }
//
//    // NON CARICA I DATI DALLO SCRIPT data.sql, DA VEDERE PERCHé
//    @Test
////    @Ignore
//    @Order(1)
////    @Sql("sql/data.sql")
//    public void findUserByIdTest() {
//        
//        Optional<Users> result = usersRepository.findByUsername(USER_USERNAME); //findById((long) 1);
//        
//        assertEquals(result.get().getUsername(), USER_USERNAME); //getId(), new Long(1L));
//
////        assertThat( result.get() ).isNotNull();
//        
//    }
//		
//    // NON CARICA I DATI DALLO SCRIPT data.sql, DA VEDERE PERCHé
//    @Test
////    @Ignore
//    @Order(2)
//    public void findAllUsersTest() {
//		
//		List<Users> result = (List<Users>) usersRepository.findAll();
//      
//		assertEquals(result.size(), 1);
//        
//    }
//    
//    @Test
////  @Ignore
//    @Order(3)
//    public void createUserOKTest() {
//    	
//    	Users user = buildUser();
//    	
//    	Users userNew = usersRepository.save(user);
//    	
////    	assertEquals(userNew, user); // java.lang.AssertionError: expected:<my.maven.project.entity.Users@739831a4> but was:<my.maven.project.entity.Users@5aa781f2>
//    	assertEquals(userNew.getUsername(), user.getUsername());
//    	assertNotNull(userNew);
////    	assertSame(userNew, user);
//    	
////    	Optional<Users> result = usersRepository.findById( userNew.getId() );
//    	Optional<Users> result = usersRepository.findByUsername( userNew.getUsername() );
//    	
////    	assertEquals(result.get(), user); // NON HA RISOLTO I GRUPPI, LazyInitializationException: NO SESSION
//    	assertEquals(result.get().getUsername(), user.getUsername());
//    	assertNotNull(result.get());
////    	assertSame(result.get(), user);
//    	
//    }
//    
//    @Test
////  @Ignore
//    @Order(4)
//    public void createUserInvalidSessoTest() {
//    	
//    	DETAILS_SESSO = "sesso";
//    	
//    	Users user = buildUser();
//
////      assertThrows(expectedThrowable, runnable)
//    	assertThrows(ConstraintViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
////    	assertThrows(DataIntegrityViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
//    		usersRepository.save(user);
////	        entityManager.flush();
//    	});
//    	
//    }
//    
//    @Test
////    @Ignore
//    @Order(5)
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
//    	Users userNew = usersRepository.save(user);
//    	
////    	assertEquals(userNew, user);
//    	assertEquals(userNew.getEmail(), DETAILS_EMAIL);
//    	assertNotNull(userNew);
////    	assertSame(userNew, user);
//    	
////    	Optional<Users> result = usersRepository.findById( userNew.getId() );
//    	Optional<Users> result = usersRepository.findByUsername( userNew.getUsername() );
//    	
////    	assertEquals(result.get(), user); // NON HA RISOLTO I GRUPPI, LazyInitializationException: NO SESSION
//    	assertEquals(userNew.getEmail(), DETAILS_EMAIL);
//    	assertNotNull(result.get());
////    	assertSame(result.get(), user);
//    	
//    }
//    
//    @Test
////    @Ignore
//    @Order(6)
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
//    	usersRepository.delete(user);
//    	
////    	Optional<Users> result = usersRepository.findById((long) 1);
//    	Optional<Users> result = usersRepository.findByUsername( USER_USERNAME );
//    	
//    	assertThrows(NoSuchElementException.class, () -> { 
//    		result.get();
//    	});
//    	
//    }
//    
//    // COLLIDE CON IL DELETE PRECEDENTE
//    @Test
//    @Ignore
//    @Order(6)
//    public void deleteUserByIdTest() {
//    	
////    	usersRepository.deleteById((long) 1);
//    	usersRepository.deleteById( USER_USERNAME );
//    	
////    	Optional<Users> result = usersRepository.findById((long) 1);
//    	Optional<Users> result = usersRepository.findByUsername( USER_USERNAME );
//    	
//    	assertThrows(NoSuchElementException.class, () -> { 
//    		result.get();
//    	});
//    	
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
//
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
