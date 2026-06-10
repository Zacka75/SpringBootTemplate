package my.maven.project.approvazioni.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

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
@Schema(name = "ApprovazioneDto", description = "Classe Approvazione DTO")
public class ApprovazioneDto implements Serializable {

	private static final long serialVersionUID = 4611904045847682876L;
	
	@Schema(
            name = "id",
            description = "Identificativo dell'approvazione",
            type = "Long"
    )
	private Long id;

	@Schema(
            name = "request_user",
            description = "User che ha effettuato la richiesta",
            type = "String"
    )
	@JsonProperty("request_user")
	private String requestUser;
	
	@Schema(
            name = "operation",
            description = "Tipo di operazione",
            type = "String"
    )
	private String operation;
	
	@Schema(
            name = "request_date",
            description = "Data della richiesta",
            type = "Date"
    )
	@JsonProperty("request_date")
	private LocalDateTime requestDate;
	
	@Schema(
            name = "result_date",
            description = "Data del risultato della risposta",
            type = "Date"
    )
	@JsonProperty("result_date")
	private LocalDateTime resultDate;
	
	@Schema(
            name = "status",
            description = "Status dell'approvazione",
            type = "String"
    )
	private Status status;

	@Schema(
            name = "info",
            description = "Info richiesta entità in formato json",
            type = "String"
    )
	private String info;
	
	@Schema(
            name = "icon",
            description = "Icona dell'applicazione",
            type = "String"
    )
	private String icon;
	
}
