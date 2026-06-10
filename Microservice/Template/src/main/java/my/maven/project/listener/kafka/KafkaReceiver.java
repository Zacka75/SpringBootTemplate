package my.maven.project.listener.kafka;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.PartitionOffset;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(value = "app.kafka.enabled", havingValue = "true", matchIfMissing = true)
public class KafkaReceiver {
	
//	@KafkaListener(topics = "${kafka.topic.name}", groupId = "${spring.kafka.consumer.group-id}")
	//@KafkaListener(topics = "topic1, topic2", groupId = "${spring.kafka.consumer.group-id}")
	public void listenGroupFoo(String message) {
	    System.out.println("Received Message in group foo: " + message);
	}
	
//	@KafkaListener(topics = "${kafka.topic.name}")
	public void listenWithHeaders(@Payload String message, @Header(KafkaHeaders.RECEIVED_PARTITION_ID) int partition) {
	      System.out.println("Received Message: " + message + " from partition: " + partition);
	}
	
	// no 'KafkaListenerContainerFactory' with id 'partitionsKafkaListenerContainerFactory' was found in the application context
	@KafkaListener(
			topicPartitions = @TopicPartition(topic = "${kafka.topic.name}",
			partitionOffsets = {
					@PartitionOffset(partition = "0", initialOffset = "0"), 
					@PartitionOffset(partition = "3", initialOffset = "0")}),
			containerFactory = "filterKafkaListenerContainerFactory")
//	@KafkaListener(topicPartitions = @TopicPartition(topic = "topicName", partitions = { "0", "1" }))
	public void listenToPartition(
			@Payload String message, 
			@Header(KafkaHeaders.RECEIVED_PARTITION_ID) int partition) {
		System.out.println("Received Message: " + message + "from partition: " + partition);
	}
	
//	@KafkaListener(
//			topics = "${kafka.topic.name}", 
//			containerFactory = "filterKafkaListenerContainerFactory")
	public void listenWithFilter(String message) {
		System.out.println("Received Message in filtered listener: " + message);
	}

}
