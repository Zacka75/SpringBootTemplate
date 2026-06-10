package my.maven.project.facade;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
//import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.validation.ConstraintViolationException;

import org.apache.logging.log4j.Logger;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.stubbing.Answer;

import my.maven.project.bean.dto.CreateUserRequest;
import my.maven.project.bean.dto.DetailsDto;
import my.maven.project.bean.dto.DetailsRequest;
import my.maven.project.bean.dto.GrantsDto;
import my.maven.project.bean.dto.GroupsDto;
import my.maven.project.bean.dto.RolesDto;
import my.maven.project.bean.dto.UpdateUserRequest;
import my.maven.project.bean.dto.UserByIdRequest;
import my.maven.project.bean.dto.UsersDto;

/**
 * https://reflectoring.io/spring-boot-data-jpa-test/
 * 
 * https://www.xspdf.com/resolution/53061043.html
 * 
 * 
 * https://semaphoreci.com/community/tutorials/stubbing-and-mocking-with-mockito-2-and-junit
 * 
 * http://www.tzavellas.com/techblog/2016/01/12/jpa-mockito-answers/
 * 
 * 
 * https://github.com/jeffxor/jaymen-code-examples/blob/master/candidate-database-jpa/src/test/java/com/jaymen/candidate/dao/jpa/EmploymentDaoJpaTest.java
 * 
 * 
 * Caused by: org.springframework.beans.BeanInstantiationException: Failed to instantiate [org.springframework.validation.beanvalidation.LocalValidatorFactoryBean]: Factory method 'getValidator' threw exception; nested exception is javax.validation.ValidationException: HV000183: Unable to initialize 'javax.el.ExpressionFactory'. Check that you have the EL dependencies on the classpath, or use ParameterMessageInterpolator instead
 * 
 * @author andrea
 * 
 */
@RunWith(MockitoJUnitRunner.class) // (SpringJUnit4ClassRunner.class)
public class UserFacadeJUnit4MockitoTest {
	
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
    private TemplateFacade templateFacade;
    
    private Logger logger;
    
	@Before
    public void setUp() throws Exception {

//         MockitoAnnotations.initMocks(this); // DEPRECATO
         
		templateFacade = mock(TemplateFacade.class); // ALTERNATIVA A @Mock 
//         usersService.setUsersRepository( usersRepository );
		
		logger = mock(Logger.class);
         
    }
    
    @Test
    public void findUserByIdTest() {
    	
    	USER_ID = 1L;
        
    	UsersDto user = buildUsersDto();
    	
    	UserByIdRequest request = UserByIdRequest.builder()
    			.userId(USER_ID)
    			.build();
    	
    	when( templateFacade.getUserById( request.getUserId() ) ).thenReturn( user );
        
    	UsersDto result = templateFacade.getUserById( request.getUserId() );
    	
    	verify(templateFacade).getUserById( request.getUserId() );
        
        assertEquals( result.getId(), user.getId() );
        assertSame( user, result );
        assertNotNull( result );
        
    }
    
	@Test
	public void findUserByIdNotPresentInDb() {
		
		USER_ID = -1L;
		
    	UserByIdRequest request = UserByIdRequest.builder()
    			.userId(USER_ID)
    			.build();
		
		when( templateFacade.getUserById( request.getUserId() ) ).thenReturn( null );
	
		UsersDto result = templateFacade.getUserById( request.getUserId() );
		
		verify(templateFacade).getUserById( request.getUserId() );
		
		assertEquals(null, result);
		assertNull( result );
		
	}
		
    @Test
    public void findAllUsersTest() {
    	
    	List<UsersDto> usersList = new ArrayList<UsersDto>();
    	
    	UsersDto user = buildUsersDto();
    	
    	usersList.add(user);
    	
    	when( templateFacade.getAllUsers() ).thenReturn( usersList );
		
    	List<UsersDto> actual = templateFacade.getAllUsers();
    	
		verify( templateFacade ).getAllUsers();
		
    	assertEquals(usersList, actual);
        
    }
    
//    // OK, MA FA FALLIRE GLI ALTRI TEST
//    @Test
//    @Ignore
//    public void createUserOKTest() {
//    	
//    	UsersDto userDto = buildUser();
//    	
//    	UsersDto userDtoNew = service.createUser(userDto);
//    	
////    	assertEquals(userDtoNew, userDto);
//    	assertEquals(userDtoNew.getUsername(), userDto.getUsername());
//    	assertNotNull(userDtoNew);
////    	assertSame(userDtoNew, userDto);
//    	
//    	UsersDto result = service.findById( userDtoNew.getId() );
//    	
////    	assertEquals(result.get(), user); // NON HA RISOLTO I GRUPPI, LazyInitializationException: NO SESSION
//    	assertEquals(result.getUsername(), userDto.getUsername());
//    	assertNotNull(result);
////    	assertSame(result.get(), user);
//    	
//    }
    
