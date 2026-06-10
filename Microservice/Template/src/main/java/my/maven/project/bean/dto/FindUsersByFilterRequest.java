package my.maven.project.bean.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import io.swagger.v3.oas.annotations.media.Schema;
//import io.swagger.annotations.ApiModel;
//import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 
 * @author by Andrea Zaccanti
 * Date 26 Luglio 2022
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(name = "FindUsersByFilterRequest", description = "Classe Find Users By Filter Request")
public class FindUsersByFilterRequest implements Serializable {

	private static final long serialVersionUID = 7420210793412220252L;
	
	@Schema(
			name = "expression",
			description = "expression da ricercare nel nome o cognome dell'utente",
			type = "String"
			)
	@NotNull(message = "error.msg.13")
	private String expression;
    
}