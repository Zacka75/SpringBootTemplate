package my.maven.project.config;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.ByteArrayDeserializer;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.StreamsConfig;
import org.apache.kafka.streams.errors.LogAndContinueExceptionHandler;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.Grouped;
import org.apache.kafka.streams.kstream.KGroupedStream;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.KTable;
import org.apache.kafka.streams.kstream.Printed;
import org.apache.kafka.streams.kstream.Produced;
import org.apache.kafka.streams.kstream.Suppressed;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.apache.kafka.streams.kstream.Windowed;
import org.apache.kafka.streams.processor.WallclockTimestampExtractor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.kafka.annotation.KafkaStreamsDefaultConfiguration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.KafkaListenerContainerFactory;
import org.springframework.kafka.config.KafkaStreamsConfiguration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.support.serializer.JsonSerde;
import org.springframework.kafka.support.serializer.JsonSerializer;

/**
 * application.properties
 * #Property spring.kafka.streams.application-id with value 'null' is invalid: This property is mandatory and fallback 'spring.application.name' is not set either.
 * spring.application.name=KafkaTemplate
 * 
 * 		<dependency>
 * 			<groupId>org.springframework.kafka</groupId>
 * 			<artifactId>spring-kafka</artifactId>
 * 		</dependency>
 * 		
 * 		<dependency>
 * 		  	<groupId>org.apache.kafka</groupId>
 * 		  	<artifactId>kafka-streams</artifactId>
<!-- 		  	<version>2.3.0</version> -->
 * 		</dependency>
 * 		
 * @author andrea
 * 
 * PER ALTRI PARAMETRI OPZIONALI, VEDERE: https://kafka.apache.org/10/documentation/streams/developer-guide/config-streams.html#application-id
 *
 */
@Configuration
//@Configuration(proxyBeanMethods = false)
@EnableKafkaStreams
public class KafkaStreamsConfig {
	
	private static final String INPUT_TOPIC = "usersStream";
	private static final String OUTPUT_TOPIC = "usersStreamOutput";
	
    @Autowired
    private KafkaProperties kafkaProperties;
	
    @Bean
    public NewTopic kafkaUsersStreamTopic() {
//        return new NewTopic("usersStream", 1, (short) 1);
    	  return TopicBuilder.name("usersStream")
    			    .partitions(1)
    			    .replicas(1)
    			    .compact()
    			    .build();
    }
    
    @Bean
    public NewTopic kafkausersStreamOutputTopic() {
//        return new NewTopic("usersStream", 1, (short) 1);
    	  return TopicBuilder.name("usersStreamOutput")
    			    .partitions(1)
    			    .replicas(1)
    			    .compact()
    			    .build();
    }
    
       
//    @Bean
//    public ProducerFactory<String, Object> producerFactory() {
//      return new DefaultKafkaProducerFactory<>(producerConfigs());
//    }
//     
//    @Bean
//    public Map<String, Object> producerConfigs() {
////        Map<String, Object> props = new HashMap<>();
//        Map<String, Object> props = new HashMap<>(kafkaProperties.buildProducerProperties());
//        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
//        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
//        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
//        return props;
//    }
//    
//    @Bean//(name = "kafkaProducerTemplateService")
//    public KafkaTemplate<String, Object> kafkaTemplate() {
//      return new KafkaTemplate<String, Object>(producerFactory());
//      return new KafkaTemplate<>(producerFactory());
//    }
    
//    @Bean
//    KafkaListenerContainerFactory<ConcurrentMessageListenerContainer<String, String>> kafkaListenerContainerFactory() {
//      ConcurrentKafkaListenerContainerFactory<String, String> factory = new ConcurrentKafkaListenerContainerFactory<>();
//      factory.setConsumerFactory(consumerFactory());
//      factory.setConcurrency(1);
//      factory.getContainerProperties().setPollTimeout(3000);
//      return factory;
//    }
//   
//    @Bean
//    public ConsumerFactory<String, String> consumerFactory() {
//      return new DefaultKafkaConsumerFactory<>(consumerConfigs());
//    }
//   
//    @Bean
//    public Map<String, Object> consumerConfigs() {
//      Map<String, Object> props = new HashMap<>();
//      props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
//      props.put(ConsumerConfig.GROUP_ID_CONFIG, "group_id"); // // No group.id found in consumer config, container properties, or @KafkaListener annotation; a group.id is required when group management is used.
//      props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
//      props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class); // props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
//      // See https://kafka.apache.org/documentation/#consumerconfigs for more properties
//      return props;
//    }
    
