package my.maven.project.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 
 * @author andrea
 * @Created 25 Giugno 2024
 *
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "STORICO_OPERAZIONI")
public class StoricoOperazioni implements Serializable {

	private static final long serialVersionUID = -2336864294716880570L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "STORICO_OPERAZIONI_SEQUENCE")
    @Column(name = "ID", nullable = false, updatable = false)
    private Long id;
 
	@Column(name="TIPO_OPERAZIONE")
	private String tipoOperazione;
	
	@Column(name="DATA_DI_CREAZIONE")
	private LocalDateTime dataCreazione;
	
	@Column(name="DATA_DI_INSERIMENTO")
	private LocalDateTime dataInserimento;

}
