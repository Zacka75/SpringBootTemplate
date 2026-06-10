package my.maven.project.entity;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
//PER01003: Deployment encountered SQL Exceptions:
//	PER01000: Got SQLException executing statement "CREATE TABLE USER (id BIGINT NOT NULL, password VARCHAR(255), username VARCHAR(255), PRIMARY KEY (id))\": java.sql.SQLSyntaxErrorException: Errore di sintassi: Encountered \"USER\" at line 1, column 14.
@Entity
@Table(name = "GRUPPI")
//@Table(name = "GROUPS", schema = "SCHEMANAME")
//@SequenceGenerator(name = "GROUPS_SEQUENCE", sequenceName = "S_GRUPPI_SEQUENCE", allocationSize = 1)
public class Groups implements Serializable {

	private static final long serialVersionUID = 5161687612440883592L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "GROUPS_SEQUENCE")
    @Column(name = "ID", nullable = false, updatable = false)
    private Long id;
 
	@Column(name="CODE")
	private String code;
	
	@Column(name="DESCRIPTION")
	private String description;
    
    @Column(name="IS_ENABLED")
	private Boolean enable;
    
//    @ManyToMany(mappedBy = "groupList", fetch = FetchType.LAZY)
//    //org.hibernate.AnnotationException: Associations marked as mappedBy must not define database mappings like @JoinTable or @JoinColumn: my.maven.project.entity.Groups.userList
////	@JoinTable(name = "USER_GROUP_VMS", joinColumns = {
////			@JoinColumn(name = "ID_USER", referencedColumnName = "ID") }, inverseJoinColumns = {
////					@JoinColumn(name = "ID_GROUP", referencedColumnName = "ID") })
//	private List<Users> userList;
//	//bi-directional many-to-many association to User
//	@ManyToMany(fetch=FetchType.EAGER)
//	@JoinTable(
//		name="USER_GROUP"
//		, joinColumns={
//			@JoinColumn(name="ID_GROUP")
//			}
//		, inverseJoinColumns={
//			@JoinColumn(name="ID_USER")
//			}
//		)
//	private List<Users> users;
//	
//    // Exception: org.springframework.dao.InvalidDataAccessApiUsageException: org.hibernate.TransientObjectException: object references an unsaved transient instance - save the transient instance before flushing: my.maven.project.entity.Roles; nested exception is java.lang.IllegalStateException: org.hibernate.TransientObjectException: object references an unsaved transient instance - save the transient instance before flushing: my.maven.project.entity.Roles -> cascade = {CascadeType.ALL}
//	@ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.ALL})
//	@JoinTable(name = "GROUP_ROLE", 
//		joinColumns        = { @JoinColumn(name = "ID_GROUP", referencedColumnName = "ID") }, 
//		inverseJoinColumns = { @JoinColumn(name = "ID_ROLE", referencedColumnName = "ID") }
//	)
//	private List<Roles> roleList;
    
	//bi-directional many-to-one association to Role
	@ManyToOne
	@JoinColumn(name="ID_ROLE")
	@ToString.Exclude // INSERITA IN QUANTO ALCUNI TEST VANNO IN StackOverflowError 
	private Roles role;

	//bi-directional many-to-one association to User
	@OneToMany(mappedBy="groups", fetch=FetchType.EAGER)
	@ToString.Exclude
	private List<Users> users;

}
