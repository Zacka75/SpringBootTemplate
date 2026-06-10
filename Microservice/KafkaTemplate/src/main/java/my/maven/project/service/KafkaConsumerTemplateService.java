package my.maven.project.service;

import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.stream.StreamSupport;

import javax.persistence.EntityNotFoundException;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.header.Headers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import my.maven.project.model.Users;

/**
 * Topic(s) [users] is/are not present and missingTopicsFatal is true
 * 
 * docker-compose -f docker-compose.yml up -d
 * docker exec -it Kafka /bin/sh
 * 
 * image: 'bitnami/kafka:latest'
 * kafka-topics.sh --create --topic users --bootstrap-server kafka:9092 --partitions 1 --replication-factor 1 --zookeeper zookeeper:2181
 * Exception in thread "main" joptsimple.UnrecognizedOptionException: zookeeper is not a recognized option
 * 
 * $ kafka-topics.sh --create --topic users --bootstrap-server kafka:9092 --partitions 1 --replication-factor 1
 * Created topic users.
 * 
 * image: wurstmeister/kafka:latest
 * / # kafka-topics.sh --create --topic users --bootstrap-server kafka:9092 --partitions 1 --replication-factor 1 --zookeeper zookeeper:2181
 * Exception in thread "main" java.lang.IllegalArgumentException: Only one of --bootstrap-server or --zookeeper must be specified
 * 
 * kafka-topics.sh --create --topic users --partitions 1 --replication-factor 1 --zookeeper zookeeper:2181
 * Created topic users.
 * 
 * $ kafka-topics.sh --list --bootstrap-server kafka:9092
 * users
 * 
 * $ kafka-topics.sh --describe --topic users --bootstrap-server kafka:9092
 * 
 * $ kafka-topics.sh --delete --topic users --bootstrap-server kafka:9092
 * 
 * @author andrea
 * 
 * # Create a consumer
 * bash> $KAFKA_HOME/bin/kafka-console-consumer.sh --from-beginning --bootstrap-server kafka:9092 --topic=test 
 * 
 * # Create a producer
 * bash> $KAFKA_HOME/bin/kafka-console-producer.sh --broker-list kafka:9092 --topic=test
 *
 */
@Service
//@KafkaListener(id = "class-level", topics = "usersStream,usersStreamOutput") // CLASS-LEVEL
public class KafkaConsumerTemplateService {
	
	private Logger log = LoggerFactory.getLogger(KafkaConsumerTemplateService.class);
	
	@KafkaListener(topics = "users" , groupId = "group_id2" ) // METHOD-LEVEL
    public void consume(String message) throws IOException {
    	
    	System.out.println( "RECEIVED MESSAGE: " + message );
    	
        log.info(String.format("#### -> Consumed message -> %s", message));
        
    }
	
//	@KafkaListener(topics = "usersStreamOutput", groupId = "group_id" )
    public void consume2(String key, String message) throws IOException {
    	
    	System.out.println( "RECEIVED MESSAGE2: " + message );
    	
        log.info(String.format("#### -> Consumed message -> %s", message));
        
    }
	
	// No group.id found in consumer config, container properties, or @KafkaListener annotation; a group.id is required when group management is used.
//	@KafkaListener(groupId = "group_id", topics = "usersStreamOutput", properties = { "enable.auto.commit=true", "auto.commit.interval.ms=1000", "poll-interval=100"})
//	  @KafkaListener(groupId = "group_id", topics = "usersStreamOutput", properties = { "enable.auto.commit=false", "auto.commit.interval.ms=1000", "poll-interval=100"})
//	@KafkaListener(groupId = "group_id", topics = "usersStreamOutput")
	public void listen(ConsumerRecord<?,?> record) {
	  System.out.printf("LISTEN: offset = %d, key = %s, value = %s%n", record.offset(), record.key(), record.value());
	}
    
