package my.maven.project.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.condition.DisabledForJreRange;
import org.junit.jupiter.api.condition.DisabledIfSystemProperty;
import org.junit.jupiter.api.condition.DisabledOnJre;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.EnabledForJreRange;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.junit.jupiter.api.condition.EnabledOnJre;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.JRE;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.fasterxml.jackson.databind.ObjectMapper;

import my.maven.project.bean.dto.DetailsDto;
import my.maven.project.bean.dto.GrantsDto;
import my.maven.project.bean.dto.GroupsDto;
import my.maven.project.bean.dto.RolesDto;
import my.maven.project.bean.dto.UserParamsDto;
import my.maven.project.bean.dto.UsersDto;
import my.maven.project.config.TemplateConfig;
import my.maven.project.facade.TemplateFacade;

//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.test.context.support.WithAnonymousUser;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;

/**
 * 
 * @author andrea
 *
 */
//@WebMvcTest(TemplateController.class)
@WebMvcTest(controllers = TemplateController.class,
			excludeAutoConfiguration = SecurityAutoConfiguration.class, // turn off websecurity (authorisation)
			useDefaultFilters = false
)
// ALTERNATIVA ( https://github.com/spring-projects/spring-boot/issues/15061 ):
//@SpringBootTest
//@AutoConfigureMockMvc
//@EnableWebMvc

@Import(TemplateController.class)
@ContextConfiguration(classes = { TemplateConfig.class }) // , AbstractAnnotationConfigDispatcherServletInitializer.class
//@ContextConfiguration(classes = {DemoController.class, JwtProvider.class, JwtFilter.class})
//@WithMockUser
public class UserControllerMvcJUnit5JupiterSpringMockTest {
	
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
	private MockMvc mockMvc;
	
    @MockBean
    private TemplateFacade templateFacade;

//    @Autowired
//    private WebApplicationContext webApplicationContext;
    
//    @Autowired
//    private FilterChainProxy springSecurityFilterChain;
    
//    @Configuration
//    public static class MyTestConfiguration extends WebSecurityConfigurerAdapter {
//        @Override
//        protected void configure(HttpSecurity http) throws Exception {
//            http
//                    .authorizeRequests().antMatchers("/admin/**").hasRole("USER").and()
//                    .httpBasic();
//        }
//    }
    
    @BeforeEach
    void init() {
    	
//        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
//        viewResolver.setPrefix("/WEB-INF/");
//        viewResolver.setSuffix(".html");
        
//        MockitoAnnotations.initMocks(this); // DEPRECATO
      
//        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build(); // webApplicationContext E' NULL
//        mockMvc = MockMvcBuilders.standaloneSetup(TemplateController.class).build(); // NON VALORIZZA I @ModelAttribute
//        mockMvc = MockMvcBuilders.standaloneSetup(qrc).setViewResolvers(viewResolver).build();
//        mockMvc = MockMvcBuilders.standaloneSetup(qrc).build();

//        WebDataBinder webDataBinder = new WebDataBinder(ExampleEntity.class);
//        webDataBinder.registerCustomEditor(ExampleEntity.class, idEditorFactory.createEditor(ExampleEntity.class));
    	
//    	given(this.vehicles.findById(1L))
//    	.willReturn(Optional.of(Vehicle.builder().name("test").build()));
//
//    	given(this.vehicles.findById(2L))
//    	.willReturn(Optional.empty());
//
//    	given(this.vehicles.save(any(Vehicle.class)))
//    	.willReturn(Vehicle.builder().name("test").build());
//
//    	given(this.vehicles.findByBrandIn(anyList()))
//    	.willReturn(
//    			Arrays.asList(
//    					Vehicle.builder().name("test").brand(Brand.FORD).build(),
//    					Vehicle.builder().name("toyota").brand(Brand.TOYOTA).build()
//    					)
//    			);
//
//    	doNothing().when(this.vehicles).delete(any(Vehicle.class));

    }
    
    @BeforeAll // VUOLE I METODI STATICI A MENO CHE NON SI DIACHIARA L'ANNOTATION @TestInstance(Lifecycle.PER_CLASS)
    static void initAll() {
    	
    }
    
