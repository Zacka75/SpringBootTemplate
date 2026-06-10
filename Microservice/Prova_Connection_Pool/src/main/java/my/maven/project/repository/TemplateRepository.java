package my.maven.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import my.maven.project.entity.Users;

@Repository
public interface TemplateRepository extends JpaRepository<Users, Long> {
	
}
