package my.maven.project.bean.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
//@Schema(name = "MDMConfigurationFrontendChecksum", description = "Classe MDM Configuration Frontend Checksum", subTypes = {MDMConfigurationFrontendChecksum.class})
public class UsersDtoChecksum extends UsersDto {
	
	private static final long serialVersionUID = -2832543820079561876L;

//	@Schema(
//            name = "checksum",
//            description = "Checksum della configurazione json",
//            type = "String"
//    )
    private String checksum;

}