    @DisplayName("FIND ALL USERS TEST")
    @EnabledOnOs({ OS.LINUX, OS.MAC })
    @DisabledOnOs( OS.WINDOWS )
    @EnabledOnJre({ JRE.JAVA_8, JRE.JAVA_9 })
    @EnabledForJreRange(min = JRE.JAVA_8, max = JRE.JAVA_11) // fromJava9to11 - (min = JRE.JAVA_9) // fromJava9toCurrentJavaFeatureNumber - (max = JRE.JAVA_11) // fromJava8To11
    @DisabledOnJre(JRE.JAVA_10) // notFromJava9to11
    @DisabledForJreRange(min = JRE.JAVA_9) // notFromJava9toCurrentJavaFeatureNumber - (min = JRE.JAVA_9, max = JRE.JAVA_11) // notFromJava8to11
    @EnabledIfSystemProperty(named = "os.arch", matches = ".*64.*") // onlyOn64BitArchitectures
    @DisabledIfSystemProperty(named = "ci-server", matches = "true") // notOnCiServer
    @Tag("DEV") // EX @Category @Tag("COL") @Tag("PROD")
    @Order(1)
    @Timeout(5) // Poll at most 5 seconds
    @RepeatedTest(1) // (value = 40, name = "#{displayName} {currentRepetition}/{totalRepetitions}")
//    @WithMockUser("diffblue")
    public void findAllUsersTest() throws Exception {

        mockMvc.perform(
        				get("/template/findAllUsers")
        				.contentType(MediaType.APPLICATION_JSON)
        				.accept(MediaType.APPLICATION_JSON)
//        				.header(AUTH_HEADER, getAuthorizationHeader())
//        				.header("authorization", "Bearer " + jwtHeader())
//        				.with(anonymous())
//        				.with(user("admin").password("pass").roles("USER","ADMIN"))
//        				.with(SecurityMockMvcRequestPostProcessors.user("diffblue"))
//        				.with(SecurityMockMvcRequestPostProcessors.jwt())
//        				.with(SecurityMockMvcRequestPostProcessors.jwt().jwt(builder -> builder
//        				        .claim("email", "info@diffblue.com")
//        				        .claim("custom_claim", "value42")
//        				        .claim("preferred_username", "duke")        )
//        					 )
//        				.with(SecurityMockMvcRequestPostProcessors.jwt().authorities(new SimpleGrantedAuthority("ROLE_USER")))
        			   )
               .andExpect(status().isOk()
//             .andExpect(MockMvcResultMatchers.view().name("index")
//               .andExpect(status().isUnauthorized())
            );
        
    }
    
//    @Test
//    @WithAnonymousUser
//    void givenRequestIsAnonymous_whenGetSecuredMethod_thenUnauthorized() throws Exception {
//    	mockMvc.perform(get("/template/findAllUsers"))
//            .andExpect(status().isUnauthorized());
//    }
    
//    private String jwtHeader() {
//        String authorities = Set.of(SecurityUtils.convertToAuthority(Role.USER.name())).stream()
//                .map(GrantedAuthority::getAuthority)
//                .collect(Collectors.joining(","));
//
//        return Jwts.builder()
//                .setSubject("USERNAME")
//                .claim("roles", authorities)
//                .claim("userId", USER_ID)
//                .setExpiration(new Date(System.currentTimeMillis() + JWT_EXPIRATION_IN_MS))
//                .signWith(SignatureAlgorithm.HS512, JWT_SECRET)
//                .compact();
//    }
    
    @ParameterizedTest(name = "RICERCA UTENTE {0} ")
//    @NullSource // INSERISCE INOLTRE UN VALUE NULLO
//    @EmptySource // INSERISCE INOLTRE UN VALUE VUOTO
//    @NullAndEmptySource // INSERISCE INOLTRE UN VALUE NULLO ED UNO VUOTO
    @ValueSource(ints = { 1, 2 })
    @Order(2)
    @Timeout(value = 1000, unit = TimeUnit.MILLISECONDS) // fails if execution time exceeds 100 milliseconds
	public void findUserByIdTest(long idUser) throws Exception {
	    
  	    UserParamsDto userParamsDto = new UserParamsDto();
  	    userParamsDto.setUserId( 1L );
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userParamsDto);
  	    
  	    MockHttpServletRequestBuilder request = get("/template/findUserById")

  	    		.accept(MediaType.APPLICATION_JSON)  	    		
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson)
		        
//		        .requestAttr("userParamsDto", userParamsDto)
//		        
//		        .param("userDtoStr", "456") // IN CASO DI /* @PathVariable("userDtoStr") DA 500 AI TEST */ , String userDtoStr
//		        .flashAttr("userParamsDto", userParamsDto) // IN CASO DI @ModelAttribute NEI PARAMETRI DEL METODO
//		        .sessionAttr("userParamsDto", userParamsDto)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isOk() )
           .andExpect( status().is(200) )
           .andExpect( status().is2xxSuccessful() )
