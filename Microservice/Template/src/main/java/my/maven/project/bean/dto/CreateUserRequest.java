package my.maven.project.bean.dto;

import java.io.Serializable;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
//@ToString(exclude = {"bar"}) // PER ESCLUDERE DAI LOG
@AllArgsConstructor
@NoArgsConstructor
@Builder
//@JsonIgnoreProperties({ "id" })
@Schema(name = "UsersByIdRequest", description = "Classe Users By ID Request")
public class CreateUserRequest implements Serializable {
	
	private static final long serialVersionUID = 6149465762835051436L;
	
	@Schema(
			name = "username",
			description = "username da ricercare nel DB",
			type = "String"
			)
	@NotNull(message = "error.msg.11")
	private String username;
	
	@Schema(
			name = "password",
			description = "password da ricercare nel DB",
			type = "String"
			)
	@NotNull(message = "error.msg.12")
	private String password;
	
	@Schema(
			name = "enable",
			description = "enable user",
			type = "Boolean"
			)
	@NotNull(message = "error.msg.16")
    private Boolean enable;
	
	@Schema(
			name = "group_id",
			description = "group_id di appartenenza",
			type = "Long"
			)
    @JsonProperty("group_id")
    @NotNull(message = "error.msg.17")
    private Long groupId;
    
	@Schema(
			name = "details",
			description = "details dello User",
			type = "DetailsRequest"
			)
	@Valid
	@NotNull(message = "error.msg.18")
	private DetailsRequest details;
    
	
//	@ToString.Exclude // PER ESCLUDERE DAI LOG
//    private byte[] icon;
	
//    @Schema(
//            name = "clusterTerminalis",
//            description = "Terminali associati al cluster",
//            type = "CreateClusterTerminaliDto"
//    )
//    @NotNull(message = "error.msg.14")
////    @Size(min = 1, message = "error.msg.15")
//    @Valid
////    private List<CreateClusterTerminaliDto> clusterTerminalis;
//    private CreateClusterTerminaliDto clusterTerminalis;

//    public void setNumTerm(Long numTerm) {
////    	this.numTerm = "000".substring( numTerm.toString().length()) + numTerm; // SCOPPIA SE numTerm E' NULL
//    	this.numTerm = String.format("%03d", numTerm);
//    }

}