	//[Error in object 'ack': codes []; arguments []; default message [Payload value must not be empty]] 
	//LoggingErrorHandler -  Error while processing: ConsumerRecord(topic = usersStreamOutput, partition = 0, leaderEpoch = 0, offset = 57, CreateTime = 1636467628457, serialized key size = 1, serialized value size = 134, headers = RecordHeaders(headers = [], isReadOnly = false), key = 1, value = Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor qui officia deserunt mollit anim id est laborum. #latin)
	// org.springframework.messaging.handler.annotation.support.MethodArgumentNotValidException: Could not resolve method parameter at index 1 in public void my.maven.project.service.KafkaConsumerTemplateService.listen2(org.apache.kafka.clients.consumer.ConsumerRecord<java.lang.String, java.lang.String>,org.springframework.kafka.support.Acknowledgment): 1 error(s): [Error in object 'ack': codes []; arguments []; default message [Payload value must not be empty]] , failedMessage=GenericMessage [payload=org.springframework.kafka.support.KafkaNull@4c1e2b0e, headers={id=1f773637-b340-ca02-f015-222c41ee40ab, timestamp=1636467397506}]; nested exception is org.springframework.messaging.handler.annotation.support.MethodArgumentNotValidException: Could not resolve method parameter at index 1 in public void my.maven.project.service.KafkaConsumerTemplateService.listen2(org.apache.kafka.clients.consumer.ConsumerRecord<java.lang.String, java.lang.String>,org.springframework.kafka.support.Acknowledgment): 1 error(s): [Error in object 'ack': codes []; arguments []; default message [Payload value must not be empty]] , failedMessage=GenericMessage [payload=org.springframework.kafka.support.KafkaNull@4c1e2b0e, headers={id=1f773637-b340-ca02-f015-222c41ee40ab, timestamp=1636467397506}]
//    @KafkaListener(topics = "usersStreamOutput", containerFactory = "kafkaListenerContainerFactory")
	public void listen2(ConsumerRecord<String, String> consumerRecord/* , Acknowledgment ack */, @Payload int payload) {

        String value = consumerRecord.value();

//        System.out.println("VALUE: " + value);
        System.out.printf("LISTEN2: offset = %d, key = %s, value = %s%n", consumerRecord.offset(), consumerRecord.key(), value);
        System.out.printf("LISTEN2 payload: %d", payload);
        
//        ack.acknowledge();
      
    }
    
//	@KafkaHandler(isDefault = true) // CLASS-LEVEL
    @KafkaListener(topics = "usersStreamOutput", clientIdPrefix = "json", containerFactory = "kafkaListenerObjectContainerFactory")
    public void listenAsObject(ConsumerRecord<String, Users> cr, @Payload Users payload) {
//    	System.out.printf("Logger 11111111 [JSON] received key {}: Type [{}] | Payload: {} | Record: {}", cr.key(), payload, cr.toString());
//    	System.out.printf("Logger 11111111 [JSON] received key {}: Type %d | Payload: %s | Record: %s%n", cr.key(), payload, cr.toString());
    	System.out.println("Logger 11111111 [JSON] received key : " + cr.key());
    	System.out.println("Logger 11111111 [JSON] received header : " + typeIdHeader(cr.headers()));
    	System.out.println("Logger 11111111 [JSON] received payload : " + payload);
    	System.out.println("Logger 11111111 [JSON] received cr : " + cr.toString());
//        log.info("Logger 1 [JSON] received key {}: Type [{}] | Payload: {} | Record: {}", cr.key(), typeIdHeader(cr.headers()), payload, cr.toString());
//        latch.countDown();
    }

    @KafkaListener(topics = "usersStreamOutput", clientIdPrefix = "string", groupId = "group_id", containerFactory = "kafkaListenerStringContainerFactory")
	public void listenasString(ConsumerRecord<String, String> cr, @Payload String payload/* , @Header(KafkaHeaders.RECEIVED_PARTITION_ID) int partition */) {
//    	System.out.printf("Logger 22222222 [String] received key {}: Type [{}] | Payload: {} | Record: {}", cr.key(), typeIdHeader(cr.headers()), payload, cr.toString());
//    	System.out.printf("Logger 22222222 [String] received key {}: Type %d | Payload: %s | Record: %s%n", cr.key(), typeIdHeader(cr.headers()), payload, cr.toString());
    	System.out.println("Logger 22222222 [String] received key : " + cr.key());
    	System.out.println("Logger 22222222 [String] received header : " + typeIdHeader(cr.headers()));
    	System.out.println("Logger 22222222 [String] received payload : " + payload);
    	System.out.println("Logger 22222222 [String] received cr : " + cr.toString());
//        log.info("Logger 2 [String] received key {}: Type [{}] | Payload: {} | Record: {}", cr.key(), typeIdHeader(cr.headers()), payload, cr.toString());
//        latch.countDown();
    }