//  		   .andExpect(view().name("index"))
//  	       .andExpect( MockMvcResultMatchers.redirectedUrl("/findAllUsers") ) // .andExpect( redirectedUrl("/") 
//  	       .andExpect( MockMvcResultMatchers.forwardedUrl("/WEB-INF/jsp/todo/add.jsp") )
  		   .andExpect( MockMvcResultMatchers.content().contentType("application/json;charset=UTF-8") )
//  		   .andExpect( MockMvcResultMatchers.jsonPath("$.username").value("Hello World!!!") ) // (MockMvcResultMatchers.jsonPath("$.username").value("firstName2"))
//	           .andExpect( MockMvcResultMatchers.flash().attribute("command", hasProperty("textField", equalTo("foobar") /*isEmptyOrNullString()*/ )))
//  	       .andExpect( MockMvcResultMatchers.model().attribute("command", hasProperty("textField", isEmptyOrNullString() ))) // model().attributeHasFieldErrors
//  	       .andExpect( MockMvcResultMatchers.model().attributeExists("todo") )
//  	       .andExpect( MockMvcResultMatchers.model().attribute("readTerminalFilter", any(ReadTerminalFilter.class)))
  	       
  	       .andReturn()
  		   ;
	    
	}
    
//    @ParameterizedTest
//    @NullSource
//    @EmptySource
//    @NullAndEmptySource
//    @MethodSource("stringProvider")
//    @CsvSource({
//        "Jane, Doe, F, 1990-05-20",
//        "John, Doe, M, 1990-10-22"
//    })
//    @CsvFileSource(resources = "/two-column.csv", numLinesToSkip = 1)
//    @EnumSource(ChronoUnit.class)
//    @ValueSource(strings = { "racecar", "radar", "able was I ere I saw elba" })
//    @Disabled
//    void palindromes(String candidate) {
////        assertTrue(StringUtils.isPalindrome(candidate));
//    }
//    
//    @ParameterizedTest
//    @ValueSource(strings = { "01.01.2017", "31.12.2017" })
//    @Disabled
//    void testWithExplicitJavaTimeConverter(
//            @JavaTimeConversionPattern("dd.MM.yyyy") LocalDate argument) {
//
//        assertEquals(2017, argument.getYear());
//    }
//    
//	@ParameterizedTest(name = "{0} + {1} = {2}")
//	@CsvSource({
//			"0,    1,   1",
//			"1,    2,   3",
//			"49,  51, 100",
//			"1,  100, 101"
//	})
//	@Disabled
//	void add(int first, int second, int expectedResult) {
//		
//	}
    
    /**
     * MockHttpServletRequest:
     *       HTTP Method = POST
     *       Request URI = /createUser
     *        Parameters = {}
     *           Headers = [Content-Type:"application/json;charset=UTF-8", Accept:"application/json"]
     *              Body = {"id":null,"username":"username","password":"password","enable":true,"details":{"id":null,"name":"name","surname":"surname","dataNascita":948754800000,"eta":45,"sesso":"M","cf":"cf","address":"address","phoneNumber":"phoneNumber","email":"qwerty@asdfgh.com"},"groupList":[{"id":null,"code":"code","description":"description","enable":true,"roleList":[{"id":null,"code":"code","description":"description","enable":true,"grantList":[{"id":null,"code":"code","description":"description","enable":true}]}]}],"gruppoSelezionatoStr":null,"gruppiSelezionatiStr":null,"gruppoSelezionato":null,"gruppiSelezionati":null}
     *     Session Attrs = {}
     * 
     * Handler:
     *              Type = my.maven.project.controller.UserControllerMvc
     *            Method = my.maven.project.controller.UserControllerMvc#createUser(UsersDto, BindingResult, Model, ModelMap, RedirectAttributes, HttpSession, Locale)
     * 
     * Async:
     *     Async started = false
     *      Async result = null
     * 
     * Resolved Exception:
     *              Type = null
     * 
     * ModelAndView:
     *         View name = redirect:/findAllUsers
     *              View = null
     *             Model = null
     * 
     * FlashMap:
     *        Attributes = null
     * 
     * MockHttpServletResponse:
     *            Status = 302
     *     Error message = null
     *           Headers = [Content-Language:"en", Location:"/findAllUsers"]
     *      Content type = null
     *              Body = 
     *     Forwarded URL = null
     *    Redirected URL = /findAllUsers
     *           Cookies = []
     *           
     * @throws Exception
     */
    @Test
