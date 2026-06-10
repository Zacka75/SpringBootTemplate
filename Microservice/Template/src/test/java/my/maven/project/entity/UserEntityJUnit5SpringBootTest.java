package my.maven.project.entity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.sql.DataSource;
import javax.validation.ConstraintViolationException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestInstance;
//import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.condition.DisabledForJreRange;
//import org.junit.jupiter.api.condition.DisabledIf;
//import org.junit.jupiter.api.condition.DisabledIfEnvironmentVariable;
import org.junit.jupiter.api.condition.DisabledIfSystemProperty;
import org.junit.jupiter.api.condition.DisabledOnJre;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.EnabledForJreRange;
//import org.junit.jupiter.api.condition.EnabledIf;
//import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.junit.jupiter.api.condition.EnabledOnJre;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.JRE;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
//import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 31 Settembre 2022
 * 
 * https://junit.org/junit5/docs/current/user-guide/
 * JUnit 5 = JUnit Platform + JUnit Jupiter + JUnit Vintage
 * - JUnit Platform
 *   To be able to launch junit tests, IDEs, build tools or plugins need to include and extend platform APIs. It defines the TestEngine API for developing new 
 *   testing frameworks that runs on the platform.
 *   It also provides a Console Launcher to launch the platform from the command line and build plugins for Gradle and Maven.
 * - JUnit Jupiter
 *   It includes new programming and extension models for writing tests. It has all new junit annotations and TestEngine implementation to run tests written with 
 *   these annotations.
 * - JUnit Vintage
 *   It primary purpose is to support running JUnit 3 and JUnit 4 written tests on the JUnit 5 platform. It’s there are backward compatibility.
 * 
 * JUnit Jupiter
 * This module includes new programming and extension models for writing tests in JUnit 5. New annotations in comparison to JUnit 4 are:
 * 
 * @TestFactory – denotes a method that is a test factory for dynamic tests //  import org.junit.jupiter.api.TestFactory;
 * @DisplayName – defines custom display name for a test class or a test method
 * @Nested – denotes that the annotated class is a nested, non-static test class // import org.junit.jupiter.api.Nested; -> @Nested @DisplayName("after pushing an element") class AfterPushing {
 * @Tag – declares tags for filtering tests
 * @ExtendWith – it is used to register custom extensions
 * @BeforeEach – denotes that the annotated method will be executed before each test method (previously @Before)
 * @AfterEach – denotes that the annotated method will be executed after each test method (previously @After)
 * @BeforeAll – denotes that the annotated method will be executed before all test methods in the current class (previously @BeforeClass) - VUOLE I METODI STATICI A MENO CHE NON SI DIACHIARA L'ANNOTATION @TestInstance(Lifecycle.PER_CLASS)
 * @AfterAll – denotes that the annotated method will be executed after all test methods in the current class (previously @AfterClass)
 * @Disable – it is used to disable a test class or method (previously @Ignore)
 * 
 * @ResourceLock(value = SYSTEM_PROPERTIES, mode = READ_WRITE)
 * 
 * findAllUsersTest() throws java.lang.Exception] resulted in multiple TestDescriptors [org.junit.jupiter.engine.descriptor.TestMethodTestDescriptor, org.junit.jupiter.engine.descriptor.TestTemplateTestDescriptor]. This is typically the result of annotating a method with multiple competing annotations such as @Test, @RepeatedTest, @ParameterizedTest, @TestFactory, etc.
 * 
 * //* https://www.petrikainulainen.net/programming/spring-framework/integration-testing-of-spring-mvc-applications-forms/
 * //* 
 * //* IN FASE DI TEST HA DATO L'ECCEZIONE java.lang.NoClassDefFoundError: javax/servlet/jsp/jstl/core/Config
 * //* 
 * //* <dependency>
 * //   <groupId>javax.servlet</groupId>
 * //   <artifactId>jstl</artifactId>
 * //   <version>1.2</version>
 * //</dependency>
 * 
 * 
 * Write an Integration Test With @DataJpaTest
 * Spring Boot offers several annotations to test different parts of the application. To test our persistence layer and repositories, we can use the @DataJpaTest annotation
 * The @DataJpaTest annotation auto-configures beans for JPA-related components like our repositories. It also configures beans for things like a DataSource, JdbcTemplate, or TestEntityManager.
 * 
 * //@DisplayName("TEST WITH JUNIT JUPITER")
 * //@SuiteDisplayName("JUnit Platform Suite Demo") // NOK
 * 
 * @RunWith(org.springframework.test.context.junit4.SpringRunner.class)
 * //@RunWith(SpringJUnit4ClassRunner.class) // (SpringRunner.class) // JUnit 4
 * //@RunWith no longer exists; superseded by @ExtendWith.
 * //@ExtendWith(SpringExtension.class) // JUnit 5 - annotation to tell JUnit 5 to enable Spring support - As of Spring Boot 2.1, we no longer need to load the SpringExtension because it's included as a meta annotation in the Spring Boot test annotations like @DataJpaTest, @WebMvcTest, and @SpringBootTest. ( @JdbcTest )
 * //@ExtendWith(SpringJUnit4ClassRunner.class) // NOK
 * //@ExtendWith(RandomParametersExtension.class) // NOK
 * //@ExtendWith({ DatabaseExtension.class, WebServerExtension.class }) // NOK
 * //@Rule and @ClassRule no longer exist; superseded by @ExtendWith and @RegisterExtension
 * 
 * //@SelectPackages("example") // NOK
 * //@SelectClasses({AssertionTest.class, AssumptionTest.class, ExceptionTest.class}) // NOK
 * //@IncludePackages("com.howtodoinjava.junit5.examples.packageC") // NOK
 * //@ExcludeTags("PROD") // NOK
 * 
 * @SpringBootTest // java.lang.IllegalStateException: Configuration error: found multiple declarations of @BootstrapWith for test class [my.maven.project.repository.UserRepositoryJUnit5Tests]: [@org.springframework.test.context.BootstrapWith(value=org.springframework.boot.test.context.SpringBootTestContextBootstrapper.class), @org.springframework.test.context.BootstrapWith(value=org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTestContextBootstrapper.class)]
 * @SpringBootTest(classes = {DatasourceConfig.class, DataSourceH2ConfigTest.class})
 * 
 * @DataJpaTest // Spring @DataJpaTest is @Transactional by default. Transactional tests will roll back the changes after the test has been executed.
 * //@DataJpaTest(showSql = false)
 * //@DatabaseSetup("toDoData.xml") // import com.github.springtestdbunit.annotation.DatabaseSetup;
 * @ExpectedDatabase("toDoData.xml") // com.github.springtestdbunit.annotation.ExpectedDatabase;
 * //@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
 * //@Sql("classpath:data.sql") // ABILITATO IN CASO DI spring.jpa.hibernate.ddl-auto = create-drop PER POPOLARE MANUALMENTE LE TABELLE
 * //@Sql("classpath:sql/schema.sql") OPPURE @Sql({"sql/schema.sql", "sql/data.sql"}) // java.lang.NoSuchFieldError: DEFAULT_COMMENT_PREFIXES
 * //@SqlGroup 
 * //@TestPropertySource(properties = {
 * //        "spring.jpa.hibernate.ddl-auto=validate"
 * //})
 * //@TestExecutionListeners({
 * //    DependencyInjectionTestExecutionListener.class//,
 * //})
 * //@Import(JpaConfig.class)
 * //@ActiveProfiles({"test","mysql"}) // OPPURE @TestPropertySource(locations = "classpath:application-mysql.properties")
 * 
 * //@WebMvcTest(TemplateController.class) o (controllers = TemplateController.class)
 * //@WebAppConfiguration
 * ////@WebAppConfiguration("src/test/webapp")
 * ////@WebAppConfiguration("classpath:test-web-resources")
 * @AutoConfigureMockMvc -> PER RISOLVERE L'ERRORE: No qualifying bean of type 'org.springframework.test.web.servlet.MockMvc
 * @AutoConfigureMockMvc(printOnlyOnFailure = false) - org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
 * //@EnableWebMvc
 * @EnableAutoConfiguration(exclude=SecurityAutoConfiguration.class)
 * @AutoConfigureWebTestClient - org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient
 * 
 * @PropertySource("classpath:application-SpringBootTest.properties")
 * @ConditionalOnProperty(value="otpConfig", havingValue="production") -> @SpringBootTest(properties = ["spring.profiles.include=test"])
 * 
 * @ContextConfiguration(classes = { WebMvcConfig.class })
 * @SpringJUnitConfig(TestConfig.class)
 * 
 * //@SpringJUnitConfig(SpringJUnitConfigTest.Config.class) - org.springframework.test.context.junit.jupiter.SpringJUnitConfig
 * //@SpringJUnitWebConfig(SpringJUnitWebConfigIntegrationTest.Config.class)
 * 
 * //@TestMethodOrder(OrderAnnotation.class)
 * //@TestInstance(Lifecycle.PER_CLASS)
 * @TestConfiguration IN ALTERNATIVA E MAI INSIEME A @AutoConfigureWebTestClient
 * 
 * //@EnableJUnit4MigrationSupport // NOK
 * 
 * junit.framework.Assert.assertEquals(result.size(), 2); // CLASSE junit.framework.Assert DEPRECATA
 * 
 * @WebFluxTest - org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest
 * 
 */
