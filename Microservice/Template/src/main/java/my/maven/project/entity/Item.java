//package ch.maxant.generic_jca_adapter.demo;
//
//import java.io.Serializable;
//
//import javax.persistence.Column;
//import javax.persistence.Entity;
//import javax.persistence.Id;
//import javax.persistence.Table;
//
///**
// * https://dev.mysql.com/doc/refman/8.0/en/xa.html
// * 
// * sudo docker run -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -e MYSQL_USER=andrea -e MYSQL_PASSWORD=andrea -e MYSQL_DATABASE=AndreaDB mysql
// * 
// * CREATE TABLE AndreaDB.ITEM (ID varchar(100) NOT NULL,NAME varchar(100) NULL,VALUE varchar(100) NULL) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
// * 
// * ALTER TABLE AndreaDB.ITEM ADD CONSTRAINT ITEM_PK PRIMARY KEY (ID);
// * 
// * mysql -h localhost -P 3306 --protocol=TCP -u andrea -pandrea AndreaDB
// * 
// * XA START 'xatest';
// * INSERT INTO ITEM(ID,NAME,VALUE) VALUE (1,'KEY','VALUE'); // Query OK, 1 row affected (0,00 sec) MA NON COMMITTATA
// * XA END 'xatest';
// * XA PREPARE 'xatest';
// * XA COMMIT 'xatest'; // Query OK, 0 rows affected (0,04 sec) RECORD COMMITTATO
// * XA ROLLBACK 'xatest';
// * XA RECOVER [CONVERT XID]
// * 
// * 
// * sudo docker run --name oracle --privileged -p 1521:1521 absolutapps/oracle-12c-ee (12.1.0.2.0)
// * sudo docker run --name oracle --privileged -v $(pwd)/oradata:/u01/app/oracle -p 1521:1521 absolutapps/oracle-12c-ee -> ls: cannot access /u01/app/oracle/oradata/orcl: No such file or directory
// * 
// * sudo docker exec -it oracle bash -c "source /home/oracle/.bashrc; sqlplus /nolog"
// * 
// * SQL> connect sys as sysdba;
// * Enter password: oracle
// * 
// * DROP USER AndreaUSR CASCADE;
//
//CREATE USER ANDREAUSR IDENTIFIED BY ANDREAUSR;
//--SELECT * FROM dba_users;
//
//GRANT CREATE SESSION TO ANDREAUSR;
//
//ALTER USER ANDREAUSR QUOTA UNLIMITED ON USERS; 
//-- GRANT UNLIMITED TABLESPACE TO ANDREAUSR;
//-- ALTER USER ANDREAUSR QUOTA 100M ON USERS;
//
//ALTER SESSION SET current_schema = ANDREAUSR;
//
//GRANT ALL PRIVILEGES TO ANDREAUSR;
//
//CREATE TABLE ITEM ("ID" NUMBER(10) NOT NULL, "NAME" VARCHAR2(32) NOT NULL, "VALUE" VARCHAR2(255) NOT NULL, CONSTRAINT "ITEM_PK" PRIMARY KEY ("ID"));
//
//
//
//select value from v$parameter where name='service_names'
// *
// * @author andrea
// *
// */
//@Entity
////@Table(name = "ITEM")
////@Table(name = "Item", schema = "AndreaDB")
//public class Item implements Serializable {
//	
//	private static final long serialVersionUID = 8056871939114027953L;
//
//	@Id 
////    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CLUSTER_TERMINALI_GEN")
////    @SequenceGenerator(name = "CLUSTER_TERMINALI_GEN", sequenceName = "CLUSTER_TERMINALI_ID_SEQ", allocationSize = 1)
//	private Long id;
//	
//	private String name;
//	
//	@Column(name = "VALUE")
//	private String desc;
//	
//	public Long getId() {
//		return id;
//	}
//
//	public void setId(Long id) {
//		this.id = id;
//	}
//
//	public String getName() {
//		return name;
//	}
//
//	public void setName(String name) {
//		this.name = name;
//	}
//
//	public String getDesc() {
//		return desc;
//	}
//
//	public void setDesc(String desc) {
//		this.desc = desc;
//	}
//	
//}