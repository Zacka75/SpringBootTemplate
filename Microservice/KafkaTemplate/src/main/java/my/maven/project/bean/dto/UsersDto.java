package my.maven.project.bean.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
//import my.maven.project.entity.Groups;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsersDto implements Serializable {
	
	private static final long serialVersionUID = -926775325027208664L;

////	@NotNull(message = "error.msg.518")
////	@NotNull(message = "Il campo userId è obbligatorio.")
//	private Long userId;
//	private String username;
//	private String password;
	
//  @JsonInclude
//  @JsonInclude(Include.NON_NULL) - (Include.NON_EMPTY)
//  @JsonIgnore
    @JsonProperty("user_id")
//  @JsonGetter("property")
//  @JsonSetter("property")
	private Long id;
	
	private String username;
	
	private String password;
	
    private Boolean enable;
	
    @JsonProperty("group_id")
    private Long groupId;
	
//	@ToString.Exclude // PER ESCLUDERE DAI LOG
//    private byte[] icon;
	
	private DetailsDto details;
	
	// PERMETTE DI NON DUPLICARE IN OGNI METODO DELLA FACADE IL SET DEL groupId 
//	public void setGroups(Groups groups) {
//		this.groupId = groups.getId();
//	}

}