    // LO StreamsConfigs VUOLE UNA DELLE SEGUENTI PROPERTIES VALORIZZATE: 
    // - spring.application.name=KafkaTemplate
    // - spring.kafka.streams.application-id=spring-boot-streams
    // ALTRIMENTI: #Property spring.kafka.streams.application-id with value 'null' is invalid: This property is mandatory and fallback 'spring.application.name' is not set either.
//    @Bean//(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_CONFIG_BEAN_NAME) // // The bean 'defaultKafkaStreamsBuilder', defined in class path resource [my/maven/project/config/KafkaStreamsConfig.class], could not be registered. A bean with that name has already been defined in class path resource [org/springframework/kafka/annotation/KafkaStreamsDefaultConfiguration.class] and overriding is disabled.
//    public StreamsConfig kStreamsConfigs() { // Error creating bean with name 'defaultKafkaStreamsBuilder' defined in class path resource [org/springframework/kafka/annotation/KafkaStreamsDefaultConfiguration.class]: Bean instantiation via factory method failed; nested exception is org.springframework.beans.BeanInstantiationException: Failed to instantiate [org.springframework.kafka.config.StreamsBuilderFactoryBean]: Factory method 'defaultKafkaStreamsBuilder' threw exception; nested exception is org.springframework.beans.factory.UnsatisfiedDependencyException: Error creating bean with name 'defaultKafkaStreamsBuilder' defined in org.springframework.kafka.annotation.KafkaStreamsDefaultConfiguration: Unsatisfied dependency expressed through bean property 'streamsConfig': There is no 'defaultKafkaStreamsConfig' org.springframework.kafka.config.KafkaStreamsConfiguration bean in the application context. Consider declaring one or don't use @EnableKafkaStreams.   	
    @Bean(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_CONFIG_BEAN_NAME)
    public KafkaStreamsConfiguration kStreamsConfigs() {
    	
//        Map<String, Object> props = new HashMap<>();
        Map<String, Object> props = new HashMap<>(kafkaProperties.buildProducerProperties());
//    	Properties props = new Properties();
        props.put(StreamsConfig.APPLICATION_ID_CONFIG, "testStreams"); //org.apache.kafka.common.config.ConfigException: Missing required configuration "application.id" which has no default value. ANCHE CON spring.kafka.streams.application-id
        props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092"); //org.apache.kafka.common.config.ConfigException: Missing required configuration "bootstrap.servers" which has no default value.
//        props.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, Serdes.Integer().getClass().getName());
//        props.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, Serdes.String().getClass().getName());
//        props.put(StreamsConfig.DEFAULT_TIMESTAMP_EXTRACTOR_CLASS_CONFIG, WallclockTimestampExtractor.class.getName());
//	    props.put(StreamsConfig.DEFAULT_DESERIALIZATION_EXCEPTION_HANDLER_CLASS_CONFIG, Foo.class);
//	    props.put(StreamsConfig.CACHE_MAX_BYTES_BUFFERING_CONFIG, 1000);
//        props.put("default.deserialization.exception.handler", LogAndContinueExceptionHandler.class);
//        props.put(StreamsConfig.REPLICATION_FACTOR_CONFIG, 3);
//        props.put(StreamsConfig.producerPrefix(ProducerConfig.ACKS_CONFIG), "all");
        
//        return new StreamsConfig(props);
      return new KafkaStreamsConfiguration(props);
    }

