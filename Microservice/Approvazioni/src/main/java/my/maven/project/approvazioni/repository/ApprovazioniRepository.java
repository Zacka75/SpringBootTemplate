package my.maven.project.approvazioni.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import my.maven.project.approvazioni.entity.Approvazioni;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 06 Ottobre 2022
 * 
 */
@Repository
public interface ApprovazioniRepository extends JpaRepository<Approvazioni, Long> {
	
	@Query("select a from Approvazioni a where (a.requestUser = :user OR :user is null) AND a.status = my.maven.project.approvazioni.enums.Status.PENDING order by a.requestDate asc")
	List<Approvazioni> findAllByRequestUserAndStatusPending(String user);
	
	@Query("select a from Approvazioni a where (a.requestUser = :user OR :user is null) AND a.status != my.maven.project.approvazioni.enums.Status.PENDING order by a.requestDate asc")
	List<Approvazioni> findAllByRequestUserAndStatusNotPending(String user);
	
}
