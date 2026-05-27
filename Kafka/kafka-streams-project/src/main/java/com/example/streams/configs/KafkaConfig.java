package com.example.streams.configs;

import java.util.HashMap;
import java.util.Map;
 
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.apache.kafka.streams.StreamsBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;
 
import com.example.streams.model.OrderEvents;
 
 
@Configuration
public class KafkaConfig {
 
//    @Bean
//    public StreamsBuilder streamsBuilder() {
//        return new StreamsBuilder();
//    }
    
    @Bean
    public ProducerFactory<String, OrderEvents> producerFactory() {
 
        Map<String, Object> config = new HashMap<>();
 
        config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
 
        config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
 
        // ✅ JSON serializer
        config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
 
        return new DefaultKafkaProducerFactory<>(config);
    }
    
    @Bean
    public KafkaTemplate<String, OrderEvents> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }
 
}