    @Test
    public void createUserOKTest() throws Exception {
    	
    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}
    	
    	DetailsRequest detaildRequest = DetailsRequest.builder()
    			.name(DETAILS_NAME)
    			.surname(DETAILS_SURNAME)
    			.eta(123)
    			.dataNascita( dataNascita )
    			.cf(DETAILS_CF)
    			.address(DETAILS_ADDRESS)
    			.email(DETAILS_EMAIL)
    			.sesso(DETAILS_SESSO)
    			.phoneNumber(DETAILS_PHONE_NUMBER)
    			.build();
    	
		doAnswer(new Answer<Void>() {
			public Void answer(InvocationOnMock invocation) {
				CreateUserRequest customer = invocation.getArgument(0);
				customer.setUsername(USER_USERNAME);
				customer.setPassword(USER_PASSWORD);
				customer.setEnable(true);
				customer.setGroupId(GROUP_ID);
				customer.setDetails(detaildRequest);
				return null;
			}
		}).when(templateFacade).createUser( any( CreateUserRequest.class ) /*any( UsersDto.class )*/);
    	
    	UsersDto user = buildUsersDto();
    	
		CreateUserRequest request = CreateUserRequest.builder()
    			.username(USER_USERNAME)
    			.password(USER_PASSWORD)
    			.enable(true)
    			.details( detaildRequest  )
    			.groupId(GROUP_ID)
    			.build();
		
		UsersDto userNew = templateFacade.createUser( request );
		
		logger.info("Saved customer with id {}", 1L);
		
        verify(templateFacade).createUser( any( CreateUserRequest.class /*UsersDto.class*/ ) );
        verify(logger).info("Saved customer with id {}", 1L);
		
		assertEquals(userNew.getId(), (Long) 1L);
    	
    }
    
    @Test//(expected = ConstraintViolationException.class)
    public void createUserInvalidSessoTest() throws Exception {
    	
    	DETAILS_SESSO = "sesso";
		
		doThrow(ConstraintViolationException.class).when( templateFacade ).createUser( any( CreateUserRequest.class /*UsersDto.class*/ ) );
    	
//    	UsersDto user = buildUsersDto();
		
    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}
    	
    	DetailsRequest detaildRequest = DetailsRequest.builder()
    			.name(DETAILS_NAME)
    			.surname(DETAILS_SURNAME)
    			.eta(123)
    			.dataNascita( dataNascita )
    			.cf(DETAILS_CF)
    			.address(DETAILS_ADDRESS)
    			.email(DETAILS_EMAIL)
    			.sesso(DETAILS_SESSO)
    			.phoneNumber(DETAILS_PHONE_NUMBER)
    			.build();
		
		CreateUserRequest request = CreateUserRequest.builder()
    			.username(USER_USERNAME)
    			.password(USER_PASSWORD)
    			.enable(true)
    			.details( detaildRequest  )
    			.groupId(GROUP_ID)
    			.build();

//      assertThrows(expectedThrowable, runnable)
    	assertThrows(ConstraintViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
//    	assertThrows(DataIntegrityViolationException.class, () -> { // org.springframework.dao.DataIntegrityViolationException
//    	assertThrows(PersistenceException.class, () -> {
    		templateFacade.createUser( request );
    	});
    	
    }
    
//  //works (as expected? not sure)
//  @Test(expected = Exception.class)
//  public void testRemoveSomethingThrowsException() throws Exception {
//      doThrow(Exception.class).when(myCrudRepository).delete(anyLong());
//      myService.removeSomething(0l, USERID);
//  }
    
//	@Test(expected = IllegalArgumentException.class)
//	public void missingInformation() {
////		customerDao.saveCustomer("Suzan", null);
//		entityManager.persist( null );
//	}
    
	@Test
	public void persist() throws Exception /* throws DaoStoreException */ {		
		
		UsersDto user = buildUsersDto();
		
    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}
    	
    	DetailsRequest detaildRequest = DetailsRequest.builder()
    			.name(DETAILS_NAME)
    			.surname(DETAILS_SURNAME)
    			.eta(123)
    			.dataNascita( dataNascita )
    			.cf(DETAILS_CF)
    			.address(DETAILS_ADDRESS)
    			.email(DETAILS_EMAIL)
    			.sesso(DETAILS_SESSO)
    			.phoneNumber(DETAILS_PHONE_NUMBER)
    			.build();
    	
		CreateUserRequest request = CreateUserRequest.builder()
    			.username(USER_USERNAME)
    			.password(USER_PASSWORD)
    			.enable(true)
    			.details( detaildRequest  )
    			.groupId(GROUP_ID)
    			.build();
		
