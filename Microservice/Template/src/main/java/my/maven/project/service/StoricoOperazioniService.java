package my.maven.project.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;
import my.maven.project.entity.StoricoOperazioni;
import my.maven.project.repository.StoricoOperazioniRepository;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 25 Giugno 2024
 *
 */
@Service
@Slf4j
public class StoricoOperazioniService {
	
	@Autowired
	StoricoOperazioniRepository storicoOperazioniRepository;	

    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class }, readOnly = true )
	public List<StoricoOperazioni> getAllStoricoOperazioni() {
    	
    	log.debug("INIZIO getAllStoricoOperazioni");
		
		List<StoricoOperazioni> storicoOperazioni = storicoOperazioniRepository.findAll(Sort.by(Direction.DESC, "id"));
		
		log.debug("FINE getAllStoricoOperazioni - storicoOperazioni: {}", storicoOperazioni);
		
		return storicoOperazioni;
		
	}
    
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class }, readOnly = true)
	public StoricoOperazioni getStoricoOperazioniById(Long storicoOperazioniId) {
    	
    	log.debug("INIZIO getStoricoOperazioniById - storicoOperazioniId: {}", storicoOperazioniId);
		
    	StoricoOperazioni storicoOperazioni = storicoOperazioniRepository.findById( storicoOperazioniId )
		    .orElseThrow( () -> new NoSuchElementException( "StoricoOperazioni non trovato con id: ".concat( storicoOperazioniId + "" ) ) )
		;	
			
    	log.debug("FINE getStoricoOperazioniById - storicoOperazioni: {}", storicoOperazioni);
		
		return storicoOperazioni;
		
	}
    
    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class } )
	public StoricoOperazioni createStoricoOperazioni(StoricoOperazioni storicoOperazioni) throws Exception {
    	
    	log.debug("INIZIO createStoricoOperazioni - storicoOperazioni: {}", storicoOperazioni);
    	
    	StoricoOperazioni storicoOperazioniSaved = storicoOperazioniRepository.save(storicoOperazioni);
		
		log.debug("FINE createStoricoOperazioni - storicoOperazioniSaved: {}", storicoOperazioniSaved);
		
		return storicoOperazioniSaved;
		
	}

}
