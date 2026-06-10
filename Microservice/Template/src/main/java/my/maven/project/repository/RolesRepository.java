package my.maven.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import my.maven.project.entity.Roles;

/**
 * 
 * @author andrea
 * @Created 04 Maggio 2023
 *
 */
@Repository
public interface RolesRepository extends JpaRepository<Roles, Long> {

}
