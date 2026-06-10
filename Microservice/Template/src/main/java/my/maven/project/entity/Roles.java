package my.maven.project.entity;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
//PER01003: Deployment encountered SQL Exceptions:
//	PER01000: Got SQLException executing statement "CREATE TABLE USER (id BIGINT NOT NULL, password VARCHAR(255), username VARCHAR(255), PRIMARY KEY (id))\": java.sql.SQLSyntaxErrorException: Errore di sintassi: Encountered \"USER\" at line 1, column 14.
@Entity
@Table(name = "ROLES")
//@Table(name = "ROLES", schema = "SCHEMANAME")
//@SequenceGenerator(name = "ROLE_SEQUENCE", sequenceName = "ROLE_SEQUENCE", allocationSize = 1)
public class Roles implements Serializable {

	private static final long serialVersionUID = 5161687612440883592L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ROLE_SEQUENCE")
    @Column(name = "ID", nullable = false, updatable = false)
    private Long id;
 
	@Column(name="CODE")
	private String code;
	
	@Column(name="DESCRIPTION")
	private String description;
    
    @Column(name="IS_ENABLED")
	private Boolean enable;

//    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "roleList")
//	private List<Groups> groupList;
//	
//    // Exception: org.springframework.dao.InvalidDataAccessApiUsageException: org.hibernate.TransientObjectException: object references an unsaved transient instance - save the transient instance before flushing: my.maven.project.entity.Grants; nested exception is java.lang.IllegalStateException: org.hibernate.TransientObjectException: object references an unsaved transient instance - save the transient instance before flushing: my.maven.project.entity.Grants -> cascade = {CascadeType.ALL}
//	@ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.ALL})
//	@JoinTable(name = "ROLE_GRANT", 
//		joinColumns        = { @JoinColumn(name = "ID_ROLE", referencedColumnName = "ID") }, 
//		inverseJoinColumns = { @JoinColumn(name = "ID_GRANT", referencedColumnName = "ID") }
//	)
//	private List<Grants> grantList;
    
	//bi-directional many-to-many association to Grant
	@ManyToMany(mappedBy="roles", fetch=FetchType.EAGER)
//	private List<Grants> grants; // org.hibernate.loader.MultipleBagFetchException: cannot simultaneously fetch multiple bags: [my.maven.project.entity.Roles.grants, my.maven.project.entity.Roles.gruppis]
	private Set<Grants> grants;
	
	//bi-directional many-to-one association to Gruppi
	@OneToMany(mappedBy="role", fetch=FetchType.EAGER)
	private List<Groups> gruppis;

}
