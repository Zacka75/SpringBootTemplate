package my.maven.project.bean.dto;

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
 * Date 07 Novembre 2022
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
//@Schema(name = "ExportConfigurazioneDto", description = "Classe Export Configurazione DTO", subTypes = {ExportUserDto.class})
public class ExportUserDto implements Serializable {

	private static final long serialVersionUID = 1039110811607545248L;
	
//	@Schema(
//            name = "configurazione",
//            description = "Configurazione in formato json",
//            type = "String"
//    )
	private String configurazione;
	
//	@Schema(
//            name = "detail",
//            description = "Dettagli per l'export della Configurazione",
//            type = "String"
//    )
	private String detail;

}