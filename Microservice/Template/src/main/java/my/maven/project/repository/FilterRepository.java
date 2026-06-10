package my.maven.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.rest.core.annotation.RestResource;

//import it.linearsystem.passr.microservice.pers_rep_analit.entity.FilterEntity;

//@Repository
//public interface FilterRepository extends Repository<FilterEntity, String> {
//	
//    @RestResource(path = "findAllAnno", rel = "findAllAnno")
//    @Query(value="SELECT ABCE.ANNO AS ITEM, ROW_NUMBER() OVER() AS ID FROM ( " + 
//    			 "SELECT DISTINCT E03_cont_anno AS ANNO FROM TabABCE_ricl_trasp WHERE E03_cont_anno IS NOT NULL " + 
//    			 " ) ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllAnno();
//
//    @RestResource(path = "findAllGenere", rel = "findAllGenere")
//    @Query(value="SELECT ABCE.GENERE AS ITEM, ROW_NUMBER() OVER() AS ID FROM ( " + 
//    			 "SELECT DISTINCT A07_Genere AS GENERE FROM TabABCE_ricl_trasp WHERE A07_Genere IS NOT NULL " + 
//    			 " ) ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllGenere();
//    
//    @RestResource(path = "findAllArea", rel = "findAllArea")
//    @Query(value="SELECT ABCE.D_AREA AS ITEM, ROW_NUMBER() OVER() AS ID FROM ( " +
//                 "SELECT DISTINCT D_AREA FROM B09_Profilo_Gestionale" +
//                 " ) ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllArea();
//    
//    @RestResource(path = "findAllRuolo", rel = "findAllRuolo")
//    @Query(value="SELECT ABCE.D_MACROAREA AS ITEM, ROW_NUMBER() OVER() AS ID FROM ( " +
//    			 "SELECT DISTINCT D_MACROAREA FROM B09_Profilo_Gestionale" +
//    			 " ) ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllRuolo();
//    
//    @RestResource(path = "findAllProfiloGestionale", rel = "findAllProfiloGestionale")
//    @Query(value="SELECT ABCE.Riclassificazione_3 AS ITEM, ROW_NUMBER() OVER() AS ID FROM ( " +
//    			 "SELECT DISTINCT Riclassificazione_3 FROM B09_Profilo_Gestionale" +
//    			 " ) ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllProfiloGestionale();
//    
//    @RestResource(path = "findAllRapportoLavoroSSN", rel = "findAllRapportoLavoroSSN")
//    @Query(value="SELECT ABCE.B05_Rapporto_di_Lavoro_con_SSN_RICL AS ITEM, ROW_NUMBER() OVER() AS ID FROM ( " +
//    			 "SELECT DISTINCT B05_Rapporto_di_Lavoro_con_SSN_RICL FROM B05_Rapporto_di_Lavoro_con_SSN" +
//    			 " ) ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllRapportoLavoroSSNRICL();
//    
//    @RestResource(path = "findAllRapportoLavoroSSN2", rel = "findAllRapportoLavoroSSN2")
//    @Query(value="SELECT ABCE.B05_Rapporto_di_Lavoro_con_SSN_RICL2 AS ITEM, ROW_NUMBER() OVER() AS ID FROM ( " +
//    			 "SELECT DISTINCT B05_Rapporto_di_Lavoro_con_SSN_RICL2 FROM B05_Rapporto_di_Lavoro_con_SSN" +
//    			 " ) ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllRapportoLavoroSSNRICL2();
//    
//    @RestResource(path = "findAllPosizioneOrganizzativa", rel = "findAllPosizioneOrganizzativa")
//    @Query(value="SELECT ABCE.B13_Posizione_organizzativa_desc AS ITEM, ROW_NUMBER() OVER() AS ID FROM ( " +
//    			 "SELECT DISTINCT B13_Posizione_organizzativa_desc FROM B13_Posizione_organizzativa" +
//    			 " ) ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllPosizioneOrganizzativa();
//
//    @RestResource(path = "findAllTipologiaIngresso", rel = "findAllTipologiaIngresso")
//    @Query(value="SELECT ABCE.TIPOLOGIA_INGRESSO AS ITEM, ROW_NUMBER() OVER() AS ID FROM ( " + 
//    		     "SELECT DISTINCT ABCE.IN AS TIPOLOGIA_INGRESSO FROM TabABCE_ricl_trasp ABCE WHERE ABCE.IN IS NOT NULL OR ABCE.IN <> '' " + 
//    		     ") ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllTipologiaIngresso();
//    
//    @RestResource(path = "findAllTipologiaUscita", rel = "findAllTipologiaUscita")
//    @Query(value="SELECT ABCE.TIPOLOGIA_USCITA AS ITEM, ROW_NUMBER() OVER() AS ID FROM ( " + 
//    		     "SELECT DISTINCT ABCE.OUT AS TIPOLOGIA_USCITA FROM TabABCE_ricl_trasp ABCE WHERE ABCE.OUT IS NOT NULL OR ABCE.OUT <> '' " + 
//    		     ") ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllTipologiaUscita();
//    
//    @RestResource(path = "findAllCausaleIngresso", rel = "findAllCausaleIngresso")
//    @Query(value="SELECT ABCE.CAUSALE_INGRESSO AS ITEM, ROW_NUMBER() OVER() AS ID FROM (" + 
//    			 "SELECT DISTINCT A10_Causale_di_ingresso_desc AS CAUSALE_INGRESSO FROM A10_Causale_di_ingresso" + 
//    			 ") ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllCausaleIngresso();
//    
//    @RestResource(path = "findAllCausaleUscita", rel = "findAllCausaleUscita")
//    @Query(value="SELECT ABCE.CAUSALE_USCITA AS ITEM, ROW_NUMBER() OVER() AS ID FROM (" + 
//			 	 "SELECT DISTINCT A13_Causale_di_uscita_desc AS CAUSALE_USCITA FROM A13_Causale_di_uscita" + 
//			 	 ") ABCE", nativeQuery=true)
//    public List<FilterEntity> findAllCausaleUscita();
    
//	long count();
	
//	Optional<UsersEntity> findById(String username);
	
//	UsersEntity findByUsername(String username);
//	
//	@Query("select u from UsersEntity u where u.username = ?1")
//	UsersEntity findByUsername2(String username);
//	
//	UsersEntity findUsersEntityByUsername(@Param("username") String username);
//	
//	@Query("select u from UsersEntity u where u.username = :username")
//	UsersEntity findUsersEntityByUsername2(@Param("username") String username);
//	
//	@Query(value = "SELECT * FROM USERS WHERE USERNAME = ?1", nativeQuery = true)
//	UsersEntity findUsersEntityByUsernameNative(String username);
//
//User findOneByUsername(String username);
//
//Collection<Party> findAll();
//
//Person findByUsername(String username);
//
//Party findOne(long id); // AGGIUNTO

//}

