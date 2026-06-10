package my.maven.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import my.maven.project.entity.StoricoOperazioni;

/**
 * 
 * @author andrea
 * @Created 25 Giugno 2024
 *
 */
@Repository
public interface StoricoOperazioniRepository extends JpaRepository<StoricoOperazioni, Long> {

}
