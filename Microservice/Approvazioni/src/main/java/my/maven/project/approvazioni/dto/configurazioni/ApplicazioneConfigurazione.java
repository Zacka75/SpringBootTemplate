package my.maven.project.approvazioni.dto.configurazioni;

import java.io.Serializable;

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
public class ApplicazioneConfigurazione implements Serializable {

	private static final long serialVersionUID = -4359587419568741530L;

	private Long id;
	
	private Long applicazioneId;

	private Long configurazioneId;

	private Boolean flagAutostart;

	private Boolean flagPermission;

	private String operation;

	private Long ordineApplicazioni;

	private Long ordineStrumenti;

	private Boolean visible;

}