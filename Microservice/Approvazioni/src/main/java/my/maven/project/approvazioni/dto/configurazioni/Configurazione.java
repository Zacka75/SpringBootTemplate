package my.maven.project.approvazioni.dto.configurazioni;

import java.io.Serializable;
import java.util.List;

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
public class Configurazione implements Serializable {

	private static final long serialVersionUID = 1067012410939675016L;

	private Long id;

	private String nome;

	private Integer release;
	
	private Long terminalTypeId;
	
	private Boolean distributed;

	private Componenti componente;
	
	private List<ApplicazioneConfigurazione> applicazioneConfiguraziones;
	
	private String user;

}