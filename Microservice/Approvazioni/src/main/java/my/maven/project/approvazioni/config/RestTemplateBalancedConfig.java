package my.maven.project.approvazioni.config;

//import com.ecwid.consul.v1.ConsulClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.context.annotation.RequestScope;

import javax.servlet.http.HttpServletRequest;

@Configuration
//@ConditionalOnProperty(prefix = "spring", name = "cloud.consul.enabled", matchIfMissing = false)
//@ConditionalOnClass(ConsulClient.class)
@Profile({ "discovery" })
public class RestTemplateBalancedConfig {
	
    @Value("${ms-timeout-reading}")
    private Integer msTimeoutReading;
    
    @Value("${ms-timeout-connection}")
    private Integer msTimeoutConnection;

    @LoadBalanced
    @Bean("restTemplate")
    @Primary
    public RestTemplate restTemplate() {
        return provideRestTemplate();
    }

    @Bean("restAccount")
    @DependsOn({"restTemplate"})
    @RequestScope
    public RestTemplate restAccount(HttpServletRequest inReq, @Autowired RestTemplate restTemplate) {
        // retrieve the auth header from incoming request
        final String authHeader =
                inReq.getHeader(HttpHeaders.AUTHORIZATION);

        // add a token if an incoming auth header exists, only
        if (authHeader != null && !authHeader.isEmpty()) {
            // since the header should be added to each outgoing request,
            // add an interceptor that handles this.
            restTemplate.getInterceptors().add(
                    (outReq, bytes, clientHttpReqExec) -> {
                        outReq.getHeaders().set(
                                HttpHeaders.AUTHORIZATION, authHeader
                        );
                        return clientHttpReqExec.execute(outReq, bytes);
                    });
        }
        return restTemplate;
    }

    private RestTemplate provideRestTemplate() {

        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(msTimeoutConnection);
        requestFactory.setReadTimeout(msTimeoutReading);

        return new RestTemplate(requestFactory);
    }
}

