package my.maven.project.bean.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

//import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DownloadGetFileRequestDto implements Serializable {

	private static final long serialVersionUID = -8700696646298239914L;

//    @ApiModelProperty(
//            name = "type",
//            value = "F = Fornitore, V = Vetrina"
//    )
	@NotNull(message = "error.msg.14") 
    @Pattern(regexp = "^[F]", message = "error.msg.17")
    @Pattern(regexp = "^[ACD]", message = "error.msg.17") // error.msg.17=Il campo puo' assumere i caratteri A:Elimina Applicazione, C:Modifica Configurazione, D:Modifica Distribuzione
    private String type;
	
//    @ApiModelProperty(
//            name = "id",
//            value = "Codice univoco di ogni Fornitore"
//    )
	@NotNull(message = "error.msg.13") 
    private String id;
    
}
