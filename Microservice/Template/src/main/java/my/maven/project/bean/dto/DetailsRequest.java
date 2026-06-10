package my.maven.project.bean.dto;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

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
public class DetailsRequest implements Serializable {

	private static final long serialVersionUID = 5161687612440883592L;

    private Long id;

    @JsonProperty("nome")
    @NotNull(message = "error.msg.19")
	private String name;

    @JsonProperty("cognome")
    @NotNull(message = "error.msg.20")
	private String surname;
	
    @JsonProperty("data_nascita")
    @NotNull(message = "error.msg.21")
	private Date dataNascita;
	
    @NotNull(message = "error.msg.22")
	private Integer eta;

    @NotNull(message = "error.msg.23")
	private String sesso;

    @NotNull(message = "error.msg.24")
	private String cf;

    @JsonProperty("indirizzo")
    @NotNull(message = "error.msg.25")
	private String address;

    @JsonProperty("numero_telefono")
    @NotNull(message = "error.msg.26")
	private String phoneNumber;
	
    @NotNull(message = "error.msg.27")
    @Email(message = "error.msg.28")
	private String email;

}
