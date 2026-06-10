package my.maven.project.bean.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import my.maven.project.bean.enums.StoricoOperazioni;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 25 Giugno 2024
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(name = "RabbitUserRequest", description = "Classe Rabbit Users Request")
public class RabbitUserRequest implements Serializable {
	
	private static final long serialVersionUID = -3593390222132143428L;

	@Schema(
			name = "username",
			description = "username da ricercare nel DB",
			type = "String"
			)
	private String username;
	
	@Schema(
			name = "password",
			description = "password da ricercare nel DB",
			type = "String"
			)
	private String password;
	
	@Schema(
			name = "enable",
			description = "enable user",
			type = "Boolean"
			)
    private Boolean enable;
	
	@Schema(
			name = "group_id",
			description = "group_id di appartenenza",
			type = "Long"
			)
    private Long groupId;
    
	@Schema(
			name = "details",
			description = "details dello User",
			type = "DetailsRequest"
			)
	private DetailsRequest details;
	
	@Schema(
			name = "details",
			description = "details dello User",
			type = "DetailsRequest"
			)
	private StoricoOperazioni storicoOperazioni;
	
	@Schema(
			name = "dataCreazione",
			description = "data di creazione richiesta",
			type = "LocalDateTime"
			)
	private LocalDateTime dataCreazione;

}
