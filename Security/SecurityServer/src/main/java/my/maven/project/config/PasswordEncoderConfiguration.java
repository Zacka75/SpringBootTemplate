package my.maven.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 15 Settembre 2023
 *
 */
@Configuration
public class PasswordEncoderConfiguration {
	
	/**
	 * // BCryptPasswordEncoder(4) is used for users.password column
	 * 
	 * @return
	 */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
//        if (passwordEncoder == null) {
//            passwordEncoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
//        }
//        return passwordEncoder;
        return new BCryptPasswordEncoder();
    }
    
	public static void main(String[] args) {

		BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
//	    String password = "user1";
		String password = "system";
	    String encodedPassword = passwordEncoder.encode(password);

	    System.out.println();
	    System.out.println("Password is         : " + password);
	    System.out.println("Encoded Password is : " + encodedPassword);
	    System.out.println();

	    boolean isPasswordMatch = passwordEncoder.matches(password, encodedPassword);
	    System.out.println("Password : " + password + "   isPasswordMatch    : " + isPasswordMatch);

	}

}
