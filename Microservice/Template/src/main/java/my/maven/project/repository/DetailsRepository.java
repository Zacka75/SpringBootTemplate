package my.maven.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import my.maven.project.entity.Details;

@Repository
//public interface TemplateRepository extends Repository<Users, Long> {
//public interface TemplateRepository extends CrudRepository<Users, Long> {
//public interface TemplateRepository extends PagingAndSortingRepository<Users, Long> {
public interface DetailsRepository extends JpaRepository<Details, Long> {
	
}
