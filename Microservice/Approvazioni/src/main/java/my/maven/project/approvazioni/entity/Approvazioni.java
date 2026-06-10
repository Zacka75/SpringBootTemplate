package my.maven.project.approvazioni.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import my.maven.project.approvazioni.enums.Status;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 06 Ottobre 2022
 * 
 */
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="APPROVAZIONI")
public class Approvazioni implements Serializable {

	private static final long serialVersionUID = 6226027554433550619L;

	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "APPROVAZIONI_GEN")
    @SequenceGenerator(name = "APPROVAZIONI_GEN", sequenceName = "APPROVAZIONI_SEQUENCE", allocationSize = 1)
	private Long id;
	
	@Column(name="REQUEST_USER")
	private String requestUser;
	
	private String operation;

	@Column(name="REQUEST_DATE")
	private LocalDateTime requestDate;
	
	@Column(name="RESULT_DATE")
	private LocalDateTime resultDate;
	
	private Status status;

	// SQL Error: 3144, SQLState: 22001 : Data truncation: Cannot create a JSON value from a string with CHARACTER SET 'binary'.
	// SlowQuery: 29 milliseconds. SQL: 'com.mysql.cj.jdbc.ClientPreparedStatement: insert into APPROVAZIONI (info, operation, REQUEST_DATE, REQUEST_USER, RESULT_DATE, status, id) values ('** STREAM DATA **', 'C', '2023-06-01 17:07:28.87', 'user', ** BYTE ARRAY DATA **, 0, 5)'
//	@Lob 
	private String info;

}