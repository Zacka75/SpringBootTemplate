package my.maven.project.bean.dto;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@EqualsAndHashCode(callSuper=false)
@ToString
//@ToString(exclude = {"bar"}) // PER ESCLUDERE DAI LOG
@AllArgsConstructor
@NoArgsConstructor
//@Builder
//@JsonIgnoreProperties({ "id" })
@Schema(name = "UpdateUserRequest", description = "Classe Users By ID Request")
public class UpdateUserRequest extends CreateUserRequest {
	
	private static final long serialVersionUID = 2319697908259803961L;
	
	@Schema(
			name = "user_id",
			description = "user_id da ricercare nel DB",
			type = "Long"
			)
	@NotNull(message = "error.msg.10")
//    @JsonInclude
//    @JsonInclude(Include.NON_NULL) // - (Include.NON_EMPTY)
//    @JsonIgnore
    @JsonProperty("user_id")
//    @JsonGetter("user_id") // The annotation @JsonGetter is disallowed for this location
//    @JsonSetter("user_id")
	private Long id;

}
