package my.maven.project.approvazioni.dto;

import javax.validation.constraints.NotNull;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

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
@Schema(name = "UpdateApprovazioneRequest", description = "Classe Update Approvazione Request")
public class UpdateApprovazioneRequest extends CreateApprovazioneRequest {

	private static final long serialVersionUID = 7858546866361667446L;
	
	@Schema(
            name = "id",
            description = "Identificativo dell'approvazione",
            type = "Long"
    )
	@NotNull(message = "error.msg.10")
	private Long id;
	
}
