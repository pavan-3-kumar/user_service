package com.consumer.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;

import com.consumer.entity.ConsumerInfoDto;
import com.consumer.util.UserInfoDeserializer;

@Configuration
@EnableKafka
public class ConsumerSvcConfig {
	@Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;
    @Bean
    public ConsumerFactory<String, ConsumerInfoDto> consumerFactory() {
    	Map<String, Object> config = new HashMap<>();
        config.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        config.put(ConsumerConfig.GROUP_ID_CONFIG, "userinfo-consumer-group");
        
        // Use String for everything first to stop the crashing
        config.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        config.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, UserInfoDeserializer.class); 

        return new DefaultKafkaConsumerFactory<>(config);	
    }
    
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ConsumerInfoDto> kafkaListenerContainerFactory(
            ConsumerFactory<String, ConsumerInfoDto> consumerFactory) {
        ConcurrentKafkaListenerContainerFactory<String, ConsumerInfoDto> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        return factory;
    }
}
