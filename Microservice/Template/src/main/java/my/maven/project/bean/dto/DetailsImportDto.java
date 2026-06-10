package my.maven.project.bean.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetailsImportDto implements Serializable {

	private static final long serialVersionUID = 4900157877335503449L;

	private Long id;

	private String name;

	private String surname;
	
//    @JsonAdapter(DateJsonFormatter.class)
	private String dataNascita;
	
	private Integer eta;

	private String sesso;

	private String cf;

	private String address;

	private String phoneNumber;
	
	private String email;

}
