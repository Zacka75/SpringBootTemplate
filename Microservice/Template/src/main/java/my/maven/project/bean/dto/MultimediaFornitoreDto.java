package my.maven.project.bean.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import org.springframework.web.multipart.MultipartFile;

//import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MultimediaFornitoreDto implements Serializable {

	private static final long serialVersionUID = -8286137479643400981L;
	
//	@ApiModelProperty(
//            name = "id",
//            value = "Codice univoco"
//    )
//    private Integer id;
	
//    @ApiModelProperty(
//            name = "idFornitore",
//            value = "Codice per riferimento al fornitore"
//    )
    @NotNull(message = "error.msg.13")
    private Integer idFornitore;
    
//    @ApiModelProperty(
//            name = "idMultimedia",
//            value = "Codice univoco tabella Multimedia"
//    )
    private Integer idMultimedia;
//    private MultimediaDto idMultimedia;
    
//    @ApiModelProperty(
//            name = "files",
//            value = "Foto e Video da archiviare"
//    )
    @NotNull(message = "error.msg.10")
	private MultipartFile[] files; 
    
}