package my.maven.project.approvazioni.utils;

import java.util.Collection;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 28 Settembre 2022
 * 
 * QUESTA CLASSE GENERICA SI OCCUPA DI PRENDERE IN INPUT DUE LISTE DI ELEMENTI ANCHE DI TIPOLOGIE DIVERSE E DI RESTITUIRE UNA LISTA MISTA
 * SENZA DUPLICATI.
 * IL TERMINE DI PARAGONE DEVE ESSERE SPECIFICATO NEL METODO hashCode() DI OGNI ELEMENTO.
 * LA TreeMap è UNA COLLECTION CHE E' "sorted" E DI CONSEGUENZA "ordered".
 * ALL'INTERNO DI UNA TreeMap LE CHIAVI SONO MANTENUTE ORDINATE TRAMITE L'ORDINE NATURALE (Comparable) O TRAMITE UN ORDINE CUSTOM (Comparator). 
 * PERTANTO ESSENDO ordered L' ITERAZIONE È FATTA IN MODO ORDINATO
 * 
 */
@Component
public class ListUtils<T, E extends List<?>, K extends List<?>> {
	
	TreeMap<Integer, Object> mappaDuplicati = new TreeMap<Integer, Object>();
	
	@SuppressWarnings("unchecked")
	public List<T> merge(E listaE, K listaK) {
		
		mappaDuplicati.clear();
		
		listaE.stream().forEach( elem -> {
			mappaDuplicati.put( elem.hashCode(), elem );
		});
		
		listaK.stream().forEach( elem -> {
			mappaDuplicati.put( elem.hashCode(), elem );
		});
		
		Collection<T> collection = ( Collection<T> ) mappaDuplicati.values();
		List<T> list = collection.stream()
			.map( elem -> elem )
			.collect(Collectors.toList());
		
		return list;
		
	}
	
	/**
	 * CONTROLLARE L'ESISTENZA DI DUPLICATI COMPLESSI IN UNA LISTA
	 */
	public Boolean compare(T elem, K listaE) {
		
		Boolean bool = listaE.stream()
	    	.filter( elemE -> elemE.equals( elem ) )
	    	.findFirst().isPresent();
		
		return bool;
		
	}

}