@DataJpaTest
@DisplayName("TEST WITH JUNIT 5 JUPITER AND SPRING BOOT @DataJpaTest")
public class UserEntityJUnit5SpringBootTest {
	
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
	}
	
//  @Target(ElementType.METHOD)
//  @Retention(RetentionPolicy.RUNTIME)
//  @Test
//  @EnabledOnOs( OS.MAC )
//  @interface TestOnMac { }
    
//    @Test
    @DisplayName("FIND ALL USERS TEST")
//    @Disabled("EQUIVALENTE AD @Ignore")
//  @TestOnMac
    @EnabledOnOs({ OS.LINUX, OS.MAC })
    @DisabledOnOs( OS.WINDOWS )
    @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
    @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
    @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
////@EnabledIf("customCondition")
////@DisabledIf("customCondition")
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
    @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
    //  @EnabledIfEnvironmentVariable(named = "ENV", matches = "staging-server") // onlyOnStagingServer
    //  @DisabledIfEnvironmentVariable(named = "ENV", matches = ".*development.*") // notOnDeveloperWorkstation
    @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
    @Order(1)
    @Timeout(5) // Poll at most 5 seconds
//    @Timeout(value = 1000, unit = TimeUnit.MILLISECONDS) // fails if execution time exceeds 100 milliseconds
    @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")
    //  @EnabledIf("customCondition")
    //  @DisabledIf("customCondition")
