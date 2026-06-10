package my.maven.project.bean.dto;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

//import io.swagger.v3.oas.annotations.media.Schema;
//import io.swagger.annotations.ApiModel;
//import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 
 * @author by Andrea Zaccanti
 * Date 28 Aprile 2022
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
//@Schema(name = "FindAllClusterPaginatedRequest", description = "Classe find all cluster paginated ")
public class FindAllUsersPaginatedRequest implements Serializable {

	private static final long serialVersionUID = 3697035570637713222L;

//	@Schema(
//            name = "fromValue",
//            description = "Valore di partenza della query paginata",
//            type = "int"
//    )
	@NotNull(message = "error.msg.1")
	@JsonProperty("from_value")
    private Integer fromValue;
    
//    @Schema(
//            name = "pageSize",
//            description = "Numero di elementi della query paginata",
//            type = "int"
//    )
    @NotNull(message = "error.msg.2")
    @JsonProperty("page_size")
    private Integer pageSize;
    
}