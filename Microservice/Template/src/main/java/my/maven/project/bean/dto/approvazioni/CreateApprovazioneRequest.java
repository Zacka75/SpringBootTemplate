package my.maven.project.bean.dto.approvazioni;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

//import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import my.maven.project.bean.enums.Status;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 10 Ottobre 2022
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
//@Schema(name = "CreateApprovazioneRequest", description = "Classe Create Approvazione Request")
public class CreateApprovazioneRequest implements Serializable {

	private static final long serialVersionUID = 8185404103681216829L;

//	@Schema(
//            name = "request_user",
//            description = "User che ha effettuato la richiesta",
//            type = "String"
//    )
	@NotNull(message = "error.msg.51")
	@JsonProperty("request_user")
	private String requestUser;
	
//	@Schema(
//            name = "operation",
//            description = "Tipo di operazione",
//            type = "String"
//    )
	@NotNull(message = "error.msg.52")
	@Pattern(regexp = "^[CDE]", message = "error.msg.56")
	private String operation;
	
//	@Schema(
//            name = "request_date",
//            description = "Data della richiesta",
//            type = "Date"
//    )
	@NotNull(message = "error.msg.53")
	@JsonProperty("request_date")
	private LocalDateTime requestDate;
	
//	@Schema(
//            name = "result_date",
//            description = "Data del risultato della risposta",
//            type = "Date"
//    )
	@JsonProperty("result_date")
	private LocalDateTime resultDate;
	
//	@Schema(
//            name = "status",
//            description = "Status dell'approvazione",
//            type = "String"
//    )
	@NotNull(message = "error.msg.54")
	private Status status;

//	@Schema(
//            name = "info",
//            description = "Info richiesta entità in formato json",
//            type = "String"
//    )
	@NotNull(message = "error.msg.55")
	private String info;
	
}
