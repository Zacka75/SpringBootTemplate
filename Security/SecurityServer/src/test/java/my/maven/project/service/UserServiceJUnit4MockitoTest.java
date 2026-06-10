//package my.maven.project.service;
//
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertNotNull;
//import static org.junit.Assert.assertNull;
//import static org.junit.Assert.assertSame;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//import org.apache.logging.log4j.Logger;
//import org.junit.Before;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.mockito.Mock;
//import org.mockito.junit.MockitoJUnitRunner;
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
// * 
// * Caused by: org.springframework.beans.BeanInstantiationException: Failed to instantiate [org.springframework.validation.beanvalidation.LocalValidatorFactoryBean]: Factory method 'getValidator' threw exception; nested exception is javax.validation.ValidationException: HV000183: Unable to initialize 'javax.el.ExpressionFactory'. Check that you have the EL dependencies on the classpath, or use ParameterMessageInterpolator instead
// * 
// * @author andrea
// * 
// */
//@RunWith(MockitoJUnitRunner.class) // (SpringJUnit4ClassRunner.class)
//public class UserServiceJUnit4MockitoTest {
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
//    @Mock
//    private UsersService userService;
//    
//    private Logger logger;
//    
//	@Before
//    public void setUp() throws Exception {
//
////         MockitoAnnotations.initMocks(this); // DEPRECATO
//         
//		userService = mock(UsersService.class); // ALTERNATIVA A @Mock 
////         usersService.setUsersRepository( usersRepository );
//		
//		logger = mock(Logger.class);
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
////    	when( userService.findById( USER_ID ) ).thenReturn( user );
//    	when( userService.loadUserByUsername( USER_USERNAME ) ).thenReturn( user );
//        
//    	Users result = (Users) userService.loadUserByUsername( USER_USERNAME); //findById( USER_ID );
//    	
////    	verify(userService).findById( USER_ID );
//    	verify(userService).loadUserByUsername( USER_USERNAME );
//        
//        assertEquals( result.getUsername(), USER_USERNAME ); //user.getId() );
//        assertSame( user, result );
//        assertNotNull( result );
//        
//    }
//    
//	@Test
//	public void findUserByIdNotPresentInDb() {
//		
//		USER_ID = -1L;
//		
////		when( userService.findById( USER_ID ) ).thenReturn( null );
//		when( userService.loadUserByUsername( USER_USERNAME ) ).thenReturn( null );
//	
//		Users result = (Users) userService.loadUserByUsername( USER_USERNAME ); //findById( USER_ID );
//		
////    	verify(userService).findById( USER_ID );
//    	verify(userService).loadUserByUsername( USER_USERNAME );
//		
//		assertEquals(null, result);
//		assertNull( result );
//		
//	}
//		
////    @Test
////    public void findAllUsersTest() {
////    	
////    	List<UsersDto> usersList = new ArrayList<UsersDto>();
////    	
////    	Users user = buildUser();
////    	
////    	usersList.add(user);
////    	
////    	when( userService.findAll() ).thenReturn( usersList );
////		
////    	List<Users> actual = userService.findAll();
////    	
////		verify( userService ).findAll();
////		
////    	assertEquals(usersList, actual);
////        
////    }
//    
////    // OK, MA FA FALLIRE GLI ALTRI TEST
////    @Test
////    @Ignore
////    public void createUserOKTest() {
////    	
////    	UsersDto userDto = buildUser();
////    	
////    	UsersDto userDtoNew = service.createUser(userDto);
////    	
//////    	assertEquals(userDtoNew, userDto);
////    	assertEquals(userDtoNew.getUsername(), userDto.getUsername());
////    	assertNotNull(userDtoNew);
//////    	assertSame(userDtoNew, userDto);
////    	
////    	UsersDto result = service.findById( userDtoNew.getId() );
////    	
//////    	assertEquals(result.get(), user); // NON HA RISOLTO I GRUPPI, LazyInitializationException: NO SESSION
////    	assertEquals(result.getUsername(), userDto.getUsername());
////    	assertNotNull(result);
//////    	assertSame(result.get(), user);
////    	
////    }
//    
////    @Test
////    public void createUserOKTest() {
////    	
////		doAnswer(new Answer<Void>() {
////			public Void answer(InvocationOnMock invocation) {
////				Users customer = invocation.getArgument(0);
////				customer.setId(123L);
////				return null;
////			}
////		}).when(userService).createUser( any( Users.class ) );
////    	
////    	Users user = buildUser();
////    	
////		/* Users userNew = */userService.createUser(user);
////		
////		logger.info("Saved customer with id {}", 123L);
////		
////        verify(userService).createUser( any( Users.class ) );
////        verify(logger).info("Saved customer with id {}", 123L);
////		
////		assertEquals(user.getId(), (Long) 123L);
////    	
////    }
//    
////    @Test//(expected = ConstraintViolationException.class)
////    public void createUserInvalidSessoTest() throws ConstraintViolationException {
////    	
////    	DETAILS_SESSO = "sesso";
////		
////		doThrow(ConstraintViolationException.class).when( userService ).createUser( any( Users.class ) );
////    	
////    	Users user = buildUser();
////
//////      assertThrows(expectedThrowable, runnable)
////    	assertThrows(ConstraintViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
//////    	assertThrows(DataIntegrityViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
//////    	assertThrows(PersistenceException.class, () -> {
////    		userService.createUser( user );
////    	});
////    	
////    }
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
////	@Test
////	public void persist() /* throws DaoStoreException */ {		
////		
////		Users user = buildUser();
////		
//////		org.mockito.exceptions.base.MockitoException: Only void methods can doNothing()!
//////		doNothing().when(usersRepository).save( any( Users.class ) );
////		doAnswer(new Answer<Void>() {
////			public Void answer(InvocationOnMock invocation) {
////				Users customer = invocation.getArgument(0);
////				customer.setId(123L);
////				return null;
////			}
////		}).when( userService ).createUser( any( Users.class ) );
////		
////		/* Users actual = */userService.createUser( user );
////		
////		verify( userService ).createUser( user );	
////		
////		assertEquals(user.getId(), (Long) 123L);
////		
////	}
//	
////	@Test
////	public void persistDaoStoreException(){		
////		
////		Users user = buildUser();
////		
////		IllegalStateException illegalStateException = new IllegalStateException("");
////				
////		doThrow(illegalStateException).when( userService ).createUser( user );
////		
////		try{
////			userService.createUser( user );
////			fail("Should have thrown an EntityExistsException");
////		}catch (Exception e) {
////			assertSame(illegalStateException, e/* .getCause() */);
////		}
////		
////		verify( userService ).createUser( user );	
////		
////	}
//    
////    @Test
////    public void updateUserTest() {
////    	
////    	DETAILS_ID = 1L;
////    	GRANT_ID = 1L;
////    	ROLE_ID = 1L;
////    	GROUP_ID = 1L;
////    	USER_ID = 1L;
////    	
////    	DETAILS_ADDRESS = "New Address";
////    	
////		doAnswer(new Answer<Void>() {
////			public Void answer(InvocationOnMock invocation) {
////				Users customer = invocation.getArgument(0);
////				customer.setId(123L);
////				return null;
////			}
////		}).when( userService ).updateUser( any( Users.class ) );
////    	
////    	UsersDto user = buildUser();
////    	
////		userService.updateUser( user );
////		
////		logger.info("Saved customer with id {}", 123L);
////		
////        verify( userService ).updateUser( any( Users.class ) );
////        verify(logger).info("Saved customer with id {}", 123L);
////		
////		assertEquals(user.getId(), (Long) 123L);
//////		verify(logger).info("Saved customer with id {}", 123L);
////    	
////    	assertEquals(user.getDetails().getAddress(), DETAILS_ADDRESS);
////    	assertNotNull(user);
////
////    }
//
////    @Test
////    public void deleteUserTest() {
////    	
////    	DETAILS_ID = 1L;
////    	GRANT_ID = 1L;
////    	ROLE_ID = 1L;
////    	GROUP_ID = 1L;
////    	USER_ID = 1L;
////    	
////    	Users user = buildUser();
////    	
////		doNothing().when( userService ).deleteUser( user );
////		
////		userService.deleteUser( user );
////		
////		verify(userService).deleteUser( user );
////    	
////    }
//    
////    @Test
////    public void deleteUserByIdTest() {
////    	
////    	USER_ID = 1L;
////    	
////    	UserParamsDto userId = new UserParamsDto();
////    	userId.setUserId(USER_ID);
////    	
////		doNothing().when( userService ).deleteUser( userId );
////		
////		userService.deleteUser( userId );
////		
////		verify(userService).deleteUser( userId );
////    	
////    }
//    
////	@Test
////	public void deleteUserExceptionTest(){
////		
////    	DETAILS_ID = 1L;
////    	GRANT_ID = 1L;
////    	ROLE_ID = 1L;
////    	GROUP_ID = 1L;
////    	USER_ID = 1L;
////    	
////    	UsersDto user = buildUser();
////    	
////		IllegalStateException illegalStateException = new IllegalStateException("");
////				
////		doThrow(illegalStateException).when( userService ).deleteUser( user );
////
////		try{
////			userService.deleteUser(user);
////			fail("Should have thrown an EntityExistsException");
////		}catch (Exception e) {
////			assertSame(illegalStateException, e/* .getCause() */);
////		}
////		
////		verify(userService).deleteUser(user);
////		
////	}
//
////    private UsersDto buildUser() {
////
////    	Date dataNascita = null;
////    	try {
////    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
////    	} catch (ParseException e) {
////    		System.out.println(e);
////    	}
////
////    	DetailsDto details = DetailsDto.builder()
////    			.id(DETAILS_ID)
////    			.name(DETAILS_NAME)
////    			.surname(DETAILS_SURNAME)
////    			.dataNascita(dataNascita)
////    			.eta(DETAILS_ETA)
////    			.sesso(DETAILS_SESSO) // org.springframework.dao.DataIntegrityViolationException
////    			.cf(DETAILS_CF)
////    			.address(DETAILS_ADDRESS)
////    			.email(DETAILS_EMAIL)
////    			.phoneNumber(DETAILS_PHONE_NUMBER)
////    			.build();
////
////    	GrantsDto grant = GrantsDto.builder()
////    			.id(GRANT_ID)
////    			.code("code")
////    			.description("description")
////    			.enable(true)
////    			.build();
////
////    	List<GrantsDto> grants = new ArrayList<GrantsDto>();
////
////    	grants.add(grant);
////
////    	RolesDto role = RolesDto.builder()
////    			.id(ROLE_ID)
////    			.code("code")
////    			.description("description")
////    			.enable(true)
////    			.grantList(grants)
////    			.build();
////
////    	List<RolesDto> roles = new ArrayList<RolesDto>();
////
////    	roles.add(role);
////
////    	GroupsDto group = GroupsDto.builder()
////    			.id(GROUP_ID)
////    			.code("code")
////    			.description("description")
////    			.enable(true)
////    			.roleList(roles)
////    			.build();
////
////    	List<GroupsDto> groups = new ArrayList<GroupsDto>();
////
////    	groups.add(group);
////
////    	UsersDto user = UsersDto.builder()
////    			.id(USER_ID)
////    			.username(USER_USERNAME)
////    			.password(USER_PASSWORD)
////    			.enable(true)
////    			.details(details)
////    			.groupList(groups)
////    			.build();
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
////    // NOK CON L'H2 RITORNA 16 ELEMENTI
//////    @Test
//////    @Ignore
//////    public void findMovimentiProspettoCassaByShopCodeRangeTest() throws Exception {
//////
//////    	Date dateFrom = null;
//////    	Date dateTo = null;
//////    	try {
//////    		dateFrom = new SimpleDateFormat("yyyy-MM-dd").parse("2020-01-28");//("dd/MM/yyyy HH:mm:ss").parse("28/01/2020 10:00:00");
//////    		dateTo = new SimpleDateFormat("yyyy-MM-dd").parse("2020-01-28");//("dd/MM/yyyy HH:mm:ss").parse("28/01/2020 10:00:00");
//////    	} catch (ParseException e) {
//////    		System.out.println(e);
//////    	}
//////
//////    	MovimentiProspettoCassaRangeDto movimentiProspettoCassaRangeDto = service.findMovimentiProspettoCassaByShopCodeRange("801000", dateFrom, dateTo);
//////
//////    	checkAssert(movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto().size(), 4);
//////    	
//////    	for ( MovimentiProspettoCassaCurrentDto movimentiProspettoCassaCurrentDto : movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto() ) {
//////
//////    		checkAssert(movimentiProspettoCassaCurrentDto.getListaMovimentiProspettoCassaDataScassettamentoDto().size(), 8);
//////
//////    		for ( MovimentiProspettoCassaDataScassettamentoDto dto : movimentiProspettoCassaCurrentDto.getListaMovimentiProspettoCassaDataScassettamentoDto() ) {
//////    			assertNotEquals("SCASSETTAMENTO_FUORI_PROCEDURA", dto.getTipoEvento());
//////    		}
//////    	}
//////
//////    }
////  
////    // NOK CON L'H2 RITORNA 16 ELEMENTI
////    @Test
////    @Ignore
////    public void findMovimentiProspettoCassaByShopCodeAndTerminalCodeRangeTest() throws Exception {
////
////    	Date dateFrom = null;
////    	Date dateTo = null;
////    	try {
////    		dateFrom = new SimpleDateFormat("yyyy-MM-dd").parse("2020-01-28");//("dd/MM/yyyy HH:mm:ss").parse("28/01/2020 10:00:00");
////    		dateTo = new SimpleDateFormat("yyyy-MM-dd").parse("2020-01-28");//("dd/MM/yyyy HH:mm:ss").parse("28/01/2020 10:00:00");
////    	} catch (ParseException e) {
////    		System.out.println(e);
////    	}
////
////    	MovimentiProspettoCassaRangeDto movimentiProspettoCassaRangeDto = service.findMovimentiProspettoCassaByShopCodeAndTerminalCodeRange("801000", "16", dateFrom, dateTo);
////
////    	checkAssert(movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto().size(), 3);
////    	
////    	for ( MovimentiProspettoCassaCurrentDto movimentiProspettoCassaCurrentDto : movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto() ) {
////
////    		checkAssert(movimentiProspettoCassaCurrentDto.getListaMovimentiProspettoCassaDataScassettamentoDto().size(), 8);
////
////    		for ( MovimentiProspettoCassaDataScassettamentoDto dto : movimentiProspettoCassaCurrentDto.getListaMovimentiProspettoCassaDataScassettamentoDto() ) {
////    			assertNotEquals("SCASSETTAMENTO_FUORI_PROCEDURA", dto.getTipoEvento());
////    		}
////    	}
////
////    }
//
//}