    @Bean
    public KStream<String, String> kStream(StreamsBuilder kStreamBuilder) {
//  public KStream<String, byte[]> kStream(StreamsBuilder kStreamBuilder) {

//        KStream<String, String> stream = kStreamBuilder.stream("post.sent");
//        stream.mapValues(post -> post.toString()).to("streamingTopic2");
        
//      KStream<String, String> stream = kStreamBuilder.stream("ks1In");
//      stream.map(this::uppercaseValue).to("ks1Out", Produced.with(Serdes.Integer(), new JsonSerde<>()));
        
//		KStream<String, String> stream = kStreamBuilder.stream(INPUT_TOPIC );
		KStream<String, String> stream = kStreamBuilder.stream( INPUT_TOPIC, Consumed.with(Serdes.String(), Serdes.String()) );	
//    	KStream<String, String> stream = kStreamBuilder.stream( INPUT_TOPIC, Consumed.with(new JsonSerde<>(), new JsonSerde<>()) );	
//		KStream<String, byte[]> stream = kStreamBuilder.stream( INPUT_TOPIC, Consumed.with(Serdes.String(), Serdes.ByteArray()) );	
//		stream.print(Printed.toSysOut()); // METTE IN CONSOLE OUTPUT: [KSTREAM-SOURCE-0000000000]: 1, <value>		
//        stream.filter((key, value) -> ((String) value).endsWith("#latin")).to(OUTPUT_TOPIC);
//        stream.filter((key, value) -> ((String) value).endsWith("#latin")).to(OUTPUT_TOPIC, Produced.with(Serdes.String(), Serdes.String()));
		stream.mapValues(post -> post.toString()).to(OUTPUT_TOPIC, Produced.with(Serdes.String(), Serdes.String()));
//        stream.mapValues(post -> post).to(OUTPUT_TOPIC, Produced.with(Serdes.String(), Serdes.ByteArray()));
//		stream.mapValues(post -> post.toString()).to(OUTPUT_TOPIC, Produced.with(new JsonSerde<>(), new JsonSerde<>()));
        
//        KStream<Integer, Long> events = stream.map((k, v) -> new KeyValue<Integer, Long>(v.getPageId(), v.getUserId()));
//
//        KGroupedStream<Integer, Long> groupedStream = events.groupByKey(Grouped.with(Serdes.Integer(), Serdes.Long()));
//        KTable<Windowed<Integer>, Long> windowedCount = groupedStream
//                    .windowedBy(TimeWindows.of(Duration.ofMinutes(10)).grace(ofMillis(5L)))
//                    .count()
//                    .suppress(Suppressed.untilWindowCloses(unbounded()));
//
//            windowedCount.toStream()
//                    .map((key, value) -> new KeyValue<>(key.key().intValue(),value.longValue()))
//                    .to("test_topic",Produced.with(Serdes.Integer(),Serdes.Long()));
//            
//            KStream<Long, Long> events = stream.map((k, v) -> new KeyValue<Long, Long>((long) v.getPageId(), v.getUserId()));
//
//            KGroupedStream<Long, Long> groupedStream = events.groupByKey(Grouped.with(Serdes.Long(), Serdes.Long()));
//            KTable<Windowed<Long>, Long> windowedCount = groupedStream
//                        .windowedBy(TimeWindows.of(Duration.ofMinutes(10)).grace(ofMillis(5L)))
//                        .count()
//                        .suppress(Suppressed.untilWindowCloses(unbounded()));
//
//                windowedCount.toStream()
//                        .map((key, value) -> new KeyValue<>(key.key().longValue(),value.longValue()))
//                        .to("test_topic",Produced.with(Serdes.Long(),Serdes.Long()));

//      stream.print();        
//        stream.print(Printed.toSysOut()); // METTE IN CONSOLE OUTPUT: [KSTREAM-SOURCE-0000000000]: 1, <value>	

        return stream;
    }

