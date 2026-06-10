package my.maven.project.entity;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.NamedStoredProcedureQueries;
import javax.persistence.NamedStoredProcedureQuery;
import javax.persistence.OneToOne;
import javax.persistence.ParameterMode;
import javax.persistence.SequenceGenerator;
import javax.persistence.StoredProcedureParameter;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 
 * As I explained in this article (https://vladmihalcea.com/a-beginners-guide-to-jpa-hibernate-entity-state-transitions/) 
 * when using JPA and Hibernate, an entity can be in one of the following 4 states:
 * 
 * New - A newly created object that hasn’t ever been associated with a Hibernate Session (a.k.a Persistence Context) and is not mapped to any database table row is 
 *       considered to be in the New or Transient state.
 * 
 * To become persisted we need to either explicitly call the persist method or make use of the transitive persistence mechanism.
 * 
 * Persistent - A persistent entity has been associated with a database table row and it’s being managed by the currently running Persistence Context.
 * 
 * Any change made to such an entity is going to be detected and propagated to the database (during the Session flush-time).
 * 
 * Detached - Once the currently running Persistence Context is closed all the previously managed entities become detached. Successive changes will no longer be tracked 
 *            and no automatic database synchronization is going to happen.
 * 
 * Removed - Although JPA demands that managed entities only are allowed to be removed, Hibernate can also delete detached entities (but only through a remove method call).
 * 
 * 
 * 
 * fetch = FetchType.LAZY - Fetch the related entity lazily from the database.
 * cascade = CascadeType.ALL - Apply all cascading effects to the related entity. That is, whenever we update/delete a User entity, update/delete the corresponding UserProfile as well.
 * mappedBy = “user” - We use mappedBy attribute in the User entity to tell hibernate that the User entity is not responsible for this relationship and It should look for a field named user in the UserProfile entity to find the configuration for the JoinColumn/ForeignKey column.
 * 
 * https://howtodoinjava.com/hibernate/hibernate-validator-java-bean-validation/
 * 
 * 
 * https://vladmihalcea.com/jpa-entity-identifier-sequence/ :
 * 
 * IDENTITY allows using a table identity column, like the MySQL AUTO_INCREMENT. For JPA and Hibernate, you should prefer using SEQUENCE if the relational database supports it because Hibernate cannot use automatic JDBC batching when persisting entities using the IDENTITY generator.
 * SEQUENCE allows using a database sequence object to generate identifier values. This is the best generation strategy when using JPA and Hibernate.
 * TABLE emulates the database sequence generator using a separate table. As I explained in this article, this is a terrible strategy, and you shouldn’t use it.
 * AUTO picks any of the previous strategy based on the underlying database capabilities.
 * 
 * @author andrea
 
 @GeneratedValue(strategy=GenerationType.AUTO) -> GENERA NEI LOG: org.hibernate.SQL : create global temporary table HTE_
 // PROVATE ANCHE QUESTE IMPOSTAZIONI SENZA SUCCESSO:
 # This was an Hibernate issue that has been solved in 6.2.0 :
# Spring Boot 3.1 upgrades to Hibernate 6.2, so upgrading SB to 3.1.x fixes the issue.
#spring.jpa.properties.hibernate.query.mutation_strategy=org.hibernate.query.sqm.mutation.internal.temptable.LocalTemporaryTableMutationStrategy
#spring.jpa.properties.hibernate.query.mutation_strategy=org.hibernate.query.sqm.mutation.internal.inline.InlineMutationStrategy
#spring.jpa.properties.hibernate.query.insert_strategy=org.hibernate.query.sqm.mutation.internal.temptable.LocalTemporaryTableInsertStrategy
#hibernate.query.mutation_strategy=org.hibernate.query.sqm.mutation.internal.inline.InlineMutationStrategy
hibernate.query.mutation_strategy.global_temporary.create_tables=false
hibernate.query.mutation_strategy.global_temporary.drop_tables=false
hibernate.query.mutation_strategy.persistent.create_tables=false
hibernate.query.mutation_strategy.persistent.drop_tables=false
hibernate.hql.bulk_id_strategy.global_temporary.create_tables=false
#spring.jpa.properties.hibernate.query.mutation_strategy.global_temporary.create_tables=false 
#spring.jpa.properties.hibernate.query.mutation_strategy.global_temporary.drop_tables=false
#spring.jpa.properties.hibernate.query.mutation_strategy=org.hibernate.query.sqm.mutation.internal.inline.InlineMutationStrategy
#spring.jpa.properties.hibernate.hql.bulk_id_strategy.persistent.create_tables=false
#spring.jpa.properties.hibernate.hql.bulk_id_strategy.persistent.drop_tables=false
#spring.jpa.properties.hibernate.hql.bulk_id_strategy.global_temporary.create_tables=false
#spring.jpa.properties.hibernate.hql.bulk_id_strategy.global_temporary.drop_tables=false

// ELIMINATO @GeneratedValue(strategy=GenerationType.AUTO) DALLE ENTITY COINVOLTE
 *
 */
@Data
//@EqualsAndHashCode(callSuper = false) IN CASO DI EREDITARIETA FRA ENTITY
@AllArgsConstructor
@NoArgsConstructor
@Builder
//PER01003: Deployment encountered SQL Exceptions:
//	PER01000: Got SQLException executing statement "CREATE TABLE USER (id BIGINT NOT NULL, password VARCHAR(255), username VARCHAR(255), PRIMARY KEY (id))\": java.sql.SQLSyntaxErrorException: Errore di sintassi: Encountered \"USER\" at line 1, column 14.
@Entity
@Table(name = "USERS") // schema = "SCHEMANAME")
//@JsonIgnoreProperties({"hibernateLazyInitializer"}) // When we fetch data from the database using a JPA Repository for the field which is being lazy-loaded from the parent entity, Hibernate returns an object that has all the fields of the class which are mapped to table along with hibernateLazyInitializer. Then when we serialize this entity in JSON String format, all the fields and hibernateLazyInitializer will be serialized. So, to avoid this unnecessary serialization, we use @JsonIgnoreProperties.
@NamedQuery(name="Users.findAll", query="SELECT U FROM Users U")
//@NamedStoredProcedureQuery( name = "VTerminali.getProcFindAll", 
//procedureName = "PROC_FIND_ALL"//, 
//parameters = {
//	@StoredProcedureParameter(mode = ParameterMode.IN, name = "x", type = String.class),
//	@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "out_cursor", type = void.class)
////  @StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "y", type = void.class) // operazione non consentita: Ordinal binding and Named binding cannot be combined!
//  @StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "y", type = void.class) // Cannot mix positional parameter with named parameter registrations;
//	},
//resultClasses = Users.class
//)

@NamedStoredProcedureQueries({
	
	@NamedStoredProcedureQuery( name = "Users.getProcFindAll", procedureName = "PROC_FIND_ALL" ), // resultClasses = Object.class),
	
	@NamedStoredProcedureQuery( name = "Users.getProcFindAll2", procedureName = "PROC_FIND_ALL2"), //, resultClasses = UsersLight[].class), // ResultSet.class
	
	@NamedStoredProcedureQuery(
			name = "Users.getProcFindAllIn", procedureName = "PROC_FIND_ALL_IN",
			parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "x", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "y", type = Integer.class)
			}),
//			resultClasses = Object[].class),
	
	@NamedStoredProcedureQuery(
			name = "Users.getProcFindAllOut", procedureName = "PROC_FIND_ALL_OUT",
			parameters = {
				@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y", type = String.class)
			}),
//			resultClasses = Object[].class),
	
	@NamedStoredProcedureQuery(
			name = "Users.getProcFindAllInOut", procedureName = "PROC_FIND_ALL_IN_OUT",
			parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "x", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y", type = Integer.class)
			}),
