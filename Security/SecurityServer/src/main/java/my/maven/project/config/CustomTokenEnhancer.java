package my.maven.project.config;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;

import java.util.HashMap;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.common.DefaultOAuth2AccessToken;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.token.TokenEnhancer;

/**
 * 
 * RequestResponseBodyMethodProcessor : Writing [{user_name=user1, scope=[WEBAPP, read, write], email=qwerty@asdfgh.com, active=true, exp=1635214820,  (truncated)...]
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2020
 * @Updated 20 Settembre 2023
 *
 */
@Configuration
public class CustomTokenEnhancer implements TokenEnhancer {

    @Override
    public OAuth2AccessToken enhance(OAuth2AccessToken accessToken, OAuth2Authentication authentication) {
    	
        final Map<String, Object> additionalInfo = new HashMap<>();
        additionalInfo.put("organization", authentication.getName() + randomAlphabetic(4));

        if ( authentication.getPrincipal() instanceof my.maven.project.entity.Users ) {
        	additionalInfo.put("email", ( ( my.maven.project.entity.Users ) authentication.getPrincipal() ).getEmail() );
        }
        
        ((DefaultOAuth2AccessToken) accessToken).setAdditionalInformation(additionalInfo);
        return accessToken;
    }
    
	@Bean
	public TokenEnhancer tokenEnhancer() {
//	      return new TokenEnhancerChain();
	    return new CustomTokenEnhancer();
	}
    
}