      // The bean 'defaultKafkaStreamsBuilder', defined in class path resource [my/maven/project/config/KafkaStreamsConfig.class], could not be registered. A bean with that name has already been defined in class path resource [org/springframework/kafka/annotation/KafkaStreamsDefaultConfiguration.class] and overriding is disabled.
//	  @Bean//(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_BUILDER_BEAN_NAME)
//	  public StreamsBuilderFactoryBean defaultKafkaStreamsBuilder() {
//	    return new StreamsBuilderFactoryBean(kStreamsConfigs(), new CleanupConfig(true, true));

//	    StreamsBuilderFactoryBean streamsBuilderFactoryBean = new StreamsBuilderFactoryBean();
//	    streamsBuilderFactoryBean.setAutoStartup(false);

//	    StreamsBuilderFactoryBean streamsBuilderFactoryBean = new StreamsBuilderFactoryBean(kStreamsConfigs());
//	    streamsBuilderFactoryBean.setKafkaStreamsCustomizer(customizer());
	    
//	    return streamsBuilderFactoryBean;
//	  }
    
    @Bean
    public ConsumerFactory<String, Object> objectConsumerFactory() {
        final JsonDeserializer<Object> jsonDeserializer = new JsonDeserializer<>();
        jsonDeserializer.addTrustedPackages("*");
        return new DefaultKafkaConsumerFactory<>( kafkaProperties.buildConsumerProperties(), new StringDeserializer(), jsonDeserializer );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object> kafkaListenerObjectContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, Object> factory =  new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(objectConsumerFactory());
        return factory;
    }

    // String Consumer Configuration

    @Bean
    public ConsumerFactory<String, String> stringConsumerFactory() {
        return new DefaultKafkaConsumerFactory<>( kafkaProperties.buildConsumerProperties(), new StringDeserializer(), new StringDeserializer() );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> kafkaListenerStringContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, String> factory = new ConcurrentKafkaListenerContainerFactory<>();
//        factory.setRecordFilterStrategy(record -> record.value().contains("ignored"));
        factory.setConsumerFactory(stringConsumerFactory());
        return factory;
    }

    // Byte Array Consumer Configuration