//			resultClasses = Integer.class),
	
	@NamedStoredProcedureQuery(
			name = "Users.getProcFindAllInOut2", procedureName = "PROC_FIND_ALL_IN_OUT2",
			parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "x", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y", type = String.class)
			}),
//			resultClasses = String.class),
	
	@NamedStoredProcedureQuery(
			name = "Users.getProcFindAllInOut3", procedureName = "PROC_FIND_ALL_IN_OUT3",
			parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "x", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y3", type = String.class)
			}),
//			resultClasses = Object[].class),
})
public class Users implements Serializable {

	private static final long serialVersionUID = 5161687612440883592L;

	// DA INSERIRE ANCHE NELLE ENTITY FIGLIE SE PRESENTI
//	@JsonIgnore // INSERITO PER RISOLVERE IL PROBLEMA: IL MODELMAPPER VALORIZZA CASUALMENTE L'ID QUINDI L'E.M. CREA UN RECORD NUOVO O VA IN CONFLITTO CON UNO ESISTENTE
	@Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "UTENTI_SEQ")
	@SequenceGenerator(name = "UTENTI_SEQ", sequenceName = "UTENTI_SEQUENCE", allocationSize = 1)
    @Column(name = "ID", nullable = false, updatable = false)
    private Long id;
//	private String id = UUID.randomUUID().toString();	
	
