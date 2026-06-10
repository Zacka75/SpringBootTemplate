package my.maven.project.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @author Andrea Zaccanti
 * @Created 10 Giugno 2022
 *
 */
@Getter
@Setter
@AllArgsConstructor
public class UsernameAlreadyExistsException extends RuntimeException {

	private static final long serialVersionUID = -6128335530957997539L;
	
	private String message;
	
}