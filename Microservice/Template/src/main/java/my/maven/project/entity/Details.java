package my.maven.project.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Email;
import org.hibernate.validator.constraints.NotBlank;
import org.hibernate.validator.constraints.NotEmpty;
import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.ToString.Exclude;

/**
 * https://webdev.jhuep.com/~jcs/legacy-ejava-javaee/coursedocs/content/html/jpa-relationex-one2many-bi.html
 * 
 * @author andrea
 *
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "DETAILS")
//@Table(name = "DETAILS", schema = "schemaDB") // IN H2 NON HA CREATO LA TABELLA
public class Details implements Serializable {

	private static final long serialVersionUID = 5161687612440883592L;

	@Id
//	@GeneratedValue(strategy = GenerationType.AUTO) // Table 'usersDB.hibernate_sequence' doesn't exist
//	@GeneratedValue(strategy = GenerationType.TABLE) // Table 'usersDB.hibernate_sequences' doesn't exist
//  @GeneratedValue(strategy = GenerationType.IDENTITY) // NELLA QUERY DI INSERT NON COMPARE IL CAMPO ID_USER QUINDI VA IN USERS_DETAILS_FK2 ERROR
	@SequenceGenerator(name = "DETTAGLI_SEQ", sequenceName = "DETTAGLI_SEQUENCE", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "DETTAGLI_SEQ")
    @Column(name = "ID")//, nullable = false, unique = true)
	private Long id;
	
	//bi-directional one-to-one association to User
	@OneToOne
	@JoinColumn(name="ID_USER")
	private Users user;
	// SE TOLGO id MA LASCIO @Id ALLA @OneToOne/@JoinColumn user, HO L'ERRORE IN STARTUP: java.lang.IllegalArgumentException: This class [class my.maven.project.entity.Details] does not define an IdClass 
	
	@NotEmpty(message = "Details @NotEmpty : First Name is required")
	@NotBlank(message = "Details @NotBlank : First Name is required")
	@Size(min=1, message="Details @Size : Il campo Name deve avere minimo un carattere")
	@Pattern(regexp="[A-Za-z _]+", message="Details @Pattern : Il campo Name può essere composto solo da lettere")
	@Column(name = "NAME"/* , length=16 */)
	private String name;
	
	@NotEmpty(message = "Details @NotEmpty : SurName is required")
	@NotBlank(message = "Details @NotBlank : SurName is required")
	@Size(min=1,message="Details @Size : Il campo SurName deve avere minimo un carattere")
	@Pattern(regexp="[A-Za-z _]+",message="Details @Pattern : Il campo SurName può essere composto solo da lettere")
	@Column(name="SURNAME")
	private String surname;
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern="dd/MM/yyyy")
	@Column(name = "DATA_DI_NASCITA")
	private Date dataNascita;
	
	@Column(name = "ETA")
	private Integer eta;

//    @Column(precision=5, scale=2)
//    private BigDecimal price;
	
	@Size(min=1, max=1)
	@Pattern(regexp="[MF]")
	@NotEmpty
	@NotBlank
	@Column(name = "SESSO", length = 1)
	private String sesso;
	
//	@Enumerated(EnumType.STRING)
//  @Column(length = 10)
//  private Gender gender;

	@Size(min=1,max=16)
	@Pattern(regexp="[A-Za-z0-9 _]+")
	@NotEmpty
	@NotBlank
	@Column(name = "CF", length = 16)
	private String cf;
	
	@Column(name="ADDRESS")
	private String address;
	
	@Column(name="PHONE_NUMBER")
	private String phoneNumber;
	
	@Size(min=1)
//	@Pattern(regexp="[A-Za-z0-9 _]+",message="Il campo nome può essere composto solo da lettere") // SOSTITUITO DA @Email
	@NotEmpty
	@NotBlank
	@Email(message = "Details @Email : Il campo contatto deve essere valorizzato con un email")
//  @Email
//  @Email(regexp = "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", message = "Users @Email : Il campo contatto deve essere valorizzato con un email")
	@Column(name="EMAIL")
	private String email;
	
//////	@Column(name = "ID_USER") // LA TABELLA E' SLEGATA, INSERISCE TUTTO
////	@OneToOne()
////	@OneToOne(mappedBy = "details") // org.hibernate.AnnotationException: Referenced property not a (One|Many)ToOne: my.maven.project.entity.Details.users in mappedBy of my.maven.project.entity.Users.details
//	@OneToOne(fetch = FetchType.LAZY, cascade = {CascadeType.ALL}, orphanRemoval = true)
////	@JoinColumn(name="ID_USER", referencedColumnName = "ID") // OK
//////	@JoinColumn(name = "ID_USER", referencedColumnName = "ID", table = "", columnDefinition = ""/*, foreignKey = ForeignKey*/) // OK
//////	@JoinColumn(name = "ID_USER", referencedColumnName = "ID", table = "USERS", columnDefinition = ""/*, foreignKey = ForeignKey*/) // org.hibernate.AnnotationException: Cannot find the expected secondary table: no USERS available for my.maven.project.entity.Details
//	@JoinColumn(name = "ID", referencedColumnName = "ID2", table = "DETAILS", columnDefinition = "ID2"/*, foreignKey = ForeignKey*/) // OK
//////	@JoinColumn(name = "ID_USER", referencedColumnName = "ID", table = "DETAILS", columnDefinition = "ID_USER"/*, foreignKey = ForeignKey*/) // NOK ANCHE CON 'ID'
//////	@JoinTable(name = "USERS", // LA TABELLA NON E' RELAZIONATA CORRETTAMENTE, NO RECORD
//////		joinColumns = { @JoinColumn(name = "ID_USER", referencedColumnName = "ID") }
//////	)
//////	@NotFound(action=NotFoundAction.IGNORE)
//    @JsonBackReference
//    private Users users;
	
//	@Temporal(TemporalType.TIMESTAMP)
//	@DateTimeFormat(pattern="dd/MM/yyyy")
	@Column(name = "DATA_DAL")
	private LocalDateTime dataDal;
	
	@Column(name = "DATA_AL")
	private LocalDateTime dataAl;
	
//	@Lob
	private String info;
	
}
