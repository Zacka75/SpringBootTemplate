package my.maven.project.bean.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

//import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DownloadFileRequest implements Serializable {

	private static final long serialVersionUID = -8700696646298239914L;
    
//    @ApiModelProperty(
//            name = "filename",
//            value = "Nome del file da scaricare"
//    )
	@NotNull(message = "error.msg.15") 
    private String filename;
	
}