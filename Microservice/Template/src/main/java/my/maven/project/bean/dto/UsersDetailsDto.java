package my.maven.project.bean.dto;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsersDetailsDto implements Serializable {
	
	private static final long serialVersionUID = -926775325027208664L;

//	@NotNull(message = "Il campo userId è obbligatorio.")
//	@NotNull(message = "{NotNull.userForm.id}")
	private Long id;
	
	// javax.validation.UnexpectedTypeException: HV000030: No validator could be found for constraint 'javax.validation.constraints.NotEmpty' validating type 'java.lang.String'. Check configuration for 'username'
//	@NotEmpty
	// javax.validation.UnexpectedTypeException: HV000030: No validator could be found for constraint 'javax.validation.constraints.Email' validating type 'java.lang.String'. Check configuration for 'username'
//	@Email
//	@Email(message = "Invalid email! Please enter valid email")
//	@Null(message = "User @Null : Il campo username non può essere nullo") // VIENE VISUALIZZATO SEMPRE
//	@NotNull(message = "@NotNull DTO - Il campo username è obbligatorio.")
//	@NotBlank(message = "@NotBlank - Il campo userId è obbligatorio.") // NOK
//	@NotNull // OK PRENDE LA CHIAVE AUTOMATICAMENTE CON IL PATTERN {ValidationClass}.{modelObjectName}.{field}
//	@NotNull(message = "{userDto.username.notnull}") // NOK
//	@NotEmpty(message = "{userDto.username.notnull}")
//	@Size(min=1,message="Il campo username non può essere vuoto")
//	@Size(min = 5, max = 20, message = "{user.name.size}")
//	@Pattern(regexp="[A-Za-z0-9 _]+",message="Il campo username può essere composto da lettere e numeri")
//	@Pattern(regexp = "\\S+", message = "{user.password.pattern}")
	private String username;
	
	// javax.validation.UnexpectedTypeException: HV000030: No validator could be found for constraint 'javax.validation.constraints.NotEmpty' validating type 'java.lang.String'. Check configuration for 'password'
//	@NotEmpty(message = "Please enter your password.")
//	@NotNull(message = "@NotNull - Il campo password è obbligatorio.")
//	@NotNull(message = "{NotNull.userForm.password}")
//    @Size(min = 6, max = 15, message = "Your password must between 6 and 15 characters")
//    @Size(max = 20, min = 3, message = "{user.name.invalid}") -> user.name.invalid='${validatedValue}' is an invalid name. It must be minimum {min} chars and maximum {max} chars.
//	@NotNull
//	@Size(min=1,message="Il campo password non può essere vuoto")
//	@Pattern(regexp="[A-Za-z0-9 _]+",message="Il campo password può essere composto da lettere e numeri")
	private String password;
	
	private Boolean enable;
	
//	@NotNull @Min(18) @Max(100)
//  @Min(value = 0, message = "must be greater than or equal to zero")
//  @Max(value = 10, message = "must be less than or equal to 10")
//	private Integer age;
	
//	@DateTimeFormat(pattern="MM/dd/yyyy")
//  @NotNull @Past
//  private Date birthday;
	
//	@Pattern(regexp = "^[a-zA-Z0-9]{5}", message = "only 5 chars/digits")
//  private String postalCode;
	
//	@Pattern(regexp = "^[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}$")
//	@IpAddress
//	private String ipAddress;
	
//	@DecimalMin("1.00")
//  private BigDecimal price;
	
//	@Phone
//  private String phone;
	
	private DetailsDto details;
	
//	@NotEmpty
	private List<GroupsDto> groupList;
	
	// PROVA form:select
	private String gruppoSelezionatoStr;
	private List<String> gruppiSelezionatiStr;	
	private GroupsDto gruppoSelezionato;
	private List<GroupsDto> gruppiSelezionati;
	
}