package my.maven.project.bean.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import my.maven.project.entity.Groups;

/**
 * @author andrea
 * 
 * CREATA UsersImportDto IN QUANTO IN FASE DI IMPORT USER:
 * UsersDto userFromJson = gson.fromJson( userJson, UsersDto.class ); // IL CAMPO Date(dataNascita) DA PROBLEMI IN FASE DI DESERIALIZZAZIONE COMPROMETTENDO LA VERIFICA MD5
 *
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsersImportDto implements Serializable {
	
	private static final long serialVersionUID = -6186870080790507262L;

	private Long id;
	
	private String username;
	
	private String password;
	
    private Boolean enable;
	
    private Long groupId;
	
	private DetailsImportDto details;
	
	// PERMETTE DI NON DUPLICARE IN OGNI METODO DELLA FACADE IL SET DEL groupId 
	public void setGroups(Groups groups) {
		this.groupId = groups.getId();
	}

}
