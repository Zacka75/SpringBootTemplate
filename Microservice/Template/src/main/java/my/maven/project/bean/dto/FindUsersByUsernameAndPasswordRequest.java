package my.maven.project.bean.dto;

import java.io.Serializable;

//import javax.validation.constraints.NotNull;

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
@Schema(name = "FindUsersByUsernameAndPasswordRequest", description = "Classe Find Users By Username and Password Request")
public class FindUsersByUsernameAndPasswordRequest implements Serializable {

	private static final long serialVersionUID = 4362326026209296204L;

		@Schema(
            name = "systemKey",
            description = "Codice collocazione",
            type = "String"
    )
//	@NotNull(message = "error.msg.11")
    private String username;
	
	@Schema(
            name = "matricola",
            description = "Matricola terminale",
            type = "String"
    )
//	@NotNull(message = "error.msg.12")
	private String password;
    
}