    @KafkaListener(topics = "usersStreamOutput", clientIdPrefix = "bytearray", containerFactory = "kafkaListenerByteArrayContainerFactory")
    public void listenAsByteArray(ConsumerRecord<String, byte[]> cr, @Payload byte[] payload) {
//    	System.out.printf("Logger 33333333 [ByteArray] received key {}: Type [{}] | Payload: {} | Record: {}", cr.key(), typeIdHeader(cr.headers()), payload, cr.toString());
//    	System.out.printf("Logger 33333333 [ByteArray] received key {}: Type %d | Payload: %s | Record: %s%n", cr.key(), typeIdHeader(cr.headers()), payload, cr.toString());
    	System.out.println("Logger 33333333 [ByteArray] received key : " + cr.key());
    	System.out.println("Logger 33333333 [ByteArray] received header : " + typeIdHeader(cr.headers()));
    	System.out.println("Logger 33333333 [ByteArray] received payload : " + payload);
    	System.out.println("Logger 33333333 [ByteArray] received cr : " + cr.toString());
//        log.info("Logger 3 [ByteArray] received key {}: Type [{}] | Payload: {} | Record: {}", cr.key(), typeIdHeader(cr.headers()), payload, cr.toString());
//        latch.countDown();
    }
    
    private static String typeIdHeader(Headers headers) {
        return StreamSupport.stream(headers.spliterator(), false)
                .filter(header -> header.key().equals("__TypeId__"))
                .findFirst().map(header -> new String(header.value())).orElse("N/A");
    }
    
//    @KafkaListener(topics = "usersStreamOutput")
    @KafkaListener(topics = "#{'${spring.kafka.topics}'.split(',')}", concurrency = "2", groupId = "group_id3")
    @SendTo("usersStream")
    public String listenAndReply(String message) {
//    	System.out.printf("ListenAndReply [{}]", message);
    	System.out.println("ListenAndReply message: " + message);
//        LOG.info("ListenAndReply [{}]", message);
        return "This is a reply sent after receiving message";
    }
    
//    @KafkaListener(topics = {"usersStream","usersStreamOutput"}, groupId = "reflectoring-group-2")
    @KafkaListener(topics = "#{'${spring.kafka.topics}'.split(',')}", concurrency = "2", groupId = "group_id1")
    public void commonListenerForMultipleTopics(String message) {
    	System.out.println("MultipleTopicListener message:" + message);
    }
    
    //Cannot convert from [java.lang.String] to [my.maven.project.model.Users] for GenericMessage [payload={"userId":1,"username":"User1","password":"Pass1"}, headers={kafka_offset=147, kafka_consumer=org.apache.kafka.clients.consumer.KafkaConsumer@1dbb567d, kafka_timestampType=CREATE_TIME, kafka_receivedMessageKey=A Practical Advice, kafka_receivedPartitionId=0, kafka_receivedTopic=usersStream, kafka_receivedTimestamp=1636733073196, __TypeId__=[B@35a6abe9, kafka_groupId=group_id2 #that will be used by default by our consumers.}]
//    @KafkaListener(topics = "#{'${spring.kafka.topics}'.split(',')}")
//    public void commonListenerForMultipleTopics(Users message) {
//    	System.out.println("MultipleTopicListener message:" + message);
//    }
    
    //Failed to convert message payload '"5"' to '[B';
//    @KafkaListener(topics = "#{'${spring.kafka.topics}'.split(',')}", concurrency = "2", groupId = "group_id3")
//    public void commonListenerForMultipleTopics(byte[] message) {
//    	System.out.println("MultipleTopicListener message:" + message);
//    }
    
    @KafkaListener(topics = "#{'${spring.kafka.topics}'.split(',')}", concurrency = "2", groupId = "group_id2")
    public void commonListenerForMultipleTopics2(String message) {
    	System.out.println("MultipleTopicListener2 message:" + message);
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