//    @ParameterizedTest(name = "RICERCA UTENTE {0} ")
//    @NullSource // INSERISCE INOLTRE UN VALUE NULLO
//    @EmptySource // INSERISCE INOLTRE UN VALUE VUOTO
//    @NullAndEmptySource // INSERISCE INOLTRE UN VALUE NULLO ED UNO VUOTO
//    @ValueSource(ints = { 1, 2 })
//    @MethodSource("stringProvider")
//	  @CsvSource({
//	    "Jane, Doe, F, 1990-05-20",
//	    "John, Doe, M, 1990-10-22"
//	  })
//    @CsvFileSource(resources = "/two-column.csv", numLinesToSkip = 1)
//    @EnumSource(ChronoUnit.class)
//    @ValueSource(strings = { "racecar", "radar", "able was I ere I saw elba" })
    
//    @ParameterizedTest
//    @ValueSource(strings = { "01.01.2017", "31.12.2017" })
//    void testWithExplicitJavaTimeConverter(@JavaTimeConversionPattern("dd.MM.yyyy") LocalDate argument) {
//
//        assertEquals(2017, argument.getYear());
//    }
//
//    @ParameterizedTest(name = "{0} + {1} = {2}")
//    @CsvSource({
//    		"0,    1,   1",
//    		"1,    2,   3",
//    		"49,  51, 100",
//    		"1,  100, 101"
//    })
//    void add(int first, int second, int expectedResult) {
//    	
//    }  
    public void findAllUsersTest() throws Exception {
    	
//		Query query = entityManager.createQuery("SELECT U FROM Users U"); // USERS -> USERS IS NOT MAPPED
//		
//		@SuppressWarnings("unchecked")
//		List<Users> result1 = query.getResultList();
		
        TypedQuery<Users> typedQuery = entityManager.createQuery("SELECT U FROM Users U", Users.class);
        
        List<Users> result = typedQuery.getResultList();
	      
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
    
    @Test
    public void findAllUsersNamedTest() {

//		Query query = entityManager.createNamedQuery("Users.findAll");
//		
//		@SuppressWarnings("unchecked")
//		List<Users> result1 = query.getResultList();
		
        TypedQuery<Users> typedQuery = entityManager.createNamedQuery("Users.findAll", Users.class);
        
        List<Users> result = typedQuery.getResultList();
    	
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
    
    @Test
    public void findAllUsersNativeTest() {

//		Query query1 = entityManager.createNativeQuery("SELECT * FROM USERS");
//		
//		@SuppressWarnings("unchecked")
//		List<Users> result1 = query1.getResultList();
//		
//        @SuppressWarnings("unchecked")
//		TypedQuery<Users> typedQuery = (TypedQuery<Users>) entityManager.createNativeQuery("SELECT * FROM USERS", Users.class);
//        
//        List<Users> result2 = typedQuery.getResultList();
        
        Query query = entityManager.createNativeQuery("SELECT * FROM USERS", Users.class);
        
        @SuppressWarnings("unchecked")
		List<Users> result = query.getResultList();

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

    	Users result = entityManager.find(Users.class, userId);
		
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
    	
		Users result = testEntityManager.find(Users.class, userId);
		
		org.assertj.core.api.Assertions.assertThat(result).isNull();
		
		org.junit.Assert.assertNull(result);
		
		org.springframework.util.Assert.isNull(result, "message");
		
		org.junit.jupiter.api.Assertions.assertNull(result);
        
		org.modelmapper.internal.util.Assert.isNull(result);
    	
    }
    
    @Test
    public void findUserByIdTest() throws Exception {
    	
    	Users user = buildUser();
    	
    	org.junit.jupiter.api.Assertions.assertNull( user.getId() );

    	Users result = testEntityManager.persist(user);
    	
    	org.springframework.util.Assert.notNull(result, "message");
    	org.junit.jupiter.api.Assertions.assertNotNull( user.getId() );
    	org.assertj.core.api.Assertions.assertThat( user ).hasFieldOrPropertyWithValue("username", "username");

		Users result1 = testEntityManager.find(Users.class, result.getId());
		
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

    	Users result1 = testEntityManager.persist(user);
    	
    	org.junit.jupiter.api.Assertions.assertNotNull( user.getId() );
    	org.assertj.core.api.Assertions.assertThat( user ).hasFieldOrPropertyWithValue("username", "username");

		Users result = testEntityManager.find(Users.class, result1.getId());
		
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
		
        TypedQuery<Users> typedQuery = entityManager.createQuery("SELECT U FROM Users U", Users.class);
        
        List<Users> results = typedQuery.getResultList();
        org.assertj.core.api.Assertions.assertThat(results).hasSize(3).contains( result );
        
    }
    
    @Test
    public void createUserInvalidSessoTest() {

    	DETAILS_SESSO = "sesso";

    	Users user = buildUser();

    	org.junit.Assert.assertThrows(ConstraintViolationException.class, () -> { 
    		entityManager.persist(user);
    	});
    	
    	org.assertj.core.api.Assertions.assertThatExceptionOfType(ConstraintViolationException.class).isThrownBy(() -> {
    		entityManager.persist(user);
    	});
    	
    	org.junit.jupiter.api.Assertions.assertThrows(ConstraintViolationException.class, () -> { 
    		entityManager.persist(user);
	  	});

    }

    @ParameterizedTest(name = "UPDATE USER BY ID: {0} ")
    @ValueSource(longs = { 1L, 2L })
    public void updateUserTest(Long userId) {

    	DETAILS_ADDRESS = "New Address";

		Users user = testEntityManager.find(Users.class, userId);

    	user.getDetails().setAddress(DETAILS_ADDRESS);

    	Users result = testEntityManager.persist(user);
        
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

		Users user = testEntityManager.find(Users.class, userId);
    	
    	org.junit.Assert.assertNotNull( user );
    	org.junit.jupiter.api.Assertions.assertNotNull( user );
    	org.assertj.core.api.Assertions.assertThat( user ).isNotNull();
    	org.springframework.util.Assert.notNull(user, "message");
    	org.junit.jupiter.api.Assertions.assertNotNull( user );
    	org.modelmapper.internal.util.Assert.notNull( user );

    	testEntityManager.remove(user);

		Users result = testEntityManager.find(Users.class, userId);
    	
    	org.junit.jupiter.api.Assertions.assertEquals(result, null);
    	org.junit.Assert.assertEquals(result, null);
    	org.junit.jupiter.api.Assertions.assertEquals(result, null);
    	org.assertj.core.api.Assertions.assertThat(result).isEqualTo(null);
    	org.junit.jupiter.api.Assertions.assertEquals(result, null);
    	
    }  
    
    @ParameterizedTest(name = "DELETE USER ID: {0} ")
    @ValueSource(longs = { 3L })
    public void deleteUserNotExistTest(Long userId) {
    	
    	USER_ID = userId;
    	
    	Users user = buildUser();
    	
    	org.junit.Assert.assertThrows(IllegalArgumentException.class, () -> { 
    		testEntityManager.remove(user); // java.lang.IllegalArgumentException: Removing a detached instance my.maven.project.entity.Users
    	});
    	
    }
    
    @ParameterizedTest(name = "DELETE USER ID: {0} ")
    @ValueSource(longs = { 1L })
    public void deleteUserByIdTest(Long userId) {
    	
    	Users user = testEntityManager.find(Users.class, userId);
    	
    	testEntityManager.remove(user);
    	
    	Users result = testEntityManager.find(Users.class, userId);
    	
    	org.junit.Assert.assertThrows(NullPointerException.class, () -> { 
    		result.getUsername();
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
