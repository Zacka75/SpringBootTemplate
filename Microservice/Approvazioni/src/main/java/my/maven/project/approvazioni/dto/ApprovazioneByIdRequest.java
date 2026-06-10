package my.maven.project.approvazioni.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import my.maven.project.approvazioni.enums.Status;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 07 Ottobre 2022
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(name = "ApprovazioneByIdRequest", description = "Classe Approvazione By ID Request")
public class ApprovazioneByIdRequest implements Serializable {

	private static final long serialVersionUID = 4490712763565600246L;
	
	@Schema(
            name = "id",
            description = "Identificativo dell'approvazione",
            type = "Long"
    )
	@NotNull(message = "error.msg.10")
	private Long id;
	
	@Schema(
            name = "status",
            description = "Status dell'approvazione, possibili valori: PENDING(0),ERROR(1),DONE(2), REJECTED(3)",
            type = "String"
    )
	@NotNull(message = "error.msg.15")
	private Status status;
	
}
