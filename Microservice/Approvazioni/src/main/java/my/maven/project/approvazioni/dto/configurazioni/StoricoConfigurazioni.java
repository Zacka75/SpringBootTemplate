package my.maven.project.approvazioni.dto.configurazioni;

import java.io.Serializable;
import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 07 Ottobre 2022
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StoricoConfigurazioni implements Serializable {

	private static final long serialVersionUID = 6230677294733977290L;

	private Long id;
	
	private Long configurazioneId;

	private Timestamp dataOperazione;

	private String confInfo;

	private String motivazione;

	private String utente;

	private String operation;

}