package my.maven.project.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class FileNotFoundException extends RuntimeException {

	private static final long serialVersionUID = -5995295681106733759L;
	
	private String message;
	
}