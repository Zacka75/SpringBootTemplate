//package my.maven.project.approvazioni.config;
//
//import org.keycloak.adapters.springsecurity.KeycloakSecurityComponents;
//import org.keycloak.adapters.springsecurity.client.KeycloakClientRequestFactory;
//import org.keycloak.adapters.springsecurity.client.KeycloakRestTemplate;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.cloud.client.loadbalancer.LoadBalanced;
//import org.springframework.cloud.client.loadbalancer.LoadBalancerInterceptor;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Profile;
//import org.springframework.lang.Nullable;
//
///**
//*
//* @author Andrea Zaccanti
//* @Created 19 Dicembre 2022
//*/
//@Configuration
//@ComponentScan(basePackageClasses = KeycloakSecurityComponents.class)
//@Profile({ "discovery" })
//public class KeycloakRestTemplateDiscoveryConfig {
//	
//    @Value("${ms-timeout-reading}")
//    private Integer msTimeoutReading;
//    @Value("${ms-timeout-connection}")
//    private Integer msTimeoutConnection;
//    
//    @Bean("restTemplate")
//    @LoadBalanced
//    public KeycloakRestTemplate keycloakRestTemplate(KeycloakClientRequestFactory keycloakClientRequestFactory, @Nullable LoadBalancerInterceptor interceptor) {
//
//    	keycloakClientRequestFactory.setConnectTimeout(msTimeoutConnection);
//    	keycloakClientRequestFactory.setReadTimeout(msTimeoutReading);
//
//    	KeycloakRestTemplate result = new KeycloakRestTemplate(keycloakClientRequestFactory);
//
//    	return result;
//    	
//    }
//    
//    // CHIAMATA DIRETTA PER IL RECUPERO DELLE EMAIL DA KEYCLOCK
//    @Bean("restTemplateNoBalanced")
//    public KeycloakRestTemplate restTemplateNoBalanced(KeycloakClientRequestFactory keycloakClientRequestFactory) {
//
//    	keycloakClientRequestFactory.setConnectTimeout(msTimeoutConnection);
//    	keycloakClientRequestFactory.setReadTimeout(msTimeoutReading);
//
//    	KeycloakRestTemplate result = new KeycloakRestTemplate(keycloakClientRequestFactory);
//
//    	return result;
//
//    }
//  
//}
