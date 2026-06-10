package my.maven.project.entity;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//@EqualsAndHashCode(callSuper = false) IN CASO DI EREDITARIETA FRA ENTITY
@AllArgsConstructor
@NoArgsConstructor
@Builder
//PER01003: Deployment encountered SQL Exceptions:
//	PER01000: Got SQLException executing statement "CREATE TABLE USER (id BIGINT NOT NULL, password VARCHAR(255), username VARCHAR(255), PRIMARY KEY (id))\": java.sql.SQLSyntaxErrorException: Errore di sintassi: Encountered \"USER\" at line 1, column 14.
@Entity
@Table(name = "USERS")
//@Table(name = "USERS", schema = "SCHEMANAME")
//@JsonIgnoreProperties({"hibernateLazyInitializer"}) // When we fetch data from the database using a JPA Repository for the field which is being lazy-loaded from the parent entity, Hibernate returns an object that has all the fields of the class which are mapped to table along with hibernateLazyInitializer. Then when we serialize this entity in JSON String format, all the fields and hibernateLazyInitializer will be serialized. So, to avoid this unnecessary serialization, we use @JsonIgnoreProperties.
public class UsersLight implements Serializable {

	private static final long serialVersionUID = 5829054143517851955L;
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "UTENTI_SEQUENCE")
//  @SequenceGenerator(sequenceName = "S_LOG_SCHEDULE_EMAIL", name = "LOG_SCHEDULE_EMAIL_GEN", allocationSize = 1)
//	@SequenceGenerator(name = "UTENTI_SEQUENCE", sequenceName = "S_UTENTI_SEQUENCE", allocationSize = 1)
    @Column(name = "ID", nullable = false, updatable = false)
    private Long id;
	// DA INSERIRE ANCHE NELLE ENTITY FIGLIE SE PRESENTI
//	@JsonIgnore
//	private Long id; // IL MODELMAPPER VALORIZZA CASUALMENTE L'ID E CREA UN RECORD NUOVO O VA IN CONFLITTO CON UNO ESISTENTE
//	private String id = UUID.randomUUID().toString();
	
//	@Column(name="APPLICAZIONE_ID")                                    // insert into applicazione_configurazione (applicazione_id, configurazione_id, flag_autostart, flag_permission, operation, ordine_applicazioni, ordine_strumenti, visible, id) values (?, ?, ?, ?, ?, ?, ?, ?, ?)
//	@Column(name="APPLICAZIONE_ID", insertable=false, updatable=false) // insert into applicazione_configurazione (configurazione_id, flag_autostart, flag_permission, operation, ordine_applicazioni, ordine_strumenti, visible, id) values (?, ?, ?, ?, ?, ?, ?, ?) GENERA L'ECCEZIONE ORA-01400: impossibile inserire NULL in ("MDMV2"."APPLICAZIONE_CONFIGURAZIONE"."APPLICAZIONE_ID") DURANTE LA insert into applicazione_configurazione (configurazione_id
//	private Long applicazioneId;
 
    @Column(name = "USERNAME", nullable = false, unique = true)
//    @NotBlank(message = "@NotBlanc Users - Please provide an username")
//    @Length(min=1, max = 512, message = "@Length Users - Please provide an username")
//    @NotEmpty(message = "@NotEmpty Users - Please provide an username")
//    @Range(min=1, max = 512, message = "@Range Users - Please provide an username")
    private String username;
 
    @Column(name = "PASSWORD", nullable = false)
    private String password;
    
    @Column(name="IS_ENABLED")
    private Boolean enable;
    
    @Column(name="DATA_CREAZIONE")
    private LocalDate dataCreazione;
    
    @Column(name="DATA_ATTIVAZIONE")
    private LocalDate dataAttivazione;
    
    @Column(name="DATA_AGGIORNAMENTO")
    private LocalDate dataAggiornamento;
    
    @Column(name="DATA_DISATTIVAZIONE")
    private LocalDate dataDisattivazione;
    
