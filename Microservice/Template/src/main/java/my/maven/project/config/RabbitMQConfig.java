package my.maven.project.config;

import org.springframework.amqp.core.Queue;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(value = "app.rabbit.enabled", havingValue = "true", matchIfMissing = true)
public class RabbitMQConfig {
	
	  static final String topicExchangeName = "spring-boot-exchange";

	  @Value("${rabbit.queue.name}")
	  String queueName;
	  
	  @Bean
	  Queue queue() {
	      return new Queue(queueName, false);
	  }

	  @Bean
	  TopicExchange exchange() {
	      return new TopicExchange(topicExchangeName);
	  }

}
