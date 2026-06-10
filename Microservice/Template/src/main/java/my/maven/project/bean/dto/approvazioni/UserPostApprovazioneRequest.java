package my.maven.project.bean.dto.approvazioni;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 10 Ottobre 2022
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserPostApprovazioneRequest implements Serializable {

	private static final long serialVersionUID = 1067012410939675016L;

	private Long id;

	private String username;
	
	private String password;
	
    private Boolean enable;
	
    @JsonProperty("group_id")
    private Long groupId;
    
	private DetailsUserPostApprovazioneRequest details;
	
	private String user;

}