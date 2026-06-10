package my.maven.project.repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import javax.persistence.LockModeType;
import javax.persistence.QueryHint;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;
import org.springframework.data.web.PageableDefault;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Repository;

import my.maven.project.entity.Users;

/*
 *
 * spring boot transaction lock
 * https://www.baeldung.com/java-jpa-transaction-locks
 * https://stackoverflow.com/questions/58786195/what-is-the-relation-between-spring-transactional-and-spring-lock-annotation
 * https://medium.com/javarevisited/concurrency-and-locking-on-databases-daa14e2aa68d
 * https://blog.mimacom.com/testing-optimistic-locking-handling-spring-boot-jpa/
 * https://blog.mimacom.com/testing-pessimistic-locking-handling-spring-boot-jpa/
 *
 * https://stackoverflow.com/questions/60622940/how-to-make-findby-with-composite-key-in-spring-data-jpa-hibernate-embedde
 *
*/
@Repository
//public interface TemplateRepository extends Repository<Users, Long> {
//public interface TemplateRepository extends CrudRepository<Users, Long> {
//public interface TemplateRepository extends PagingAndSortingRepository<Users, Long> {
public interface TemplateRepository extends JpaRepository<Users, Long> {
	
	boolean existsByUsernameIgnoreCase(String username);
	
	boolean existsByUsernameIn(List<String> usernames);
	
	boolean existsByIdIn(List<Long> ids);
	
    boolean existsByUsernameIgnoreCaseAndIdIsNot(@Param("username") String username, @Param("id") Long id);
    
	@Nullable
	boolean existsByUsernameIgnoreCaseAndPassword(String nome, String password);

	
	Page<Users> findAll( @PageableDefault(size = 10) Pageable pageable ); 
	
	
	@Lock(LockModeType.PESSIMISTIC_READ) // from contatti contatti0_ for update - OK
//    @Lock(LockModeType.PESSIMISTIC_WRITE) // from contatti contatti0_ for update - OK
//    @Lock(LockModeType.PESSIMISTIC_FORCE_INCREMENT) // from contatti contatti0_ for update nowait - org.hibernate.AssertionFailure: cannot force version increment on non-versioned entity
//    @Lock(LockModeType.READ) // from contatti contatti0_ - Resolved [org.springframework.orm.jpa.JpaSystemException: Unable to perform beforeTransactionCompletion callback: null; nested exception is org.hibernate.HibernateException: Unable to perform beforeTransactionCompletion callback: null]
//    @Lock(LockModeType.WRITE) // from contatti contatti0_ - : Exception: org.springframework.orm.jpa.JpaSystemException: Unable to perform beforeTransactionCompletion callback: cannot force version increment on non-versioned entity; nested exception is org.hibernate.HibernateException: Unable to perform beforeTransactionCompletion callback: cannot force version increment on non-versioned entity
//    @Lock(LockModeType.OPTIMISTIC) // from contatti contatti0_ - Exception: org.springframework.orm.jpa.JpaSystemException: Unable to perform beforeTransactionCompletion callback: null; nested exception is org.hibernate.HibernateException: Unable to perform beforeTransactionCompletion callback: null
//    @Lock(LockModeType.OPTIMISTIC_FORCE_INCREMENT) // from contatti contatti0_ - Exception: org.springframework.orm.jpa.JpaSystemException: Unable to perform beforeTransactionCompletion callback: cannot force version increment on non-versioned entity; nested exception is org.hibernate.HibernateException: Unable to perform beforeTransactionCompletion callback: cannot force version increment on non-versioned entity
    @QueryHints({@QueryHint(name = "jakarta.persistence.lock.timeout", value = "2000")}) // from contatti contatti0_ for update wait 2
    // Resolved [org.springframework.dao.CannotAcquireLockException: could not extract ResultSet; SQL [n/a]; nested exception is org.hibernate.exception.LockTimeoutException: could not extract ResultSet]
    List<Users> findAll();
    
	
	Optional<List<Users>> findAllUsersByIdIn(List<Long> ids);
	List<Users> findUsersByIdIn(List<Long> ids);

	List<Users> findAllByIdIn(List<Long> ids);

	List<Users> findByIdIn(List<Long> ids);
	
    // IN Customers:  private Set<Order> orders = new HashSet<>();
//	@Join(value = "orders", type = Join.Type.FETCH)
//    Collection<Users> findByName(String name);
    Collection<Users> findByUsernameLike(String username);   
    
    @Query(value = "SELECT * FROM USERS WHERE USERNAME LIKE %:username%", nativeQuery = true)
    List<Users> findByUsernameLikeNative(String username);
    
    Collection<Users> findByUsernameContains(String username); 
    
    Collection<Users> findByUsernameContainingIgnoreCase(String username); // where upper(users0_.username)=upper(?)
    
    List<Users> findAllByUsernameAndPasswordIsNotNull(Long username);
    
    Optional<Users> findByUsernameEquals(@Param("username")String username);
    
    Optional<Users> findByUsername(String username);

    @Query("select u from Users u inner join fetch u.details d where d.name in :nome")
    Optional<Users> findByUsernameNamed(@Param("nome") String nome);
    
    @Query(value = "SELECT * FROM USERS INNER JOIN DETAILS d WHERE D.NAME in :nome", nativeQuery = true)
    Optional<Users> findByUsernameNative(@Param("nome") String nome);
    
	
	@Query("select u from Users u where u.username = ?1")
	Users findByUsername2(String username);
	
