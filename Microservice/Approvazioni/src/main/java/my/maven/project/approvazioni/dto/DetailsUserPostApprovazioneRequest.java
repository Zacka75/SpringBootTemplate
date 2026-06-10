package my.maven.project.approvazioni.dto;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 10 Ottobre 2022
 * 
 */
@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetailsUserPostApprovazioneRequest implements Serializable {

	private static final long serialVersionUID = 5161687612440883592L;

    private Long id;

	private String name;

	private String surname;
	
	@JsonProperty("data_nascita")
	private Date dataNascita;
	
	private Integer eta;

	private String sesso;

	private String cf;

	private String address;

	@JsonProperty("phone_number")
	private String phoneNumber;
	
	private String email;

}
