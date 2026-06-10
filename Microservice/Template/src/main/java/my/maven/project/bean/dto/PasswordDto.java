package my.maven.project.bean.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

//import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 24 Ottobre 2022
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@Schema(name = "PasswordDto", description = "Classe Password Dto")
public class PasswordDto implements Serializable {
	
	private static final long serialVersionUID = 3120303986784237178L;

//	@Schema(
//            name = "password",
//            description = "Password",
//            type = "byte[]"
//    )
	@NotNull(message = "error.msg.24")
	@Size(min=1,message="error.msg.25")
//	@Pattern(regexp = "\\S+", message = "error.msg.26") -> error.msg.26=Il campo Password non e' formattato correttamente
//	@Pattern(regexp="[A-Za-z0-9 _]+",message="error.msg.26")
	private String password;

}