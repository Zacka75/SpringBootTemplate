package my.maven.project.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 08 Novembre 2022
 * 
 */
@Getter
@Setter
@AllArgsConstructor
public class Md5ChecksumException extends RuntimeException {

	private static final long serialVersionUID = 8484920800255773785L;

	private String message;
	
}
