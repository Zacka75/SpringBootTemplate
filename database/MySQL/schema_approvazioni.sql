CREATE SCHEMA IF NOT EXISTS approvazioniDB;

#SHOW DATABASES;
#CREATE DATABASE IF NOT EXISTS approvazioniDB2;
#DROP DATABASE approvazioniDB2;

CREATE USER 'approvazioneuser'@'%' IDENTIFIED BY 'approvazionepass';
GRANT USAGE ON *.* TO approvazioneuser@'%';
GRANT ALL PRIVILEGES ON approvazioniDB.* TO approvazioneuser@'%';

#SHOW TABLES;
#SHOW SCHEMAS;
#DESCRIBE USERS;

USE approvazioniDB;

#ONE-TO-ONE: https://www.baeldung.com/jpa-one-to-one - https://www.bezkoder.com/jpa-one-to-one/ - https://www.callicoder.com/hibernate-spring-boot-jpa-one-to-one-mapping-example/
#ONE-TO-MANY: https://www.bezkoder.com/jpa-one-to-many/ - https://www.callicoder.com/hibernate-spring-boot-jpa-one-to-many-mapping-example/
#MANY-TO-MANY: https://www.bezkoder.com/jpa-many-to-many/ - https://www.callicoder.com/hibernate-spring-boot-jpa-many-to-many-mapping-example/

CREATE TABLE IF NOT EXISTS APPROVAZIONI (
    ID           BIGINT AUTO_INCREMENT PRIMARY KEY,
    REQUEST_USER VARCHAR(20) NOT NULL,
    OPERATION    CHAR(1) NOT NULL,
    REQUEST_DATE TIMESTAMP NOT NULL,
    RESULT_DATE  TIMESTAMP,
    STATUS       CHAR(1) NOT NULL,
--    INFO	     BLOB NOT NULL
    INFO	     JSON NOT NULL
);
#ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8_general_ci

ALTER TABLE APPROVAZIONI MODIFY COLUMN STATUS CHAR(1) NOT NULL COMMENT
    '0: PENDING,
     1: PENDING,
     2: DONE,
     3: REJECTED';

ALTER TABLE APPROVAZIONI MODIFY COLUMN INFO	JSON NOT NULL COMMENT 'JSON DELLA RICHIESTA DI APPROVAZIONE';
   
-- CREATE UNIQUE INDEX APPROVAZIONI_IDX ON APPROVAZIONI (REQUEST_USER, STATUS);
CREATE INDEX APPROVAZIONI_IDX ON APPROVAZIONI (REQUEST_USER, STATUS); 

CREATE TABLE APPROVAZIONI_SEQUENCE (
  NEXT_VAL BIGINT(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

INSERT INTO APPROVAZIONI_SEQUENCE VALUES(0);