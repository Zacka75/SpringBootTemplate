package my.maven.project.repository;

//import org.omg.CORBA.PERSIST_STORE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import my.maven.project.entity.Users;

/**
 * IN CASO D'ERRORE Type cannot be null VERIFICARE CHE IN OUTPUT ANZICHE' AVERE List<Users> IMPOSTARE Users[]
 * 
 * @author andrea
 *
 */
@Repository
public interface ProcedureRepository extends JpaRepository<Users, Long> {
	
	@Procedure
	void PROC_FIND_ALL();
	@Procedure
	Users[] PROC_FIND_ALL2(); // {call PROC_FIND_ALL2(?)} NOK: Parameter number 1 is not an OUT parameter
	@Procedure
	Object[] PROC_FIND_ALL_IN(@Param("x") String x, @Param("y") Integer y); // CON OBJ[] {call PROC_FIND_ALL_IN(?,?,?)} NOK: Parameter index of 3 is out of range (1, 2) - Type [org.hibernate.type.ObjectType@295a1d29] does support multi-parameter value extraction
	@Procedure
	String PROC_FIND_ALL_OUT();
	@Procedure
	Integer PROC_FIND_ALL_IN_OUT(@Param("x") String x);
	@Procedure
	String PROC_FIND_ALL_IN_OUT2(@Param("x") Integer x);
	@Procedure
	Object[] PROC_FIND_ALL_IN_OUT3(@Param("x") Integer x); // CON OBJ[] {call PROC_FIND_ALL_IN_OUT3(?,?)} Parameter y2 is not registered as an output parameter - Type [org.hibernate.type.ObjectType@654fe2c5] does support multi-parameter value extraction
	
	@Procedure("PROC_FIND_ALL")
	void callDefaultProcFindAll();	
	@Procedure("PROC_FIND_ALL2")
	Object[] callDefaultProcFindAll2(); // {call PROC_FIND_ALL2(?)} Parameter number 1 is not an OUT parameter
	@Procedure("PROC_FIND_ALL_IN")
	Object[] callDefaultProcFindAllIn(@Param("x") String x, @Param("y") Integer y); // {call PROC_FIND_ALL_IN(?,?,?)} Parameter index of 3 is out of range (1, 2)
	@Procedure("PROC_FIND_ALL_OUT")    
	String callDefaultProcFindAllOut();
	@Procedure("PROC_FIND_ALL_IN_OUT")
	Integer callDefaultProcFindAllInOut(@Param("x") String x);
	@Procedure("PROC_FIND_ALL_IN_OUT2")
	String callDefaultProcFindAllInOut2(@Param("x") Integer x);
	@Procedure("PROC_FIND_ALL_IN_OUT3")
	Object[] callDefaultProcFindAllInOut3(@Param("x") Integer x); // {call PROC_FIND_ALL_IN_OUT3(?,?)} NOK: Parameter y2 is not registered as an output parameter
	
	/**
	 * PROCEDURE usersDB.callNameProcFindAll does not exist
	 */
	@Procedure(name = "PROC_FIND_ALL")
	void callNameProcFindAll();	
	@Procedure(name = "PROC_FIND_ALL2")
	Object[] callNameProcFindAll2();
	@Procedure(name = "PROC_FIND_ALL_IN")
	Object[] callNameProcFindAllIn(@Param("x") String x, @Param("y") Integer y);
	@Procedure(name = "PROC_FIND_ALL_OUT")    
	String callNameProcFindAllOut();
	@Procedure(name = "PROC_FIND_ALL_IN_OUT")
	Integer callNameProcFindAllInOut(@Param("x") String x);
	@Procedure(name = "PROC_FIND_ALL_IN_OUT2")
	String callNameProcFindAllInOut2(@Param("x") Integer x);
	@Procedure(name = "PROC_FIND_ALL_IN_OUT3")
	Object[] callNameProcFindAllInOut3(@Param("x") Integer x);
	
	@Procedure(value = "PROC_FIND_ALL")
	void callValueProcFindAll();	
	@Procedure(value = "PROC_FIND_ALL2")
	Object[] callValueProcFindAll2(); // CON OBJ[] {call PROC_FIND_ALL2(?)} Parameter number 1 is not an OUT parameter
	@Procedure(value = "PROC_FIND_ALL_IN")
	Object[] callValueProcFindAllIn(@Param("x") String x, @Param("y") Integer y); // {call PROC_FIND_ALL_IN(?,?,?)} Parameter index of 3 is out of range (1, 2)
	@Procedure(value = "PROC_FIND_ALL_OUT")    
	String callValueProcFindAllOut();
	@Procedure(value = "PROC_FIND_ALL_IN_OUT")
	Integer callValueProcFindAllInOut(@Param("x") String x);
	@Procedure(value = "PROC_FIND_ALL_IN_OUT2")
	String callValueProcFindAllInOut2(@Param("x") Integer x);
	@Procedure(value = "PROC_FIND_ALL_IN_OUT3")
	Object[] callValueProcFindAllInOut3(@Param("x") Integer x); // {call PROC_FIND_ALL_IN_OUT3(?,?)} Parameter y2 is not registered as an output parameter
	