//    @Ignore
    public void createUserOKTest() throws Exception {
    	
  	    UsersDto userDto = buildUsersDto();
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userDto);


    	RequestBuilder request = post("/template/createUser")

    	  	    		.contentType(MediaType.APPLICATION_JSON)
    			        .content(requestJson)
    			        
    			        .requestAttr("userDto", userDto)
    			        
    			        .param("userDtoStr", "456") // IN CASO DI /* @PathVariable("userDtoStr") DA 500 AI TEST */ , String userDtoStr
    			        .flashAttr("userDto", userDto) // IN CASO DI @ModelAttribute NEI PARAMETRI DEL METODO
    			        .sessionAttr("userDto", userDto)

    			       ;

    	MvcResult result = mockMvc.perform( request )

    	       .andDo(MockMvcResultHandlers.print())  // .andDo(print()) 
    	       
    	       .andExpect( status().isOk() )
    	
//    		   .andExpect( status().is3xxRedirection() )
//    	
//    	       .andExpect( MockMvcResultMatchers.redirectedUrl("/findAllUsers") ) // .andExpect( redirectedUrl("/") 
    	       
    	       .andReturn()
    		   ;
    	
//    	FlashMap flashMap = result.getFlashMap(); -> .sessionAttrs(flashMap)
    	
//    	TodoItem item = (TodoItem) result.getModelAndView().getModel().get("todo");
    	
    }
    
    @Test
//    @Ignore
    public void updateUserTest() throws Exception {
    	
    	DETAILS_ID = 1L;
    	GRANT_ID = 1L;
    	ROLE_ID = 1L;
    	GROUP_ID = 1L;
    	USER_ID = 1L;

    	DETAILS_ADDRESS = "New Address";
  	
  	    UsersDto userDto = buildUsersDto();
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userDto);

  	    MockHttpServletRequestBuilder request = put("/template/updateUser")
//  	    MockHttpServletRequestBuilder request = put("/updateUser/userDto/{userDto}", userDto)
  	    
  	    		.contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson)
		        
		        .requestAttr("userDto", userDto)
		        
		        .param("userDtoStr", "456") // IN CASO DI /* @PathVariable("userDtoStr") DA 500 AI TEST */ , String userDtoStr
		        .flashAttr("userDto", userDto) // IN CASO DI @ModelAttribute NEI PARAMETRI DEL METODO
		        .sessionAttr("userDto", userDto)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) // NON PUO' CONVERTIRE IN ResultActions

  	       .andDo(MockMvcResultHandlers.print())  // .andDo(print()) 
  	
           .andExpect( status().isOk() )
//  	       .andExpect( status().is2xxSuccessful() )
//  		   .andExpect( status().is3xxRedirection() )
//	           .andExpect( status().isBadRequest() ) // = 400
//  	       .andExpect( status().isAccepted() ) // = 202
//  	       .andExpect( status().is(302) ) // .is(200)
//		       .andExpect( status().isUnauthorized() )
  	
//  		   .andExpect(view().name("index"))
//  	       .andExpect( MockMvcResultMatchers.redirectedUrl("/findAllUsers") ) // .andExpect( redirectedUrl("/") 
//  	       .andExpect( MockMvcResultMatchers.forwardedUrl("/WEB-INF/jsp/todo/add.jsp") )
//  		   .andExpect( MockMvcResultMatchers.content().contentType("application/json;charset=UTF-8") )
//  		   .andExpect( MockMvcResultMatchers.jsonPath("$.username").value("Hello World!!!") ) // (MockMvcResultMatchers.jsonPath("$.username").value("firstName2"))
//	           .andExpect( MockMvcResultMatchers.flash().attribute("command", hasProperty("textField", equalTo("foobar") /*isEmptyOrNullString()*/ )))
//  	       .andExpect( MockMvcResultMatchers.model().attribute("command", hasProperty("textField", isEmptyOrNullString() ))) // model().attributeHasFieldErrors
//  	       .andExpect( MockMvcResultMatchers.model().attributeExists("todo") )
//  	       .andExpect( MockMvcResultMatchers.model().attribute("readTerminalFilter", any(ReadTerminalFilter.class)))
  	       
  	       .andReturn()
  		   ;
  	
