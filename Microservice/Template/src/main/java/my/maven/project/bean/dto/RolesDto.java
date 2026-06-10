package my.maven.project.bean.dto;

import java.io.Serializable;
import java.util.List;

//import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RolesDto implements Serializable {
	
	private static final long serialVersionUID = -926775325027208664L;

//	@NotNull(message = "error.msg.518")
//	@NotNull(message = "Il campo userId è obbligatorio.")
	private Long id;
	private String code;
	private String description;
	private Boolean enable;
	
	private List<GrantsDto> grantList;
	
}