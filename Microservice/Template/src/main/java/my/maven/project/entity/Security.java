package my.maven.project.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="SECURITY")
public class Security implements Serializable {

	private static final long serialVersionUID = -1000491438149321377L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="ID_SECURITY")
	private long idSecurity;

	@Column(name="HASH_PASSWORD")
	private String hashPassword;

	//bi-directional one-to-one association to User
	@OneToOne
//	@JoinColumn(name="ID_SECURITY")
	@JoinColumn(name="ID_SECURITY", nullable=false)
	private Users user;

}