//	@Column(name="APPLICAZIONE_ID")                                    // insert into applicazione_configurazione (applicazione_id, configurazione_id, flag_autostart, flag_permission, operation, ordine_applicazioni, ordine_strumenti, visible, id) values (?, ?, ?, ?, ?, ?, ?, ?, ?)
//	@Column(name="APPLICAZIONE_ID", insertable=false, updatable=false) // insert into applicazione_configurazione (configurazione_id, flag_autostart, flag_permission, operation, ordine_applicazioni, ordine_strumenti, visible, id) values (?, ?, ?, ?, ?, ?, ?, ?) GENERA L'ECCEZIONE ORA-01400: impossibile inserire NULL in ("MDMV2"."APPLICAZIONE_CONFIGURAZIONE"."APPLICAZIONE_ID") DURANTE LA insert into applicazione_configurazione (configurazione_id
//	private Long applicazioneId;

//	@Id	
//	@UuidGenerator // org.hibernate.id.IdentifierGenerationException: Unknown integral data type for ids : java.lang.String
//  @GeneratedValue(strategy=GenerationType.AUTO) -> GENERA NEI LOG: org.hibernate.SQL : create global temporary table HTE_
//  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SSO_USERS_SEQUENCE")
//	@SequenceGenerator(name = "SSO_USERS_SEQUENCE", sequenceName = "SSO_USERS_SEQ", allocationSize = 1)
//  OK, MA CAMBIA IL VALORE CHE GLI IMPOSTO E QUINDI IN FASE DI CREAZIONE DA ERRORE
//	private String userid;
 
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
    
//    	@ManyToOne
	// SENZA JOINCOLUMN               from terminale terminale0_ left outer join clusters cluster1_ on terminale0_.cluster_id=cluster1_.id where terminale0_.id=?
//	@JoinColumn(name="CLUSTER_ID") // from terminale terminale0_ left outer join clusters cluster1_ on terminale0_.cluster_id=cluster1_.id where terminale0_.id=?
//	@JoinColumn(name="CLUSTER_ID", nullable=false) // from terminale terminale0_ inner join clusters cluster1_ on terminale0_.cluster_id=cluster1_.id where terminale0_.id=?
//	private Cluster cluster;
    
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
//	@OneToOne(mappedBy="user") // Caused by: org.hibernate.TransientPropertyValueException: object references an unsaved transient instance - save the transient instance before flushing : my.maven.project.entity.Users.details -> my.maven.project.entity.Details
    @OneToOne( mappedBy="user", cascade = {CascadeType.ALL}, fetch = FetchType.EAGER, orphanRemoval = true )
    private Details details;

	//bi-directional many-to-one association to Gruppi
	@ManyToOne
	@JoinColumn(name="ID_GROUP")
	private Groups groups;
    
	//bi-directional one-to-one association to Security
