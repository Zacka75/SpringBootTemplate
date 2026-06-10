package my.maven.project.service;

import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import javax.persistence.EntityNotFoundException;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.concurrent.ListenableFuture;
import org.springframework.util.concurrent.ListenableFutureCallback;

import my.maven.project.model.Users;

@Service
public class KafkaProducerTemplateService {
	
	private Logger log = LoggerFactory.getLogger(KafkaProducerTemplateService.class);
	
//    private static final String TOPIC = "users";
    private static final String TOPIC = "usersStream";
    
//    private int counter;
    
//    private final int messagesPerRequest;
//    private CountDownLatch latch;

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendMessage(String message) {
    	
    	System.out.println( "STRING SEND MESSAGE: " + message );
    	
        log.info(String.format("#### -> Producing message -> %s", message));
        
        this.kafkaTemplate.send(TOPIC, "0", message);
        
    }
    
    public void sendMessage(byte[] message) {
    	
    	System.out.println( "BYTE[] SEND MESSAGE: " + message );
    	
        log.info(String.format("#### -> Producing message -> %s", message));
        
        this.kafkaTemplate.send(TOPIC, "0", message);
        
    }
    
    public void sendMessage(Users message) {
    	
    	System.out.println( "USERS SEND MESSAGE: " + message );
    	
        log.info(String.format("#### -> Producing message -> %s", message));
        
        this.kafkaTemplate.send(TOPIC, "0", message);
        
    }
    
	public void sendMessage(ProducerRecord<String, String> producerRecord) /* throws Exception */ {
    	
    	System.out.println( "SEND MESSAGE: " + producerRecord.value() );
    	
        log.info(String.format("#### -> Producing message -> %s", producerRecord.value()));
        
//		latch = new CountDownLatch(/* messagesPerRequest */10);
        
//        java.util.stream.IntStream.range(0, 10).forEach( i -> this.kafkaTemplate.send( TOPIC, String.valueOf(i), new PracticalAdvice("A Practical Advice", i) ) );
//        java.util.stream.IntStream.range(0, 10).forEach( i -> this.kafkaTemplate.send( TOPIC, String.valueOf(i), new PracticalAdvice("A Practical Advice", i).message ) );
//        java.util.stream.IntStream.range(0, 10).forEach( i -> this.kafkaTemplate.send( new ProducerRecord<String, Object>(TOPIC, "3", String.valueOf(i)) ) );
//        java.util.stream.IntStream.range(0, 10).forEach( i -> this.kafkaTemplate.send( new ProducerRecord<String, Object>(TOPIC, "4", String.valueOf(i)) ) );
//        java.util.stream.IntStream.range(0, 10).forEach( i -> this.kafkaTemplate.send( new ProducerRecord<String, Object>(TOPIC, "A Practical Advice", new PracticalAdvice("A Practical Advice", i)) ) );
        
//        latch.await(60, TimeUnit.SECONDS);
        
    }
	
	public void sendMessage() /* throws Exception */ {
    	
    	System.out.println( "SEND MESSAGE: " );
        
        try {
        	// Size of data received by IntegerDeserializer is not 4
//        	this.kafkaTemplate.send(TOPIC, "1", producerRecord.value());
        	// [Producer clientId=producer-1] Error while fetching metadata with correlation id 1 : {my-spring-kafka-streams-topic=LEADER_NOT_AVAILABLE}
//        	this.kafkaTemplate.send(producerRecord);
        	this.kafkaTemplate.send( new ProducerRecord<String, Object>(TOPIC, "1", new Users(1L, "User1", "Pass1")) );
//        	this.kafkaTemplate.send( new ProducerRecord<String, String>(TOPIC, "2", "1L-User1-Pass1") );
	    } catch (Exception e) {
	    	System.err.println( "ERROR SEND MESSAGE: " + e );
	    }
        
    }
    
    public void sendMessageWithCallback(String message) { 
    	ListenableFuture<SendResult<String, Object>> future = this.kafkaTemplate.send(TOPIC, message);
//    	ListenableFuture<SendResult<String, Object>> future = this.kafkaTemplate.send(new ProducerRecord<String, Object>(TOPIC, "1", message));
      
        future.addCallback(new ListenableFutureCallback<SendResult<String, Object>>() {
		    @Override
		    public void onSuccess(SendResult<String, Object> result) {
		        log.info("Message [{}] delivered with offset {}", message, result.getRecordMetadata().offset());
		    }
		  
		    @Override
		    public void onFailure(Throwable ex) {
		        log.warn("Unable to deliver message [{}]. {}", message, ex.getMessage());
		    }
        });
    }

//    @Transactional( propagation = Propagation.REQUIRED, readOnly = true, rollbackFor = { Exception.class } )
//	public Iterable<Users> getAllUsers() {
//    	
//    	log.debug("INIZIO getAllUsers");
//		
//		Iterable<Users> users = templateRepository.findAll();
//		
//		log.debug("FINE getAllUsers - usersList: {}", users);
//		
//		return users;
//		
//	}
//	
//    @Transactional( propagation = Propagation.REQUIRED, readOnly = true, rollbackFor = { Exception.class } )
//	public Users getUserById(Long userId) {
//    	
//    	log.debug("INIZIO getUserById - userId: {}", userId);
//		
//    	Users users = templateRepository.findById( userId )
////				.get() // java.util.NoSuchElementException: No value present
////				.map( user2 -> modelMapper.map(user2, UsersDto.class) )
//			    .orElseThrow( () -> new NoSuchElementException("Nessun elemento trovato!") ) // java.lang.IllegalArgumentException: at java.util.Optional.orElseThrow(Optional.java:290) ~[na:1.8.0_131]
//			;
//    	
//    	log.debug("FINE getUserById - users: {}", users);
//		
//		return users;
//		
//	}
//    
//    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class } )
//	public Users createUser(Users users) {
//    	
//    	log.debug("INIZIO createUser - users: {}", users);
//		
//		Users userSaved = templateRepository.save(users);
//		
//		log.debug("FINE createUser - userSaved: {}", userSaved);
//		
//		return userSaved;
//		
//	}
//    
//    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class } )
//	public Users updateUser(Users users) {
//    	
//    	log.debug("INIZIO updateUser - users: {}", users);
//		
//    	templateRepository.findById(users.getUserId()).orElseThrow(() -> new EntityNotFoundException(users.toString()));
//    	
//		Users userSaved = templateRepository.save(users);
//		
//		log.debug("FINE updateUser - userSaved: {}", userSaved);
//		
//		return userSaved;
//		
//	}
//    
//    @Transactional( propagation = Propagation.REQUIRED, rollbackFor = { Exception.class } )
//	public void deleteUser(Long userId) {
//    	
//    	log.debug("INIZIO deleteUser - userId: {}", userId);
//		
//    	if (templateRepository.existsById( userId )) {
//    		templateRepository.deleteById( userId );
//		} else {
//            throw new EntityNotFoundException(userId.toString());
//        }
//    	
//    	log.debug("FINE deleteUser");
//		
//	}

}
