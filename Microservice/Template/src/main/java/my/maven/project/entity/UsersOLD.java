//package my.maven.project.entity;
//
//import java.io.Serializable;
//
//import javax.persistence.Column;
//import javax.persistence.Entity;
//import javax.persistence.GeneratedValue;
//import javax.persistence.GenerationType;
//import javax.persistence.Id;
//import javax.persistence.Table;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
////@EqualsAndHashCode(callSuper = false) IN CASO DI EREDITARIETA FRA ENTITY
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//@Entity
//@Table(name = "USERS")
////@SequenceGenerator(name = "USERS_SEQUENCE", sequenceName = "S_USERS", allocationSize = 1)
//public class UsersOLD implements Serializable {
//	
//	private static final long serialVersionUID = -926775325027208664L;
//	
//	// DA INSERIRE ANCHE NELLE ENTITY FIGLIE SE PRESENTI
//	@JsonIgnore
//	private Long id; // IL MODELMAPPER VALORIZZA CASUALMENTE L'ID E CREA UN RECORD NUOVO O VA IN CONFLITTO CON UNO ESISTENTE
//
//	@Id
//	@Column(name="USER_ID")
//	@GeneratedValue(strategy = GenerationType.AUTO)
////	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "USERS_SEQUENCE")
//	private Long userId;
////	private String id = UUID.randomUUID().toString();
//	
////	@Column(name="APPLICAZIONE_ID")                                    // insert into applicazione_configurazione (applicazione_id, configurazione_id, flag_autostart, flag_permission, operation, ordine_applicazioni, ordine_strumenti, visible, id) values (?, ?, ?, ?, ?, ?, ?, ?, ?)
////	@Column(name="APPLICAZIONE_ID", insertable=false, updatable=false) // insert into applicazione_configurazione (configurazione_id, flag_autostart, flag_permission, operation, ordine_applicazioni, ordine_strumenti, visible, id) values (?, ?, ?, ?, ?, ?, ?, ?) GENERA L'ECCEZIONE ORA-01400: impossibile inserire NULL in ("MDMV2"."APPLICAZIONE_CONFIGURAZIONE"."APPLICAZIONE_ID") DURANTE LA insert into applicazione_configurazione (configurazione_id
////	private Long applicazioneId;
//
//	@Column(name="USERNAME")
//	private String username;
//
//	@Column(name="PASSWORD")
//	private String password;
//	
////	@OneToMany( mappedBy="contatti", cascade={CascadeType.ALL}, fetch = FetchType.LAZY, orphanRemoval = true )
////	private Set<ContattoReports> contattoReports;
//    // NELL'ALTRA ENTITY:
////	@ManyToOne(cascade=CascadeType.ALL, optional=true, fetch=FetchType.EAGER) // SE VENGONO ELIMINATI RECORD FIGLI, ELIMINA ANCHE IL PADRE
////	@JoinColumn(name="CONTATTO_ID")
////	@JoinColumn(name="CONTATTO_ID", nullable=false, unique = false, updatable = false, insertable = false)
////	private Contatti contatti;    
//	
////		@Temporal(TemporalType.TIMESTAMP)
////	@Column(name="DATA_CONCLUSIONE")
////	@Column(name="DATA_CONCLUSIONE", columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP") // columnDefinition = "TIMESTAMP default getdate()"
////	@Column(name="DATA_CONCLUSIONE", columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
////	private Date/Timestamp dataConclusione;
//
////	@Temporal(TemporalType.TIMESTAMP) // @Temporal should only be set on a java.util.Date or java.util.Calendar
////	@Column(name="LAST_CONNECTION")
////	private LocalDate/LocalDateTime lastConnection;
//
////	@OneToMany( mappedBy="contatti", cascade={CascadeType.ALL}, fetch = FetchType.EAGER, orphanRemoval = true )
////	private List<ContattoReports> contattoReports;
//    // ****** IN ContattoReports ********
////	@ManyToOne
////	@JoinColumn(name="CONTATTO_ID", nullable=false)
//    //@NotFound(action = NotFoundAction.IGNORE)
////	private Contatti contatti;
////	
////	@Column(name = "REPORT_TYPE_ID")
//////	private ReportType reportTypeId; // binding parameter [2] as [VARBINARY] - [ReportType(id=1, type=1)] ->  ORA-00932: tipi di dati incoerenti: previsto NUMBER, ottenuto BINARY
////	private Long reportTypeId;
//
//
////    @Id
////    @Column(name = "ID")
////    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "LOG_SCHEDULE_EMAIL_GEN")
////    @SequenceGenerator(sequenceName = "S_LOG_SCHEDULE_EMAIL", name = "LOG_SCHEDULE_EMAIL_GEN", allocationSize = 1)
////    private Long idSchedule;
////    @Column(name = "STARTDATE")
////    private Date startdate;
////    @Column(name = "TYPE")
////    private String type;
////    @Column(name = "COINCIDENCE")
////    private String coincidence;
////
////    @OneToMany(mappedBy = "schedule", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
////    private List<LogScheduleAnaMailEntity> mailingList;
////
////    @Override
////    public boolean equals(Object o) {
////        if (this == o) return true;
////        if (o == null || getClass() != o.getClass()) return false;
////        LogScheduleEmailEntity that = (LogScheduleEmailEntity) o;
////        return idSchedule == that.idSchedule && Objects.equals(startdate, that.startdate) && Objects.equals(type, that.type) && Objects.equals(coincidence, that.coincidence);
////    }
////
////    @Override
////    public int hashCode() {
////        return Objects.hash(idSchedule, startdate, type, coincidence);
////    }
//
////	public boolean equals(Object other) {
////		if (this == other) {
////			return true;
////		}
////		if (!(other instanceof ApplicazioneConfigurazionePK)) {
////			return false;
////		}
////		ApplicazioneConfigurazionePK castOther = (ApplicazioneConfigurazionePK)other;
////		return 
////			(this.applicazioneId == castOther.applicazioneId)
////			&& (this.configurazioneId == castOther.configurazioneId);
////	}
////
////	public int hashCode() {
////		final int prime = 31;
////		int hash = 17;
////		hash = hash * prime + ((int) (this.applicazioneId ^ (this.applicazioneId >>> 32)));
////		hash = hash * prime + ((int) (this.configurazioneId ^ (this.configurazioneId >>> 32)));
////		
////		return hash;
////	}
//
//}
