package my.maven.project.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 14 Novembre 2022
 * 
 */
@Getter
@Setter
@AllArgsConstructor
public class CypherException extends RuntimeException {

	private static final long serialVersionUID = 3534547168020114421L;
	
	private String message;
	
}
