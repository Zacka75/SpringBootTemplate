package my.maven.project.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;


/**
 * NO application.properties
 * 
 * 		<dependency>
 * 			<groupId>org.springframework.kafka</groupId>
 * 			<artifactId>spring-kafka</artifactId>
 * 		</dependency>
 * 		
 * @author andrea
 *
 */
@Configuration
@EnableKafka
public class KafkaConfig {

	@Bean
	public NewTopic topic() {
//		return new NewTopic("users", 1, (short) 1);
		return TopicBuilder.name("users").partitions(1).replicas(1).build();
	}
	
	@Bean
	public NewTopic topic2() {
//		return new NewTopic("users", 1, (short) 1);
		return TopicBuilder.name("usersOutput").partitions(1).replicas(1).build();
	}
	
	// FOR A NO SPRINGBOOT APPLICATION
//	@Bean
//	public KafkaAdmin admin() {
//	  Map<String, Object> configs = new HashMap<>();
//	  configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
//	  return new KafkaAdmin(configs);
//	}

}
