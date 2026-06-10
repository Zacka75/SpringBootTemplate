package my.maven.project.bean.dto;

import java.io.Serializable;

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
@AllArgsConstructor
@NoArgsConstructor
@Builder
//@JsonIgnoreProperties({ "id" })
@Schema(name = "UsersByIdRequest", description = "Classe Users By ID Request")
public class UserByIdRequest implements Serializable {
	
	private static final long serialVersionUID = 1602695349396827770L;
	
	@Schema(
			name = "user_id",
			description = "user_id da ricercare nel DB",
			type = "Long"
			)
	@NotNull(message = "error.msg.10")
//  @JsonInclude
//  @JsonInclude(Include.NON_NULL) - (Include.NON_EMPTY)
//  @JsonIgnore
    @JsonProperty("user_id")
//  @JsonGetter("property")
//  @JsonSetter("property")
	private Long userId;

}
