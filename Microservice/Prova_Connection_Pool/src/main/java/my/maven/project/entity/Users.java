package my.maven.project.entity;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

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
 *
 */
@Entity
@Table(name = "USERS") // schema = "SCHEMANAME")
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

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Boolean getEnable() {
		return enable;
	}

	public void setEnable(Boolean enable) {
		this.enable = enable;
	}

	public LocalDate getDataCreazione() {
		return dataCreazione;
	}

	public void setDataCreazione(LocalDate dataCreazione) {
		this.dataCreazione = dataCreazione;
	}

	public LocalDate getDataAttivazione() {
		return dataAttivazione;
	}

	public void setDataAttivazione(LocalDate dataAttivazione) {
		this.dataAttivazione = dataAttivazione;
	}

	public LocalDate getDataAggiornamento() {
		return dataAggiornamento;
	}

	public void setDataAggiornamento(LocalDate dataAggiornamento) {
		this.dataAggiornamento = dataAggiornamento;
	}

	public LocalDate getDataDisattivazione() {
		return dataDisattivazione;
	}

	public void setDataDisattivazione(LocalDate dataDisattivazione) {
		this.dataDisattivazione = dataDisattivazione;
	}
    
}
