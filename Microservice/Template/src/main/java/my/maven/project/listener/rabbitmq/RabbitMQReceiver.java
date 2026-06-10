package my.maven.project.listener.rabbitmq;

import java.time.LocalDateTime;

import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import my.maven.project.bean.dto.RabbitUserRequest;
import my.maven.project.entity.StoricoOperazioni;
import my.maven.project.service.StoricoOperazioniService;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 25 Giugno 2024
 * 
 */
@Component
@RabbitListener(queues = "${rabbit.queue.name}")
@Slf4j
@ConditionalOnProperty(value = "app.rabbit.enabled", havingValue = "true", matchIfMissing = true)
public class RabbitMQReceiver {
	
	@Autowired
	StoricoOperazioniService storicoOperazioniService;
	
	@RabbitHandler
    public void processMessage(String content) {
		
		log.info("INIZIO RabbitMQ processMessage - Message read from myQueue: {}", content);
    	
    	StoricoOperazioni storicoOperazioni = StoricoOperazioni.builder()
			.tipoOperazione( content )
			.dataCreazione( LocalDateTime.now() )
			.dataInserimento( LocalDateTime.now() )
			.build();
    	
    	try {
    		storicoOperazioniService.createStoricoOperazioni( storicoOperazioni );
		} catch (Exception e) {
			log.error("Errore nella creazione dello Storico Operazioni: {}", e);
		}
    	
    	log.info("FINE RabbitMQ processMessage");
    	
    }
    
//    @RabbitListener(queues = "someQueue") // SENZA @RabbitHandler
//	public void processMessage(String content) {
//		System.out.println("Message read from myQueue : " + content);
//	}
	
	@RabbitHandler
    public void processMessage(RabbitUserRequest content) {
		
		log.info("INIZIO RabbitMQ processMessage - Message read from myQueue: {}", content);
    	
    	StoricoOperazioni storicoOperazioni = StoricoOperazioni.builder()
			.tipoOperazione( content.getStoricoOperazioni().getOperation() )
			.dataCreazione( content.getDataCreazione() )
			.dataInserimento( LocalDateTime.now() )
			.build();
    	
    	try {
    		storicoOperazioniService.createStoricoOperazioni( storicoOperazioni );
		} catch (Exception e) {
			log.error("Errore nella creazione dello Storico Operazioni: {}", e);
		}
    	
    	log.info("FINE RabbitMQ processMessage");
    	
    }

}