//		org.mockito.exceptions.base.MockitoException: Only void methods can doNothing()!
//		doNothing().when(usersRepository).save( any( Users.class ) );
		doAnswer(new Answer<Void>() {
			public Void answer(InvocationOnMock invocation) {
				CreateUserRequest customer = invocation.getArgument(0);
				customer.setUsername(USER_USERNAME);
				customer.setPassword(USER_PASSWORD);
				customer.setEnable(true);
				customer.setGroupId(GROUP_ID);
				customer.setDetails(detaildRequest);
				return null;
			}
		}).when( templateFacade ).createUser( any( CreateUserRequest.class /*UsersDto.class*/ ) );
		
		UsersDto actual = templateFacade.createUser( request );
		
		verify( templateFacade ).createUser( request );	
		
		assertEquals(actual.getId(), (Long) 1L);
		
	}
	
	@Test
	public void persistDaoStoreException() throws Exception{		
		
		UsersDto user = buildUsersDto();
		
    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}
    	
    	DetailsRequest detaildRequest = DetailsRequest.builder()
    			.name(DETAILS_NAME)
    			.surname(DETAILS_SURNAME)
    			.eta(123)
    			.dataNascita( dataNascita )
    			.cf(DETAILS_CF)
    			.address(DETAILS_ADDRESS)
    			.email(DETAILS_EMAIL)
    			.sesso(DETAILS_SESSO)
    			.phoneNumber(DETAILS_PHONE_NUMBER)
    			.build();
    	
		CreateUserRequest request = CreateUserRequest.builder()
    			.username(USER_USERNAME)
    			.password(USER_PASSWORD)
    			.enable(true)
    			.details( detaildRequest  )
    			.groupId(GROUP_ID)
    			.build();
		
		IllegalStateException illegalStateException = new IllegalStateException("");
				
		doThrow(illegalStateException).when( templateFacade ).createUser( request );
		
		try{
			templateFacade.createUser( request );
			fail("Should have thrown an EntityExistsException");
		}catch (Exception e) {
			assertSame(illegalStateException, e/* .getCause() */);
		}
		
		verify( templateFacade ).createUser( request );	
		
	}
    
    @Test
    public void updateUserTest() throws Exception {
    	
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
    	DETAILS_ADDRESS = "New Address";
    	
    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}
    	
    	DetailsRequest detaildRequest = DetailsRequest.builder()
    			.name(DETAILS_NAME)
    			.surname(DETAILS_SURNAME)
    			.eta(123)
    			.dataNascita( dataNascita )
    			.cf(DETAILS_CF)
    			.address(DETAILS_ADDRESS)
    			.email(DETAILS_EMAIL)
    			.sesso(DETAILS_SESSO)
    			.phoneNumber(DETAILS_PHONE_NUMBER)
    			.build();
    	
		doAnswer(new Answer<Void>() {
			public Void answer(InvocationOnMock invocation) {
				UpdateUserRequest customer = invocation.getArgument(0);
				customer.setUsername(USER_USERNAME);
				customer.setPassword(USER_PASSWORD);
				customer.setEnable(true);
				customer.setGroupId(GROUP_ID);
				customer.setDetails(detaildRequest);
				return null;
			}
		}).when( templateFacade ).updateUser( any( UpdateUserRequest.class /*UsersDto.class*/ ) );
    	
    	UsersDto user = buildUsersDto();
    	
    	UpdateUserRequest request = new UpdateUserRequest();
    	request.setUsername(USER_USERNAME);
    	request.setPassword(USER_PASSWORD);
    	request.setEnable(true);
    	request.setDetails( detaildRequest );
    	request.setGroupId(GROUP_ID);
		
		templateFacade.updateUser( request );
		
		logger.info("Saved customer with id {}", 1L);
		
        verify( templateFacade ).updateUser( any( UpdateUserRequest.class /*UsersDto.class*/ ) );
        verify(logger).info("Saved customer with id {}", 1L);
		
		assertEquals(user.getId(), (Long) 1L);
//		verify(logger).info("Saved customer with id {}", 123L);
    	
    	assertEquals(user.getDetails().getAddress(), DETAILS_ADDRESS);
    	assertNotNull(user);

    }

    @Test
    public void deleteUserTest() throws Exception {
    	
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
//    	UsersDto user = buildUsersDto();
    	
    	UserByIdRequest request = UserByIdRequest.builder()
    			.userId(USER_ID)
    			.build();
    	
		doNothing().when( templateFacade ).deleteUserById( request.getUserId() );
		
		templateFacade.deleteUserById( request.getUserId() );
		
		verify(templateFacade).deleteUserById( request.getUserId() );
    	
    }
    
