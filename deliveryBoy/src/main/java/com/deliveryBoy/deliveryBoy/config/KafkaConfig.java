package com.deliveryBoy.deliveryBoy.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic newLocation(){
        return TopicBuilder.name(LocationConstants.LOCATION_UPDATED).build();
    }


//    @Bean
//    public NewTopic topic(){
//        return TopicBuilder.name("Loccation-update-topic")
////                .partitions()
////                .replicas()
//                .build();
//    }
}