//	@OneToOne(mappedBy="user")
	@OneToOne(mappedBy = "user", cascade = {CascadeType.ALL}, fetch = FetchType.EAGER, orphanRemoval = true )
	private Security security;
	
//	@OneToMany( mappedBy="contatti", cascade={CascadeType.ALL}, fetch = FetchType.LAZY, orphanRemoval = true )
//	private Set<ContattoReports> contattoReports;
    // NELL'ALTRA ENTITY:
//	@ManyToOne(cascade=CascadeType.ALL, optional=true, fetch=FetchType.EAGER) // SE VENGONO ELIMINATI RECORD FIGLI, ELIMINA ANCHE IL PADRE
//	@JoinColumn(name="CONTATTO_ID")
//	@JoinColumn(name="CONTATTO_ID", nullable=false, unique = false, updatable = false, insertable = false)
//	private Contatti contatti;    
	
//		@Temporal(TemporalType.TIMESTAMP)
//	@Column(name="DATA_CONCLUSIONE")
//	@Column(name="DATA_CONCLUSIONE", columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP") // columnDefinition = "TIMESTAMP default getdate()"
//	@Column(name="DATA_CONCLUSIONE", columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
//	private Date/Timestamp dataConclusione;

//	@Temporal(TemporalType.TIMESTAMP) // @Temporal should only be set on a java.util.Date or java.util.Calendar
//	@Column(name="LAST_CONNECTION")
//	private LocalDate/LocalDateTime lastConnection;

//	@OneToMany( mappedBy="contatti", cascade={CascadeType.ALL}, fetch = FetchType.EAGER, orphanRemoval = true )
//	private List<ContattoReports> contattoReports;
    // ****** IN ContattoReports ********
//	@ManyToOne
//	@JoinColumn(name="CONTATTO_ID", nullable=false)
    //@NotFound(action = NotFoundAction.IGNORE)
//	private Contatti contatti;
//	
//	@Column(name = "REPORT_TYPE_ID")
////	private ReportType reportTypeId; // binding parameter [2] as [VARBINARY] - [ReportType(id=1, type=1)] ->  ORA-00932: tipi di dati incoerenti: previsto NUMBER, ottenuto BINARY
//	private Long reportTypeId;



	
//	public String toString(){
//    StringBuilder builder = new StringBuilder();
//    
//    builder.append(this.getId()).append(", ")
//      	   .append(this.getUsername()).append(", ")
//      	   .append(this.getPassword());
//
//    return builder.toString();
//}

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        LogScheduleEmailEntity that = (LogScheduleEmailEntity) o;
//        return idSchedule == that.idSchedule && Objects.equals(startdate, that.startdate) && Objects.equals(type, that.type) && Objects.equals(coincidence, that.coincidence);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(idSchedule, startdate, type, coincidence);
//    }

//	public boolean equals(Object other) {
//		if (this == other) {
//			return true;
//		}
//		if (!(other instanceof ApplicazioneConfigurazionePK)) {
//			return false;
//		}
//		ApplicazioneConfigurazionePK castOther = (ApplicazioneConfigurazionePK)other;
//		return 
//			(this.applicazioneId == castOther.applicazioneId)
//			&& (this.configurazioneId == castOther.configurazioneId);
//	}
//
//	public int hashCode() {
//		final int prime = 31;
//		int hash = 17;
//		hash = hash * prime + ((int) (this.applicazioneId ^ (this.applicazioneId >>> 32)));
//		hash = hash * prime + ((int) (this.configurazioneId ^ (this.configurazioneId >>> 32)));
//		
//		return hash;
//	}

}
