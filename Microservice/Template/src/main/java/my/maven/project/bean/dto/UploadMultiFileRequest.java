package my.maven.project.bean.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import org.springframework.web.multipart.MultipartFile;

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
public class UploadMultiFileRequest implements Serializable {

	private static final long serialVersionUID = -8376219474325258986L;
    
//    @ApiModelProperty(
//            name = "files",
//            value = "Foto e Video da archiviare"
//    )
    @NotNull(message = "error.msg.14")
	private MultipartFile[] files; 
    
}