//  	FlashMap flashMap = result.getFlashMap(); -> .sessionAttrs(flashMap)
  	
//  	TodoItem item = (TodoItem) result.getModelAndView().getModel().get("todo");
  	
  }
    
    @Test
//    @Ignore
    public void deleteUserTest() throws Exception {
  	    
  	    UserParamsDto userParamsDto = new UserParamsDto();
  	    userParamsDto.setUserId( 1L );
  	    
//  	    UsersDto userDto = buildUsersDto();
  	    
  	    ObjectMapper mapper = new ObjectMapper();
  	    String requestJson = mapper.writeValueAsString(userParamsDto);

  	    MockHttpServletRequestBuilder request = delete("/template/deleteUser")

		        .flashAttr("userParamsDto", userParamsDto) // IN CASO DI @ModelAttribute NEI PARAMETRI DEL METODO
  	    		
		        .contentType(MediaType.APPLICATION_JSON)
		        .content(requestJson)
		        
		        .requestAttr("userParamsDto", userParamsDto)
		        
		        .param("userDtoStr", "456") // IN CASO DI /* @PathVariable("userDtoStr") DA 500 AI TEST */ , String userDtoStr
		        .flashAttr("userParamsDto", userParamsDto) // IN CASO DI @ModelAttribute NEI PARAMETRI DEL METODO
		        .sessionAttr("userParamsDto", userParamsDto)
  			        
		;

  	    MvcResult result = mockMvc.perform( request ) 

  	       .andDo(MockMvcResultHandlers.print()) 
  	
           .andExpect( status().isNoContent() )
  	
//  		   .andExpect(view().name("index"))
//  	       .andExpect( MockMvcResultMatchers.redirectedUrl("/findAllUsers") ) // .andExpect( redirectedUrl("/") 
//  	       .andExpect( MockMvcResultMatchers.forwardedUrl("/WEB-INF/jsp/todo/add.jsp") )
//  		   .andExpect( MockMvcResultMatchers.content().contentType("application/json;charset=UTF-8") )
//  		   .andExpect( MockMvcResultMatchers.jsonPath("$.username").value("Hello World!!!") ) // (MockMvcResultMatchers.jsonPath("$.username").value("firstName2"))
//	           .andExpect( MockMvcResultMatchers.flash().attribute("command", hasProperty("textField", equalTo("foobar") /*isEmptyOrNullString()*/ )))
//  	       .andExpect( MockMvcResultMatchers.model().attribute("command", hasProperty("textField", isEmptyOrNullString() ))) // model().attributeHasFieldErrors
//  	       .andExpect( MockMvcResultMatchers.model().attributeExists("todo") )
//  	       .andExpect( MockMvcResultMatchers.model().attribute("readTerminalFilter", any(ReadTerminalFilter.class)))
  	       
  	       .andReturn()
  		   ;
  	
//  	    FlashMap flashMap = result.getFlashMap(); //-> .sessionAttrs(flashMap)
  	
//  	    TodoItem item = (TodoItem) result.getModelAndView().getModel().get("todo");
  	
    }
    
    
