//package my.maven.project.approvazioni.config;
//
//import org.keycloak.adapters.springsecurity.KeycloakSecurityComponents;
//import org.keycloak.adapters.springsecurity.client.KeycloakClientRequestFactory;
//import org.keycloak.adapters.springsecurity.client.KeycloakRestTemplate;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.beans.factory.config.ConfigurableBeanFactory;
//import org.springframework.cloud.client.loadbalancer.LoadBalancerInterceptor;
//import org.springframework.cloud.client.loadbalancer.RetryLoadBalancerInterceptor;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Primary;
//import org.springframework.context.annotation.Profile;
//import org.springframework.context.annotation.Scope;
//import org.springframework.http.client.SimpleClientHttpRequestFactory;
//import org.springframework.lang.Nullable;
//import org.springframework.web.client.RestTemplate;
//
//@Configuration
//@ComponentScan(basePackageClasses = KeycloakSecurityComponents.class)
//@Profile({ "!discovery" })
//public class KeycloakRestTemplateConfig {
//	
//    @Value("${ms-timeout-reading}")
//    private Integer msTimeoutReading;
//    @Value("${ms-timeout-connection}")
//    private Integer msTimeoutConnection;
//    
//    @Bean("restTemplate")
//    @Primary
//    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
//    public KeycloakRestTemplate keycloakRestTemplate(KeycloakClientRequestFactory keycloakClientRequestFactory) {
//
//        keycloakClientRequestFactory.setConnectTimeout(msTimeoutConnection);
//        keycloakClientRequestFactory.setReadTimeout(msTimeoutReading);
//
//        KeycloakRestTemplate result = new KeycloakRestTemplate(keycloakClientRequestFactory);
//
//        return result;
//        
//    }
//
//    @Bean("restTemplateNoKeycloak")
//    public RestTemplate restTemplateNoKeycloak(@Nullable LoadBalancerInterceptor loadBalancerInterceptor,
//                                               @Nullable RetryLoadBalancerInterceptor retryLoadBalancerInterceptor,
//                                               @Value("${spring.cloud.consul.enabled:true}") boolean consulEnabled) {
//        RestTemplate result = provideRestTemplate();
//
//        if (consulEnabled) {
//            result.getInterceptors().add(loadBalancerInterceptor != null ? loadBalancerInterceptor : retryLoadBalancerInterceptor);
//        }
//        return result;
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
//    @Bean("restTemplateExternalServices")
//    public RestTemplate restTemplateExternalServices() {
//        return provideRestTemplate();
//    }
//
//    private RestTemplate provideRestTemplate() {
//
//        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
//        requestFactory.setConnectTimeout(msTimeoutConnection);
//        requestFactory.setReadTimeout(msTimeoutReading);
//
//        return new RestTemplate(requestFactory);
//    }
//    
//}
