package my.maven.project.bean.dto;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;
//import com.google.gson.annotations.JsonAdapter;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
//import my.maven.project.converter.DateJsonFormatter;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetailsDto implements Serializable {

	private static final long serialVersionUID = 5161687612440883592L;

    private Long id;

    @JsonProperty("nome")
	private String name;

    @JsonProperty("cognome")
	private String surname;
	
    @JsonProperty("data_nascita")
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Europe/Rome")
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd hh:mm:ss")
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
//    @JsonAdapter(DateJsonFormatter.class)
	private Date dataNascita;
	
	private Integer eta;

	private String sesso;

	private String cf;

    @JsonProperty("indirizzo")
	private String address;

    @JsonProperty("numero_telefono")
	private String phoneNumber;
	
	private String email;

}
