package my.maven.project.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class FileStorageException extends RuntimeException {

	private static final long serialVersionUID = 2172219264897717634L;
	
	private String message;
	
}