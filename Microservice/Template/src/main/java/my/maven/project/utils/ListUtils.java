package my.maven.project.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
//import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 28 Settembre 2022
 * @Update 10 Luglio 2023 MERGE DI UNA LISTA DI STRINGHE, RESTITUISCE UNA NUOVA LISTA SENZA DUPLICATI
 * 
 * QUESTA CLASSE GENERICA SI OCCUPA DI PRENDERE IN INPUT DUE LISTE DI ELEMENTI ANCHE DI TIPOLOGIE DIVERSE E DI RESTITUIRE UNA LISTA MISTA
 * SENZA DUPLICATI.
 * IL TERMINE DI PARAGONE DEVE ESSERE SPECIFICATO NEL METODO hashCode() DI OGNI ELEMENTO.
 * LA TreeMap è UNA COLLECTION CHE E' "sorted" E DI CONSEGUENZA "ordered".
 * ALL'INTERNO DI UNA TreeMap LE CHIAVI SONO MANTENUTE ORDINATE TRAMITE L'ORDINE NATURALE (Comparable) O TRAMITE UN ORDINE CUSTOM (Comparator). 
 * PERTANTO ESSENDO ordered L' ITERAZIONE È FATTA IN MODO ORDINATO
 * 
 * UTILIZZO:
 * - @Autowired ListUtils<String, List<String>, List<String>> listUtils;
 * - if ( listUtils.compare( Roles.ADMIN.getRole(), listRoles.stream().map( role -> role ).collect(Collectors.toList()) ) ) {
 * 
 * 
 * IL MODUS OPERANDI DI COSTRUIRE UNA LISTA PER EVITARE DI CHIAMARE L'OPERATORE = true DI UN BOOLEAN ESTERNO AL FORECH PUO ESSERE SOSTITUITO CON:
 * List<Boolean> ctrl = new ArrayList<Boolean>();
 * listRoles.stream().forEach( role -> {
 *     if ( Roles.ADMIN.getRole().equals(role) ) {
 *    		ctrl.add(Boolean.TRUE);
 *     }
 * });
 * if ( !ctrl.isEmpty() ) {
 * //if ( listConverter.compare( Roles.ADMIN.getRole(), listRoles.stream().map( role -> role ).collect(Collectors.toList()) ) ) {
 * 
 * 
 * 		Iterable<Users> userIterList = templateRepository.findAll().parallelStream()
//				.collect( Collectors.toList() )
//				.stream()
				.sorted( Comparator.comparing(Users::getId) )
				.collect(Collectors.toList())
				;
				
		List<Users> userList = new java.util.ArrayList<Users>();
    	userIterList.forEach(userList::add);

//    	List<Status> status = Arrays.asList( Status.values() );
		
//        reportRepository.findAll()
//	        .parallelStream()
//	        .map(report -> new YearReportSum(report.getYear(), report.getLoanSmall(), report.getLoanMajor(), report.getLoanTotal()))
//	        .collect(
//	            Collectors.toMap(
//	                sum -> sum.getYear(),
//	                Function.identity(),
//	                (sum1, sum2) -> new YearReportSum(
//	                                        sum1.getYear(),
//	                                        sum1.getSmallSum().add(sum2.getSmallSum()),
//	                                        sum1.getMajorSum().add(sum2.getMajorSum()),
//	                                        sum1.getTotalSum().add(sum2.getTotalSum())
//	                                    )
//	            )
//	        )
//	        .values()
//	        .stream()
//	        .sorted(Comparator.comparing(YearReportSum::getYear))
//	        .collect(Collectors.toList())
//	      ;
 * 
 */
@Component
public class ListUtils<T, E extends List<?>, K extends List<?>> {
	
	TreeMap<Integer, Object> mappaDuplicati = new TreeMap<Integer, Object>();
//	TreeMap<M, N> mappaDuplicati = new TreeMap<M, N>();
	
	/**
	 * UNISCE DUE LISTE ELIMINANDONE I DUPLICATI
	 */	
	@SuppressWarnings("unchecked")
	public List<T> merge(E listaE, K listaK) {
		
		mappaDuplicati.clear();
		
		listaE.stream().forEach( elem -> {
			mappaDuplicati.put( elem.hashCode(), elem );
		});
		
		listaK.stream().forEach( elem -> {
			mappaDuplicati.put( elem.hashCode(), elem );
		});
		
		Collection<T> collection = ( Collection<T>)mappaDuplicati.values();
		
		T[] object = (T[]) new Object[ collection.size() ];
		T[] array = collection.toArray( object );
		List<T> list = Arrays.asList( array );
		
		return list;
		
	}
	
	/**
	 * ELIMINA I DUPLICATI STRINGHE DA LISTA CON JAVA 8 FUNZIONALE
	 */	
	@SuppressWarnings("unchecked")
	public List<T> merge(E listaE) {
		
		mappaDuplicati.clear();
		
		listaE.stream().forEach( elem -> {
			mappaDuplicati.put( elem.hashCode(), elem );
		});
		
		Collection<T> collection = ( Collection<T>)mappaDuplicati.values();
		
		List<T> list = collection.stream()
			.map( elem -> elem )
			.collect(Collectors.toList());
		
		return list;
		
	}	
	
	/**
	 * CONTROLLARE DUPLICATI COMPLESSI IN DUE LISTE CON JAVA 8 FUNZIONALE
	 */
	public Boolean compare(E listaE, K listaK) {
		
		return listaE.stream()
	    	.filter( elemE -> listaK.stream().filter( elemK -> elemE.equals( elemK )).findFirst().isPresent() )
	    	.findFirst().isPresent();
		
	}
	
	/**
	 * CONTROLLARE L'ESISTENZA DI DUPLICATI COMPLESSI IN UNA LISTA
	 */
	public Boolean compare(T elem, K listaK) {
		
		Boolean bool = listaK.stream()
	    	.filter( elemK -> elemK.equals( elem ) )
	    	.findFirst().isPresent();
		
		return bool;
		
	}
	
	/**
	 * CONTROLLARE L'ESISTENZA DI UN NULL IN UNA LISTA
	 */
	public Boolean compareNull(K listaK) {
		
		Boolean bool = listaK.stream()
	    	.filter( elemK -> elemK.equals( null ) )
	    	.findFirst().isPresent();
		
		return bool;
		
	}
	
	/**
	 * SELEZIONA TUTTI GLI ELEMENTI DELLA PRIMA LISTA CHE NON SONO PRESENTI NELLA SECONDA
	 * 
	 * @param listaE
	 * @param listaK
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public List<T> difference(E listaE, K listaK) {
		
		List<T> list = listaE.stream()
			.filter( elem -> !compare((T)elem, listaK) )
			.map( elem -> (T)elem )
			.collect(Collectors.toList());
		
		return list;
		
	}
	
	/**
	 * CONVERTE DA long[] A List<Long>
	 */
	public void convert(E listaE) {
		long[] array = listaE.stream().mapToLong( elem -> elem.hashCode() ).toArray();

//		List<Long> integerList= Arrays.asList(terminalIds);
//		List<Long> integerList3 = Arrays.stream(terminalIds).collect(Collectors.toList());
		
		List<Long> list = new ArrayList<Long>();
        Collections.addAll(list, Arrays.stream( array ).boxed().toArray(Long[]::new));
        
//        List<Long> list2 = Arrays.stream( array ).boxed().collect(Collectors.toList());
	}
	
	/**
	 * CONVERTE UNA LISTA DI STRINGHE IN UNA STRINGA CONCATENATA CON LA ',' DEI RELATIVI toString() DI OGNI OGGETTO
	 */	
	public String convertToStringList(E listaE, T elem) {
	
	    String stringBuilder = listaE.stream().map(Object::toString).collect(Collectors.joining(","));
	
//	    String stringBuilder = listaE.stream().map(T::toString).collect(Collectors.joining(","));
		
		String stringBuilder1 = listaE.stream().map(e -> e.toString()).reduce(",", String::concat); // ,AndreaConf2_TestAndreaConf3_Test
			
		return stringBuilder;
			
	}
	
//	public T convertToStringList2(E listaE) {
//		
//	    T stringBuilder1 = listaE.stream().map(e -> (T)e.toString()).reduce(",", String::concat); 
//	    
//	    T stringBuilder2 = listaE.stream().map(e -> (T)e.toString()).collect(Collectors.joining(","));
//		
//		T stringBuilder = listaE.stream().map(Object::toString).collect(Collectors.joining(","));
//			
//		return stringBuilder;
//			
//	}	
	
//	@SuppressWarnings("unchecked")
//	public Map<M,N> convert(L listaL) {
//		
//		mappaDuplicati.clear();
//		
//		listaL.stream().forEach( elem -> {
//			mappaDuplicati.put( elem.hashCode(), elem.toString() );
////			mappaDuplicati.put( elem, elem );
//		});
//		
////		listaK.stream().forEach( elem -> {
////			mappaDuplicati.put( elem.hashCode(), elem );
////		});
////		
////		Collection<T> collection = ( Collection<T> ) mappaDuplicati.values();
////		List<T> list = collection.stream()
////			.map( elem -> elem )
////			.collect(Collectors.toList());
////		
////		return list;
//		
//		return mappaDuplicati;
//		
//	}	
	
//	public E findById(K k) {
//		
//	}
	
//	/**
//	 *      if ( isContained( contattoToUpdate.getContattoReports(), contattoReportsToUpd, contattoId ) ) { 
//            	contattoReportsToUpd.setContatti(contattoToUpdate);
//            	listaContattoReports.add(contattoReportsToUpd);
//            }
//	 * @param contattoReportsOrg
//	 * @param contattoReportsToUpd
//	 * @param contattoId
//	 * @return
//	 */
//	public boolean isContained(List<ContattoReports> contattoReportsOrg, ContattoReports contattoReportsToUpd, Long contattoId) {
//    	
//    	boolean ctrl = true;
//    	
////    	Integer intCtrl = new Integer(0);
////    	
////    	List<Boolean> ctrlList = new ArrayList<Boolean>();
////    	
////    	contattoReportsOrg.stream().forEach( contattoReports -> {
////    		if ( contattoReports.getContatti().getId().equals(contattoId) && 
////    			 contattoReports.getReportTypeId().equals(contattoReportsToUpd.getReportTypeId())  && 
////    			 contattoReports.getScheduleType().equals(contattoReportsToUpd.getScheduleType())) {  
////    			System.out.println(); 
////    			ctrlList.add(new Boolean(false));
////    			intCtrl.intValue();
////    		}
////    	});
//    	
//    	for (ContattoReports contattoReports : contattoReportsOrg) {
//    		if ( contattoReports.getContatti().getId().equals(contattoId) && 
//       			 contattoReports.getReportTypeId().equals(contattoReportsToUpd.getReportTypeId())  && 
//       			 contattoReports.getScheduleType().equals(contattoReportsToUpd.getScheduleType())) {  
//       			ctrl = false;
//       		}
//    	}
//    	
//    	return ctrl;
//    	
//    }
    
//    public boolean test(ContattoReports contattoReportsOrg, ContattoReports contattoReportsToUpd, Long contattoId) {
//    	
//    	boolean test4 = contattoReportsOrg.getContatti().getId().equals(contattoId);
//    	boolean test5 = contattoReportsOrg.getReportTypeId().equals(contattoReportsToUpd.getReportTypeId());
//    	boolean test6 = contattoReportsOrg.getScheduleType().equals(contattoReportsToUpd.getScheduleType());
//    	
//    	boolean test = !(test4 && test5 && test6);System.out.println(test);
//    	
//    	boolean test1 = !contattoReportsOrg.getContatti().getId().equals(contattoId);
//    	boolean test2 = !contattoReportsOrg.getReportTypeId().equals(contattoReportsToUpd.getReportTypeId());
//    	boolean test3 = !contattoReportsOrg.getScheduleType().equals(contattoReportsToUpd.getScheduleType());
//    	System.out.println(test1 || test2 || test3);
//		return test1 || test2 || test3; 
//    }
    
//  contattoToUpdate.getContattoReports().stream()
////.filter( contattoReports -> !(contattoReports.getContatti().getId().equals(contattoId) && 
////		 contattoReports.getReportTypeId().equals(contattoReportsToUpd.getReportTypeId()) &&
////		 contattoReports.getScheduleType().equals(contattoReportsToUpd.getScheduleType())) )
////.filter( contattoReports -> test( contattoReports, contattoReportsToUpd, contattoId ) )
////.filter(contattoReports -> !terminalIds.stream().filter(y -> x.getTerminaleId().equals(y)).findFirst().isPresent())
//.forEach( contattoReports -> {
////    contattoToUpdate.getContattoReports().add(contattoReports);
//	contattoReportsToUpd.setContatti(contattoToUpdate);
//	listaContattoReports.add(contattoReportsToUpd);
//});

//contattoToUpdate.getContattoReports().stream().forEach( contattoReports -> {
//if ( !contattoReports.getContatti().getId().equals(contattoId) || 
//	 !contattoReports.getReportTypeId().equals(contattoReportsToUpd.getReportTypeId())  || 
//	 !contattoReports.getScheduleType().equals(contattoReportsToUpd.getScheduleType()) ) {  
//	contattoReportsToUpd.setContatti(contattoToUpdate);
//	listaContattoReports.add(contattoReportsToUpd);
//}
//});

    /* PROVA DA ELIMINARE */
//    List<ContattoReports> listaContattoReports2 = new ArrayList<ContattoReports>();
//    contattoReportsToUpd.setContatti(contattoToUpdate);
//    listaContattoReports2.add(contattoReportsToUpd);
//    
//    contattoToUpdate.getContattoReports().stream()
//        .filter( contattoReports -> !contattoReports.getContatti().getId().equals(contattoId) || !contattoReports.getReportTypeId().equals(contattoReportsToUpd.getReportTypeId()) || !contattoReports.getScheduleType().equals(contattoReportsToUpd.getScheduleType()) )
////        .filter( contattoReports -> !contattoReports.getReportTypeId().equals(contattoReportsToUpd.getReportTypeId()) )
////        .filter( contattoReports -> !contattoReports.getScheduleType().equals(contattoReportsToUpd.getScheduleType()) )
//    	.forEach( contattoReports -> {
////    		contattoReportsToUpd.setContatti(contattoToUpdate);
//    		listaContattoReports2.add(contattoReports);
//    	});
    /* FINE PROVA DA ELIMINARE */

}
