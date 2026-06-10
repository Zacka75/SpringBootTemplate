package my.maven.project.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import my.maven.project.entity.Users;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2020
 * @Updated 15 Settembre 2023
 *
 */
@Repository
public interface UsersRepository extends CrudRepository<Users, String> {
	
	Optional<Users> findByUsername(String username);

}