//    @TempDir
//    static Path sharedTempDir;
//
//    @Test
//    @Disabled
//    void writeItemsToFile() throws IOException {
////        Path file = sharedTempDir.resolve("test.txt");
//
////        new ListWriter(file).write("a", "b", "c");
////
////        assertEquals(singletonList("a,b,c"), Files.readAllLines(file));
//    }
//
//    @Test
//    @Disabled
//    void anotherTestThatUsesTheSameTempDir() {
//        // use sharedTempDir
//    }
    
    
//  @TestFactory
//  public Stream<DynamicTest> translateDynamicTestsFromStream() {
//      return in.stream()
//        .map(word ->
//            DynamicTest.dynamicTest("Test translate " + word, () -> {
//              int id = in.indexOf(word);
//              assertEquals(out.get(id), translate(word));
//            })
//      );
//  }
    
    @AfterEach
    void tearDown() {
    }

    @AfterAll
    static void tearDownAll() {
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
    
    @Test
//    @Disabled
//  @DisplayName("testListQuoteRequests().. Test should pass")
//  @ExpectedDatabase("toDoData.xml") // com.github.springtestdbunit.annotation.ExpectedDatabase;
    public void templateTest() throws Exception {
  	
  	    UsersDto userDto = buildUsersDto();

//  	ObjectMapper mapper = new ObjectMapper();
//  	mapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
//  	ObjectWriter ow = mapper.writer().withDefaultPrettyPrinter();
//  	String requestJson = ow.writeValueAsString(userDto);

//  	String requestJson = mapper.writeValueAsString(userDto);
  	
//  	    RequestBuilder request = post("/createUser")
  	    MockHttpServletRequestBuilder request = get("/template/findAllUsers") //post("/createUser")
  	    		
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON)
  			
//  					MockMvcRequestBuilders.put("/employees/{id}", 2)
//  					MockMvcRequestBuilders.delete("/employees/{id}", 1)
  					
//  					.contentType(MediaType.APPLICATION_JSON)
//  			        .contentType(MediaType.MULTIPART_MIXED)
//  			        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
//  			        .contentType("application/json;charset=UTF-8") // "application/json")
  			        
//  			        .content(requestJson)
//  			        .content( new ObjectMapper().writeValueAsString( userDto ))
//  			        .contentType(MediaType.APPLICATION_JSON)
  			        
//  			        .accept(MediaType.APPLICATION_JSON)
  			
//  			        .requestAttr("userDto", new UsersDto())
  			
//  			        .param("userDtoStr", userDto.getUsername()) // /* @PathVariable("userDtoStr") DA 500 AI TEST */ , String userDtoStr
//  			        .flashAttr("userDto", userDto) // IN CASO DI @ModelAttribute NEI PARAMETRI DEL METODO
//  			        .sessionAttr("userDto", userDto)
  			        
//  			        .with(csrf())
  			       ;

  	    MvcResult result = mockMvc.perform( request ) // NON PUO' CONVERTIRE IN ResultActions

  	       .andDo(MockMvcResultHandlers.print())  // .andDo(print()) 
  	
           .andExpect(status().isOk() )
//  	       .andExpect( status().is2xxSuccessful() )
//  		   .andExpect( status().is3xxRedirection() )
//	           .andExpect( status().isBadRequest() ) // = 400
//  	       .andExpect( status().isAccepted() ) // = 202
//  	       .andExpect( status().is(302) ) // .is(200)
//		       .andExpect( status().isUnauthorized() )
  	
//  		   .andExpect(view().name("index"))
//  	       .andExpect( MockMvcResultMatchers.redirectedUrl("/findAllUsers") ) // .andExpect( redirectedUrl("/") 
//  	       .andExpect( MockMvcResultMatchers.forwardedUrl("/WEB-INF/jsp/todo/add.jsp") )
//  		   .andExpect( MockMvcResultMatchers.content().contentType("application/json;charset=UTF-8") )
//  		   .andExpect( MockMvcResultMatchers.jsonPath("$.username").value("Hello World!!!") ) // (MockMvcResultMatchers.jsonPath("$.username").value("firstName2"))
//	           .andExpect( MockMvcResultMatchers.flash().attribute("command", hasProperty("textField", equalTo("foobar") /*isEmptyOrNullString()*/ )))
//  	       .andExpect( MockMvcResultMatchers.model().attribute("command", hasProperty("textField", isEmptyOrNullString() ))) // model().attributeHasFieldErrors
//  	       .andExpect( MockMvcResultMatchers.model().attributeExists("todo") )
//  	       .andExpect( MockMvcResultMatchers.model().attribute("readTerminalFilter", any(ReadTerminalFilter.class)))
  	       
  	       .andReturn()
  		   ;
  	
//  	FlashMap flashMap = result.getFlashMap(); -> .sessionAttrs(flashMap)
  	
//  	TodoItem item = (TodoItem) result.getModelAndView().getModel().get("todo");
  	
    }
    
    
