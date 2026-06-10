package my.maven.project.approvazioni.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 23 Settembre 2022
 * 
 */
@Getter
@Setter
@AllArgsConstructor
public class ApprovazioneException extends RuntimeException {

	private static final long serialVersionUID = -200239163591740867L;
	
	private String message;

}
