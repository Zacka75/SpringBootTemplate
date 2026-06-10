//package my.maven.project.cluster.config;
//
//import my.maven.project.cluster.controller.ClusterController;
//
//import org.springdoc.core.GroupedOpenApi;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.Configuration;
////import springfox.documentation.builders.PathSelectors;
////import springfox.documentation.builders.RequestHandlerSelectors;
////import springfox.documentation.service.ApiInfo;
////import springfox.documentation.service.Contact;
////import springfox.documentation.spi.DocumentationType;
////import springfox.documentation.spring.web.plugins.Docket;
////import springfox.documentation.swagger2.annotations.EnableSwagger2;
//
//import io.swagger.v3.oas.models.OpenAPI;
//import io.swagger.v3.oas.models.info.Contact;
//import io.swagger.v3.oas.models.info.Info;
//
//import java.util.Collections;
//
///**
// * 
// * @author by Andrea Zaccanti
// * Date 22 Aprile 2022
// * 
// */
////@EnableSwagger2
//@Configuration
////@ComponentScan(basePackageClasses = {ClusterController.class})
//public class Swagger3Config {
//	
//    @Bean
//    public OpenAPI openAPI() {
//    	Map<String, Object> extensions = new HashMap<String, Object>();
////    	extensions.put("Compilazione", "Andrea Zaccanti");
////    	extensions.put("Approvazione", "Andrea Taverna");
////    	extensions.put("Ultima modifica", "25 Novembre 2022");
//    	Contact contact = new Contact();
//    	contact.addExtension("Compilazione", "Andrea Zaccanti");
//    	contact.addExtension31("Approvazione", "Andrea Taverna");
//    	contact.email("andrea.zaccanti@linearsystem.it");
//      contact.email(""); // SFORMATTA LA TERZA PAGINA abstract E OLTRE A NON SCRIVERE L'EMAIL, NON SCRIVE NEANCHE LA VERSIONE
//      contact.email(null); // NON SCRIVE L'EMAIL NE LA VERSIONE
//    	contact.email("------------------------------ Compilazione: Andrea Zaccanti ------------------------------ "
//    			    + "------------------------------ Approvazione: Andrea Taverna ------------------------------ "
//    			    + "------------------------------ Ultima modifica: 25 Novembre 2022 -----------------------");
//    	contact.name("Name");
////    	contact.url("URL"); // -attribute info.contact.URL
//		return new OpenAPI()
//    			.info( new Info()
//    					.title("Microservizio MDM - Distribuzioni")
//    					.description("Questo microservizio si occupera' di gestire le distribuzioni nel sistema MDM")
//    					.version("Version 2.0.1")
//    					.contact(contact)
//    					.summary("Summary")
//    					.extensions(extensions)
//    					.termsOfService("termsOfService")
//    				)
////    			.jsonSchemaDialect("jsonSchemaDialect") // -attribute jsonSchemaDialect is unexpected
////    			.openapi("openapi") // INSERITO NEL JSON, NON PERMETTE LA VALIDAZIONE DELLO STESSO DA PARTE DELL'Asciidoc
//    			;
//    }
//
////    @Bean
////    public GroupedOpenApi api() {
////        return GroupedOpenApi.builder()
////        		.group("springshop-public")
////        		.packagesToScan("my.maven.project.cluster.controller")
////        		.pathsToMatch("/cluster/**")
////        		.build();
////                .select()
////                .apis(RequestHandlerSelectors.basePackage("my.maven.project.cluster.controller"))
////                .paths(PathSelectors.any())
////                .build()
////                .apiInfo(apiInfo())
////                .useDefaultResponseMessages(false);
////    }
//
////    private ApiInfo apiInfo() {
////        return new ApiInfo(
////                "Microservizio MDM - Cluster",
////                "Questo microservzio si occupera' di gestire i cluster nel sistema MDM",
////                "1.0",
////                "urn:tos",
////                new Contact("", "", ""),
////                "Apache 2.0", "http://www.apache.org/licenses/LICENSE-2.0", Collections.emptyList());
////    }
//}