//    @Test
//    public void deleteUserByIdTest() {
//    	
//    	USER_ID = 1L;
//    	
//    	UserParamsDto userId = new UserParamsDto();
//    	userId.setUserId(USER_ID);
//    	
//		doNothing().when( templateFacade ).deleteUser( userId );
//		
//		templateFacade.deleteUser( userId );
//		
//		verify(templateFacade).deleteUser( userId );
//    	
//    }
    
	@Test
	public void deleteUserExceptionTest() throws Exception{
		
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;
    	
    	UsersDto user = buildUsersDto();
    	
    	UserByIdRequest request = UserByIdRequest.builder()
    			.userId(USER_ID)
    			.build();
    	
		IllegalStateException illegalStateException = new IllegalStateException("");
				
		doThrow(illegalStateException).when( templateFacade ).deleteUserById( request.getUserId() );

		try{
			templateFacade.deleteUserById( request.getUserId() );
			fail("Should have thrown an EntityExistsException");
		}catch (Exception e) {
			assertSame(illegalStateException, e/* .getCause() */);
		}
		
		verify(templateFacade).deleteUserById( request.getUserId() );
		
	}
    
    private UsersDto buildUsersDto() {

    	Date dataNascita = null;
    	try {
    		dataNascita = new SimpleDateFormat("dd/MM/yyyy").parse(DETAILS_DATA_NASCITA);
    	} catch (ParseException e) {
    		System.out.println(e);
    	}

    	DetailsDto details = DetailsDto.builder()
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
    			.build();

    	GrantsDto grant = GrantsDto.builder()
    			.id(GRANT_ID)
    			.code("code")
    			.description("description")
    			.enable(true)
    			.build();

    	List<GrantsDto> grants = new ArrayList<GrantsDto>();

    	grants.add(grant);

    	RolesDto role = RolesDto.builder()
    			.id(ROLE_ID)
    			.code("code")
    			.description("description")
    			.enable(true)
    			.grantList(grants)
    			.build();

    	List<RolesDto> roles = new ArrayList<RolesDto>();

    	roles.add(role);

    	GroupsDto group = GroupsDto.builder()
    			.id(GROUP_ID)
    			.code("code")
    			.description("description")
    			.enable(true)
    			.roleList(roles)
    			.build();

//    	List<GroupsDto> groups = new ArrayList<GroupsDto>();
//
//    	groups.add(group);

    	UsersDto user = UsersDto.builder()
    			.id(USER_ID)
    			.username(USER_USERNAME)
    			.password(USER_PASSWORD)
    			.enable(true)
    			.details(details)
    			.groupId(GROUP_ID)
    			.build();

    	return user;

    }
    
//    // NOK CON L'H2 RITORNA 16 ELEMENTI
////    @Test
////    @Ignore
////    public void findMovimentiProspettoCassaByShopCodeRangeTest() throws Exception {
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
////    	MovimentiProspettoCassaRangeDto movimentiProspettoCassaRangeDto = service.findMovimentiProspettoCassaByShopCodeRange("801000", dateFrom, dateTo);
////
////    	checkAssert(movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto().size(), 4);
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
//    // NOK CON L'H2 RITORNA 16 ELEMENTI
//    @Test
//    @Ignore
//    public void findMovimentiProspettoCassaByShopCodeAndTerminalCodeRangeTest() throws Exception {
//
//    	Date dateFrom = null;
//    	Date dateTo = null;
//    	try {
//    		dateFrom = new SimpleDateFormat("yyyy-MM-dd").parse("2020-01-28");//("dd/MM/yyyy HH:mm:ss").parse("28/01/2020 10:00:00");
//    		dateTo = new SimpleDateFormat("yyyy-MM-dd").parse("2020-01-28");//("dd/MM/yyyy HH:mm:ss").parse("28/01/2020 10:00:00");
//    	} catch (ParseException e) {
//    		System.out.println(e);
//    	}
//
//    	MovimentiProspettoCassaRangeDto movimentiProspettoCassaRangeDto = service.findMovimentiProspettoCassaByShopCodeAndTerminalCodeRange("801000", "16", dateFrom, dateTo);
//
//    	checkAssert(movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto().size(), 3);
//    	
//    	for ( MovimentiProspettoCassaCurrentDto movimentiProspettoCassaCurrentDto : movimentiProspettoCassaRangeDto.getListaMovimentiProspettoCassaCurrentDto() ) {
//
//    		checkAssert(movimentiProspettoCassaCurrentDto.getListaMovimentiProspettoCassaDataScassettamentoDto().size(), 8);
//
//    		for ( MovimentiProspettoCassaDataScassettamentoDto dto : movimentiProspettoCassaCurrentDto.getListaMovimentiProspettoCassaDataScassettamentoDto() ) {
//    			assertNotEquals("SCASSETTAMENTO_FUORI_PROCEDURA", dto.getTipoEvento());
//    		}
//    	}
//
//    }

}