	Users findUsersByUsername(@Param("username") String username);
	
	@Query("select u from Users u where u.username = :username")
	Users findUsersByUsername2(@Param("username") String username);
	
	@Query(value = "SELECT * FROM USERS WHERE USERNAME = ?1", nativeQuery = true)
	Users findUsersByUsernameNative(String username);
    
	
////  @Query("select p from PosDeviceLightEntity p where p.type = :type and p.status != my.maven.project.utis.enums.Status.UNINSTALLED")
//  @Query(value = "SELECT * FROM POS_DEVICE P WHERE P.TYPE = :type AND P.STATUS != 3", nativeQuery = true)
//  Optional<List<PosDeviceLightEntity>> findAllByTypeEqualsAndStatusNotUninstalled(@Param("type") Long type);
    
  //List<AssistanceSession> findByStatusInAndTerminalidIn(List<SessionStatus> statusList, List<String> idList);   

    
    @Query("select u from Users u inner join fetch u.groups g where g.id in (:ids)")
    List<Users> findAllByGruppiIn(@Param("ids") List<Long> idsGruppi);

    @Query("select u from Users u where u.username like :username")
    Optional<List<Users>> findByUsernameLike2(String username); 
    
    Optional<Users> findFirstByidEquals(String id);


    // SCOPPIA IN CASO DI UN CAMPO DI RICERCA A NULL
    List<Users> findByUsernameLikeIgnoreCaseOrPasswordLikeIgnoreCase(@Param("username")String username, @Param("password")String password);
    List<Users> findByUsernameContainsIgnoreCaseOrPasswordContainsIgnoreCase(String username, String password);
    List<Users> findByUsernameContainingIgnoreCaseOrPasswordContainingIgnoreCase(String username, String password);
    
    
    @Query("select u from Users u order by u.id desc, u.username desc")
    Iterable<Users> findAllSorted();
    
    List<Users> findAllByDataDisattivazioneIsGreaterThanOrderByDataDisattivazioneDesc(LocalDate date);
	
    List<Users> findAllByDataDisattivazioneIsLessThanEqualOrderByDataDisattivazioneAsc(LocalDate date);
    
    List<Users> findByDataDisattivazioneBefore(LocalDate date);
    
    @Query("select u from Users u inner join fetch u.details d where :date >= u.dataAttivazione and u.dataDisattivazione > :date order by u.dataAttivazione desc, u.id desc")
    List<Users> findByDataDisattivazione(LocalDate date);
    
    
    @Query("select u from Users u where ( u.username like :username OR :username is null ) AND ( u.password like :password OR :password is null )")
    List<Users> findByFilter(@Param("username") String username, @Param("password") String password);
  
	
	// Not supported for DML operations [delete from ...
    @Modifying //Whenever you are trying to modify a record in db, you have to mark it as @Modifying, which instruct Spring that it can modify existing records.
	//The modifying queries can only use void or int/Integer as return type, otherwise it will throw an exception.
    @Query("delete from Users u where u.groups.id = :groupId")
    int removeByIdNamed(Long groupId);
  
    @Modifying
    @Query(value="DELETE FROM USERS WHERE ID_GROUP = ?1", nativeQuery = true)
    void removeByGropuIdNative(Long groupId);
  
    @Modifying
    void deleteById(Long ids);
  
    @Modifying
    int removeByIdIn(List<Long> ids);
  
    @Modifying
    void deleteByDataDisattivazioneBetween(String startDate, String endDate);
  
  
    @Modifying
    @Query("update Users u set u.password = :password where u.id in :ids")
    int updatePasswords(@Param("password") String password, List<Long> ids);

    @Modifying
    @Query("update Users u set u.password = :password where u.id = :id")
    int updatePassword(@Param("password") String password, Long id);

//    int updatePasswordById(@Param("password") String password, @Param("id")Long id); // SI PUO' FARE?
    
//    @Modifying
//    @Query(value = "INSERT INTO myTable VALUES (:attributeName, :attributeValue)", nativeQuery = true)
//    void insertMyTable(@Param("attributeName") @NotNull String attributeName, @Param("attributeValue") @NotNull String attributeValue);
    
	

//    @Query("select new my.maven.project.entity.Users(u.id,COUNT(u.id)) from Users u group by u.enable") // Unable to locate appropriate constructor on class [my.maven.project.entity.Users]. Expected arguments are: long, long [select new my.maven.project.entity.Users(u.id,COUNT(u)) from my.maven.project.entity.Users u group by u.enable]
//    List<Users> findGroupByJPQL1();
//    
//    @Query("select new my.maven.project.entity.Users(u.id,COUNT(u)) from Users u group by u.enable") // Unable to locate appropriate constructor on class [my.maven.project.entity.Users]. Expected arguments are: long, long [select new my.maven.project.entity.Users(u.id,COUNT(u)) from my.maven.project.entity.Users u group by u.enable]
//    List<Users> findGroupByJPQL2();
    
    @Query("select count(u) from Users u group by u.enable")
    List<Users> findGroupByJPQL();
    
    @Query(value ="SELECT COUNT(*) FROM USERS U GROUP BY U.ENABLE", nativeQuery = true)
    List<Users> findGroupByNative();

}
