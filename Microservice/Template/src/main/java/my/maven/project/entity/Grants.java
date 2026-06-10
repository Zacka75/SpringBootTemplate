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
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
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
@Table(name = "GRANTS")
//@Table(name = "GRANTS", schema = "SCHEMANAME")
//@SequenceGenerator(name = "GRANT_OPERATION_SEQUENCE", sequenceName = "S_GRANT_OPERATION", allocationSize = 1)
public class Grants implements Serializable {

	private static final long serialVersionUID = 5161687612440883592L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "GRANT_SEQUENCE")
    @Column(name = "ID", nullable = false, updatable = false)
    private Long id;
 
	@Column(name="CODE")
	private String code;
	
	@Column(name="DESCRIPTION")
	private String description;
    
    @Column(name="IS_ENABLED")
	private Boolean enabled;
    
//    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "grantList")
//	private List<Roles> roleList;
	//bi-directional many-to-many association to Role
	@ManyToMany(fetch=FetchType.EAGER)
	@JoinTable(
		name="ROLE_GRANT"
		, joinColumns={
			@JoinColumn(name="ID_GRANT")
			}
		, inverseJoinColumns={
			@JoinColumn(name="ID_ROLE")
			}
		)
	private List<Roles> roles;

}