////    @OneToOne // SOLO CON QUESTA HA CREATO LA DETAILS_ID VERSO DETAILS
//    // org.hibernate.TransientPropertyValueException: object references an unsaved transient instance - save the transient instance before flushing : my.maven.project.entity.Users.details -> my.maven.project.entity.Details; nested exception is java.lang.IllegalStateException: org.hibernate.TransientPropertyValueException: object references an unsaved transient instance - save the transient instance before flushing : my.maven.project.entity.Users.details -> my.maven.project.entity.Details
//    @OneToOne(mappedBy = "users", fetch = FetchType.EAGER, cascade = {CascadeType.ALL}, orphanRemoval = true)
////    @JoinColumn(name="ID", referencedColumnName = "ID") // NOK, NON HA CREATO NESSUNA COLONNA
//    @JoinColumn(name="ID_DETAILS2", referencedColumnName = "ID2", table = "DETAILS2"/*, nullable = false, insertable = false, updatable = false*/) // OK, HA CREATO LA COLONNA ID_DETAILS
////    @JoinColumn(name="ID_DETAILS", referencedColumnName = "ID", table = "DETAILS") // org.hibernate.AnnotationException: Cannot find the expected secondary table: no DETAILS available for my.maven.project.entity.Users
////	  @JoinColumn(/* name = "ID_USER", */referencedColumnName = "ID", columnDefinition = "ID_DETAILS"/*, foreignKey = ForeignKey*/) // OK, HA CREATO LA DETAILS_ID VERSO DETAILS
////    @JoinColumn(/* name = "ID_USER", */referencedColumnName = "ID", table = "DETAILS", columnDefinition = ""/*, foreignKey = ForeignKey*/) // NOK
//    //java.sql.SQLSyntaxErrorException: Unknown column 'users0_1_.ID_DETAILS' in 'on clause'
//    //select users0_.ID as id1_8_0_, users0_.IS_ENABLED as is_enabl2_8_0_, users0_.PASSWORD as password3_8_0_, users0_.USERNAME as username4_8_0_, details1_.ID as id1_0_1_, details1_.ADDRESS as address2_0_1_, details1_.CF as cf3_0_1_, details1_.DATA_DI_NASCITA as data_di_4_0_1_, details1_.EMAIL as email5_0_1_, details1_.ETA as eta6_0_1_, details1_.NAME as name7_0_1_, details1_.PHONE_NUMBER as phone_nu8_0_1_, details1_.SESSO as sesso9_0_1_, details1_.SURNAME as surname10_0_1_ from USERS users0_ left outer join DETAILS users0_1_ on users0_.ID=users0_1_.ID_DETAILS left outer join DETAILS details1_ on users0_.ID=details1_.ID where users0_.ID=?
//    //select users0_.ID as id1_8_0_, users0_.IS_ENABLED as is_enabl2_8_0_, users0_.PASSWORD as password3_8_0_, users0_.USERNAME as username4_8_0_, details1_.ID as id1_0_1_, details1_.ADDRESS as address2_0_1_, details1_.CF as cf3_0_1_, details1_.DATA_DI_NASCITA as data_di_4_0_1_, details1_.EMAIL as email5_0_1_, details1_.ETA as eta6_0_1_, details1_.NAME as name7_0_1_, details1_.PHONE_NUMBER as phone_nu8_0_1_, details1_.SESSO as sesso9_0_1_, details1_.SURNAME as surname10_0_1_ from USERS users0_ left outer join DETAILS details1_ on users0_.ID=details1_.ID where users0_.ID=?
////	@JoinTable(name = "DETAILS", // NOK, NON HA CREATO NESSUNA COLONNA
////		joinColumns = { @JoinColumn(name = "ID_DETAILS", referencedColumnName = "ID", table = "DETAILS" ) }
////	)
////    @Column(name="ID_DETAILS", insertable = true) //  org.hibernate.AnnotationException: @Column(s) not allowed on a @OneToOne property: my.maven.project.entity.Users.details
//    @JsonManagedReference
    //    private Details details;
//    
////	@ToString.Exclude
//	@OneToMany( mappedBy="userList", fetch = FetchType.LAZY, cascade={CascadeType.ALL}, orphanRemoval = true )
//	private List<Groups> gruppi;
//    
//    // Exception: org.springframework.dao.InvalidDataAccessApiUsageException: org.hibernate.TransientObjectException: object references an unsaved transient instance - save the transient instance before flushing: my.maven.project.entity.Groups; nested exception is java.lang.IllegalStateException: org.hibernate.TransientObjectException: object references an unsaved transient instance - save the transient instance before flushing: my.maven.project.entity.Groups -> cascade = {CascadeType.ALL}
//	// org.hibernate.AnnotationException: Associations marked as mappedBy must not define database mappings like @JoinTable or @JoinColumn: my.maven.project.entity.Users.groupList2
////  @ManyToMany( mappedBy="userList", fetch = FetchType.LAZY, cascade={CascadeType.ALL} ) //org.hibernate.AnnotationException: Illegal use of mappedBy on both sides of the relationship: my.maven.project.entity.Users.groupList2
//    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.ALL})
//	@JoinTable(name = "USER_GROUP", 
//		joinColumns        = { @JoinColumn(name = "ID_USER", referencedColumnName = "ID") }, 
//		inverseJoinColumns = { @JoinColumn(name = "ID_GROUP", referencedColumnName = "ID") }
//	)
////	@NotEmpty
//	private List<Groups> groupList;
    
	//bi-directional one-to-one association to Detail
//	@OneToOne(mappedBy="user")
//	private Details details;

	//bi-directional many-to-one association to Gruppi
//	@ManyToOne
//	@JoinColumn(name="ID_GROUP")
//	private Groups groups;
    
    @Column(name="ID_GROUP")
    private Long idGroup;
    
}