    @Bean
    public ConsumerFactory<String, byte[]> byteArrayConsumerFactory() {
        return new DefaultKafkaConsumerFactory<>(kafkaProperties.buildConsumerProperties(), new StringDeserializer(), new ByteArrayDeserializer()
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, byte[]> kafkaListenerByteArrayContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, byte[]> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(byteArrayConsumerFactory());
        return factory;
    }

    
    
//    @Bean
//  public KStream<Integer, String> kStream(StreamsBuilder streamsBuilder) {
//      KStream<Integer, String> stream = streamsBuilder.stream("ks1In");
//      stream.map(this::uppercaseValue).to("ks1Out", Produced.with(Serdes.Integer(), new JsonSerde<>()));
//      return stream;
//  }
//
//  private KeyValue<Integer, String> uppercaseValue(Integer key, String value) {
//      return new KeyValue<>(key, value.toUpperCase());
//  }
  
//  private static final String INPUT_TOPIC = "my-spring-kafka-streams-topic";
//  private static final String OUTPUT_TOPIC = "my-spring-kafka-streams-output-topic";
// 
//  @Bean(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_CONFIG_BEAN_NAME)
//  public KafkaStreamsConfiguration kStreamsConfigs() {
//    Map<String, Object> props = new HashMap<>();
//    props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
//    props.put(StreamsConfig.APPLICATION_ID_CONFIG, "myKafkaStreams");
//    props.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, Serdes.String().getClass().getName());
//    props.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, Serdes.String().getClass().getName());
//    return new KafkaStreamsConfiguration(props);
//  }
// 
//  @Bean
//  public KStream<String, String> kStream(StreamsBuilder kStreamBuilder) {
// 
//    KStream<String, String> stream = kStreamBuilder.stream(INPUT_TOPIC);
//    stream.print(Printed.toSysOut());
//    stream.filter((key, value) -> ((String) value).endsWith("#latin")).to(OUTPUT_TOPIC);
// 
//    return stream;
//  }
  
//  @Bean(name = 
//  KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_CONFIG_BEAN_NAME)
//  public KafkaStreamsConfiguration kStreamsConfigs() {
//      return new KafkaStreamsConfiguration(Map.of(
//      		StreamsConfig.APPLICATION_ID_CONFIG, "testStreams",
//      		StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092",
//      		StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, Serdes.Integer().getClass().getName(),
//      		StreamsConfig. DEFAULT_VALUE_SERDE_CLASS_CONFIG, Serdes.String().getClass().getName(),
//      		StreamsConfig.DEFAULT_TIMESTAMP_EXTRACTOR_CLASS_CONFIG, WallclockTimestampExtractor.class.getName()
//      ));
//  }
//  
//  @Bean 
//  public KStream <Integer, String> kStream (StreamsBuilder kStreamBuilder) {
//		KStream<Integer, String> stream = kStreamBuilder.stream("streamingTopic1");
//		stream.mapValues((ValueMapper<String, String>) String::toUpperCase)
// 	 	.groupByKey()
//  		.windowedBy(TimeWindows.of(Duration.ofMillis(1000)))
//  		.reduce((String value1, String value2) -> value1 + value2, Named.as("windowStore"))
//  		.toStream()
//  		.map((windowedId, value) -> new KeyValue <>(windowedId.key(), value))
//  		.filter((i, s) -> s.length() > 40)
//  		.to("streamingTopic2");
// 		stream.print(Printed.toSysOut());
//		return stream;
//  }
	
//	  @Bean(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_BUILDER_BEAN_NAME)
//	  public StreamsBuilderFactoryBean defaultKafkaStreamsBuilder() {
//	    return new StreamsBuilderFactoryBean(kStreamsConfigs(), new CleanupConfig(true, true));
//	  }
//	  
//	  @Bean(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_CONFIG_BEAN_NAME)
//	  public KafkaStreamsConfiguration kStreamsConfigs() {
//	    Map<String, Object> props = new HashMap<>();
//	    props.put(StreamsConfig.APPLICATION_ID_CONFIG, APPLICATION_ID);
//	    props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, this.brokerAddresses);
//	    props.put(StreamsConfig.STATE_DIR_CONFIG, stateStoreDir.toString());
//	    return new KafkaStreamsConfiguration(props);
//	  }

//	  @Bean(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_BUILDER_BEAN_NAME)
//	  public StreamsBuilderFactoryBean defaultKafkaStreamsBuilder() {
//	    StreamsBuilderFactoryBean streamsBuilderFactoryBean = new StreamsBuilderFactoryBean();
//	    streamsBuilderFactoryBean.setAutoStartup(false);
//	    return streamsBuilderFactoryBean;
//	  }
	  
//	  @Bean(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_BUILDER_BEAN_NAME)
//	  public StreamsBuilderFactoryBean defaultKafkaStreamsBuilder() {
//	    StreamsBuilderFactoryBean streamsBuilderFactoryBean = new StreamsBuilderFactoryBean(kStreamsConfigs());
//	    streamsBuilderFactoryBean.setKafkaStreamsCustomizer(customizer());
//	    return streamsBuilderFactoryBean;
//	  }
//	  
//	  @Bean(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_CONFIG_BEAN_NAME)
//	  public KafkaStreamsConfiguration kStreamsConfigs() {
//	    Map<String, Object> props = new HashMap<>();
//	    props.put(StreamsConfig.APPLICATION_ID_CONFIG, APPLICATION_ID);
//	    props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, Collections.singletonList(this.brokerAddresses));
//	    props.put(StreamsConfig.DEFAULT_DESERIALIZATION_EXCEPTION_HANDLER_CLASS_CONFIG, Foo.class);
//	    props.put(StreamsConfig.CACHE_MAX_BYTES_BUFFERING_CONFIG, 1000);
//	    return new KafkaStreamsConfiguration(props);
//	  }
//	  
//	  private KafkaStreamsCustomizer customizer() {
//	    return kafkaStreams -> kafkaStreams.setStateListener(STATE_LISTENER);
//	  }

}