	@Procedure(procedureName = "PROC_FIND_ALL")
	void callProcNameProcFindAll();	
	@Procedure(procedureName = "PROC_FIND_ALL2")
	Object[] callProcNameProcFindAll2(); // CON OBJ[] {call PROC_FIND_ALL2(?)} Parameter number 1 is not an OUT parameter
	@Procedure(procedureName = "PROC_FIND_ALL_IN")
	Object[] callProcNameProcFindAllIn(@Param("x") String x, @Param("y") Integer y); // {call PROC_FIND_ALL_IN(?,?,?)} Parameter index of 3 is out of range (1, 2)
	@Procedure(procedureName = "PROC_FIND_ALL_OUT")    
	String callProcNameProcFindAllOut();
	@Procedure(procedureName = "PROC_FIND_ALL_IN_OUT")
	Integer callProcNameProcFindAllInOut(@Param("x") String x);
	@Procedure(procedureName = "PROC_FIND_ALL_IN_OUT2")
	String callProcNameProcFindAllInOut2(@Param("x") Integer x);
	@Procedure(procedureName = "PROC_FIND_ALL_IN_OUT3")
	Object[] callProcNameProcFindAllInOut3(@Param("x") Integer x); // {call PROC_FIND_ALL_IN_OUT3(?,?)} Parameter y2 is not registered as an output parameter
	
	/**
	 * SENZA resultClasses NELLA Users ENTITY HA FUNZIONATO
	 */
    @Procedure(name = "Users.getProcFindAll")
    void getNamedProcFindAll();    
    @Procedure(name = "Users.getProcFindAll2")
    java.util.HashMap<?, ?> getNamedProcFindAll2(); // SENZA resultClasses E RITORNO UserLight: {call PROC_FIND_ALL2()} No converter found capable of converting from type [java.util.HashMap<?, ?>] to type [my.maven.project.entity.UsersLight] // {call PROC_FIND_ALL2()} OK - {} MA ESEGUE ANCHE MOLTE SELECT SULLE ENTITY DIPENDENTI - Failed to convert from type [java.util.ArrayList<?>] to type [@org.springframework.data.jpa.repository.query.Procedure java.util.List<my.maven.project.entity.Users>] for value '[{}]'; nested exception is org.springframework.core.convert.ConverterNotFoundException: No converter found capable of converting from type [java.util.HashMap<?, ?>] to type [@org.springframework.data.jpa.repository.query.Procedure my.maven.project.entity.Users]    
	@Procedure(name = "Users.getProcFindAllIn")
	Object[] getNamedProcFindAllIn(@Param("x") String varxchar, @Param("y") Integer varychar); // CON resultClasses: {call PROC_FIND_ALL_IN(?,?)} NOK: Unknown entity: java.util.List	
    @Procedure(name = "Users.getProcFindAllOut")
    String getNamedProcFindAllOut(); // {call PROC_FIND_ALL_OUT(?)} Positional parameter [1] is not registered with this procedure call; nested exception is java.lang.IllegalArgumentException: Positional parameter [1] is not registered with this procedure call // CON resultClasses: {call PROC_FIND_ALL_OUT(?)} NOK: Unknown entity: java.util.List  
	@Procedure(name = "Users.getProcFindAllInOut")
	Integer getNamedProcFindAllInOut(@Param("x") String varxchar); // CON resultClasses: {call PROC_FIND_ALL_IN_OUT(?,?)} NOK: Unknown entity: java.lang.Integer; nested exception is org.hibernate.MappingException: Unknown entity: java.lang.Integer	
	@Procedure(name = "Users.getProcFindAllInOut2")
	String getNamedProcFindAllInOut2(@Param("x") Integer varxchar); // CON resultClasses: {call PROC_FIND_ALL_IN_OUT2(?,?)} NOK: Unknown entity: java.lang.String; nested exception is org.hibernate.MappingException: Unknown entity: java.lang.String	
	@Procedure(name = "Users.getProcFindAllInOut3")
	Object[] getNamedProcFindAllInOut3(@Param("x") Integer varxchar); // CON resultClasses: {call PROC_FIND_ALL_IN_OUT3(?,?,?,?)} NOK: Unknown entity: java.util.List; nested exception is org.hibernate.MappingException: Unknown entity: java.lang.String
	
	/**
	 * IN CASO DI OUT PARAMETER, SI HA L'ERRORE Incorrect number of arguments for PROCEDURE <procedure_name>; expected <x>, got <y>; PER OVVIARE A QUESTO INSERIRE NELLA
	 * CALL PROC(@out) IL PARAMETRO @out {@link PERSIST_STORE} OGNI PARAMETRO
	 * 
	 */
//	@Query(value = "CALL PROC_FIND_ALL()", nativeQuery = true)
	@Query(value = "CALL PROC_FIND_ALL();", nativeQuery = true)
//	@Query(value = "{call PROC_FIND_ALL()}", nativeQuery = true)
	void getNativeProcFindAll(); // CALL PROC_FIND_ALL(); java.lang.NullPointerException NON RITORNA NESSUN RISULTATO
	@Query(value = "CALL PROC_FIND_ALL2();", nativeQuery = true)
	Users[] getNativeProcFindAll2();
	@Query(value = "CALL PROC_FIND_ALL_IN( :x, :y );", nativeQuery = true)
	Users[] getNativeProcFindAllIn(@Param("x") String varxchar, @Param("y") Integer varychar);
	@Query(value = "CALL PROC_FIND_ALL_OUT( @out );", nativeQuery = true)
	Users[] getNativeProcFindAllOut();
	@Query(value = "CALL PROC_FIND_ALL_IN_OUT( :x, @out );", nativeQuery = true)
	Integer getNativeProcFindAllInOut(@Param("x") String varxchar);
	@Query(value = "CALL PROC_FIND_ALL_IN_OUT2( :x, @out );", nativeQuery = true)
	String getNativeProcFindAllInOut2(@Param("x") Integer varxchar);
	@Query(value = "CALL PROC_FIND_ALL_IN_OUT3( :x, @out, @out, @out );", nativeQuery = true)
	String[] getNativeProcFindAllInOut3(@Param("x") Integer varxchar);
	
}