//  import static org.junit.jupiter.api.Assertions.assertEquals;
//  import static org.junit.jupiter.api.Assertions.assertFalse;
//  import static org.junit.jupiter.api.Assertions.assertThrows;
//  import static org.junit.jupiter.api.Assertions.assertTrue;
//
//  import java.util.EmptyStackException;
//  import java.util.Stack;
//
//  import org.junit.jupiter.api.BeforeEach;
//  import org.junit.jupiter.api.DisplayName;
//  import org.junit.jupiter.api.Nested;
//  import org.junit.jupiter.api.Test;
//
//  @DisplayName("A stack")
//  class TestingAStackDemo {
//
//      Stack<Object> stack;
//
//      @Test
//      @DisplayName("is instantiated with new Stack()")
//      void isInstantiatedWithNew() {
//          new Stack<>();
//      }
//
//      @Nested
//      @DisplayName("when new")
//      class WhenNew {
//
//          @BeforeEach
//          void createNewStack() {
//              stack = new Stack<>();
//          }
//
//          @Test
//          @DisplayName("is empty")
//          void isEmpty() {
//              assertTrue(stack.isEmpty());
//          }
//
//          @Test
//          @DisplayName("throws EmptyStackException when popped")
//          void throwsExceptionWhenPopped() {
//              assertThrows(EmptyStackException.class, stack::pop);
//          }
//
//          @Test
//          @DisplayName("throws EmptyStackException when peeked")
//          void throwsExceptionWhenPeeked() {
//              assertThrows(EmptyStackException.class, stack::peek);
//          }
//
//          @Nested
//          @DisplayName("after pushing an element")
//          class AfterPushing {
//
//              String anElement = "an element";
//
//              @BeforeEach
//              void pushAnElement() {
//                  stack.push(anElement);
//              }
//
//              @Test
//              @DisplayName("it is no longer empty")
//              void isNotEmpty() {
//                  assertFalse(stack.isEmpty());
//              }
//
//              @Test
//              @DisplayName("returns the element when popped and is empty")
//              void returnElementWhenPopped() {
//                  assertEquals(anElement, stack.pop());
//                  assertTrue(stack.isEmpty());
//              }
//
//              @Test
//              @DisplayName("returns the element when peeked but remains not empty")
//              void returnElementWhenPeeked() {
//                  assertEquals(anElement, stack.peek());
//                  assertFalse(stack.isEmpty());
//              }
//          }
//      }
//  }
  
  
//  import static example.util.StringUtils.isPalindrome;
//  import static org.junit.jupiter.api.Assertions.assertEquals;
//  import static org.junit.jupiter.api.Assertions.assertFalse;
//  import static org.junit.jupiter.api.Assertions.assertNotNull;
//  import static org.junit.jupiter.api.Assertions.assertTrue;
//  import static org.junit.jupiter.api.DynamicContainer.dynamicContainer;
//  import static org.junit.jupiter.api.DynamicTest.dynamicTest;
//
//  import java.util.Arrays;
//  import java.util.Collection;
//  import java.util.Iterator;
//  import java.util.List;
//  import java.util.Random;
//  import java.util.function.Function;
//  import java.util.stream.IntStream;
//  import java.util.stream.Stream;
//
//  import example.util.Calculator;
//
//  import org.junit.jupiter.api.DynamicNode;
//  import org.junit.jupiter.api.DynamicTest;
//  import org.junit.jupiter.api.Tag;
//  import org.junit.jupiter.api.TestFactory;
//  import org.junit.jupiter.api.function.ThrowingConsumer;
//
//  class DynamicTestsDemo {
//
//      private final Calculator calculator = new Calculator();
//
//      // This will result in a JUnitException!
//      @TestFactory
//      List<String> dynamicTestsWithInvalidReturnType() {
//          return Arrays.asList("Hello");
//      }
//
//      @TestFactory
//      Collection<DynamicTest> dynamicTestsFromCollection() {
//          return Arrays.asList(
//              dynamicTest("1st dynamic test", () -> assertTrue(isPalindrome("madam"))),
//              dynamicTest("2nd dynamic test", () -> assertEquals(4, calculator.multiply(2, 2)))
//          );
//      }
//
//      @TestFactory
//      Iterable<DynamicTest> dynamicTestsFromIterable() {
//          return Arrays.asList(
//              dynamicTest("3rd dynamic test", () -> assertTrue(isPalindrome("madam"))),
//              dynamicTest("4th dynamic test", () -> assertEquals(4, calculator.multiply(2, 2)))
//          );
//      }
//
//      @TestFactory
//      Iterator<DynamicTest> dynamicTestsFromIterator() {
//          return Arrays.asList(
//              dynamicTest("5th dynamic test", () -> assertTrue(isPalindrome("madam"))),
//              dynamicTest("6th dynamic test", () -> assertEquals(4, calculator.multiply(2, 2)))
//          ).iterator();
//      }
//
//      @TestFactory
//      DynamicTest[] dynamicTestsFromArray() {
//          return new DynamicTest[] {
//              dynamicTest("7th dynamic test", () -> assertTrue(isPalindrome("madam"))),
//              dynamicTest("8th dynamic test", () -> assertEquals(4, calculator.multiply(2, 2)))
//          };
//      }
//
//      @TestFactory
//      Stream<DynamicTest> dynamicTestsFromStream() {
//          return Stream.of("racecar", "radar", "mom", "dad")
//              .map(text -> dynamicTest(text, () -> assertTrue(isPalindrome(text))));
//      }
//
//      @TestFactory
//      Stream<DynamicTest> dynamicTestsFromIntStream() {
//          // Generates tests for the first 10 even integers.
//          return IntStream.iterate(0, n -> n + 2).limit(10)
//              .mapToObj(n -> dynamicTest("test" + n, () -> assertTrue(n % 2 == 0)));
//      }
//
//      @TestFactory
//      Stream<DynamicTest> generateRandomNumberOfTestsFromIterator() {
//
//          // Generates random positive integers between 0 and 100 until
//          // a number evenly divisible by 7 is encountered.
//          Iterator<Integer> inputGenerator = new Iterator<Integer>() {
//
//              Random random = new Random();
//              int current;
//
//              @Override
//              public boolean hasNext() {
//                  current = random.nextInt(100);
//                  return current % 7 != 0;
//              }
//
//              @Override
//              public Integer next() {
//                  return current;
//              }
//          };
//
//          // Generates display names like: input:5, input:37, input:85, etc.
//          Function<Integer, String> displayNameGenerator = (input) -> "input:" + input;
//
//          // Executes tests based on the current input value.
//          ThrowingConsumer<Integer> testExecutor = (input) -> assertTrue(input % 7 != 0);
//
//          // Returns a stream of dynamic tests.
//          return DynamicTest.stream(inputGenerator, displayNameGenerator, testExecutor);
//      }
//
//      @TestFactory
//      Stream<DynamicTest> dynamicTestsFromStreamFactoryMethod() {
//          // Stream of palindromes to check
//          Stream<String> inputStream = Stream.of("racecar", "radar", "mom", "dad");
//
//          // Generates display names like: racecar is a palindrome
//          Function<String, String> displayNameGenerator = text -> text + " is a palindrome";
//
//          // Executes tests based on the current input value.
//          ThrowingConsumer<String> testExecutor = text -> assertTrue(isPalindrome(text));
//
//          // Returns a stream of dynamic tests.
//          return DynamicTest.stream(inputStream, displayNameGenerator, testExecutor);
//      }
//
//      @TestFactory
//      Stream<DynamicNode> dynamicTestsWithContainers() {
//          return Stream.of("A", "B", "C")
//              .map(input -> dynamicContainer("Container " + input, Stream.of(
//                  dynamicTest("not null", () -> assertNotNull(input)),
//                  dynamicContainer("properties", Stream.of(
//                      dynamicTest("length > 0", () -> assertTrue(input.length() > 0)),
//                      dynamicTest("not empty", () -> assertFalse(input.isEmpty()))
//                  ))
//              )));
//      }
//
//      @TestFactory
//      DynamicNode dynamicNodeSingleTest() {
//          return dynamicTest("'pop' is a palindrome", () -> assertTrue(isPalindrome("pop")));
//      }
//
//      @TestFactory
//      DynamicNode dynamicNodeSingleContainer() {
//          return dynamicContainer("palindromes",
//              Stream.of("racecar", "radar", "mom", "dad")
//                  .map(text -> dynamicTest(text, () -> assertTrue(isPalindrome(text)))
//          ));
//      }
//
//  }
  
//  @Execution(CONCURRENT)
//  class SharedResourcesDemo {
//
//      private Properties backup;
//
//      @BeforeEach
//      void backup() {
//          backup = new Properties();
//          backup.putAll(System.getProperties());
//      }
//
//      @AfterEach
//      void restore() {
//          System.setProperties(backup);
//      }
//
//      @Test
//      @ResourceLock(value = SYSTEM_PROPERTIES, mode = READ)
//      void customPropertyIsNotSetByDefault() {
//          assertNull(System.getProperty("my.prop"));
//      }
//
//      @Test
//      @ResourceLock(value = SYSTEM_PROPERTIES, mode = READ_WRITE)
//      void canSetCustomPropertyToApple() {
//          System.setProperty("my.prop", "apple");
//          assertEquals("apple", System.getProperty("my.prop"));
//      }
//
//      @Test
//      @ResourceLock(value = SYSTEM_PROPERTIES, mode = READ_WRITE)
//      void canSetCustomPropertyToBanana() {
//          System.setProperty("my.prop", "banana");
//          assertEquals("banana", System.getProperty("my.prop"));
//      }
//
//  }

}
