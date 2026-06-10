package my.maven.project.config;

import java.util.Map;

import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.token.DefaultAccessTokenConverter;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 20 Settembre 2023
 *
 */
public class CustomAccessTokenConverter extends DefaultAccessTokenConverter {

    @Override
    public OAuth2Authentication extractAuthentication(Map<String, ?> claims) {
    	
        OAuth2Authentication authentication = super.extractAuthentication(claims);
        authentication.setDetails(claims);
        
        return authentication;
        
    }
}