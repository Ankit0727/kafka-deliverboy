package com.EndUser.EndUsers.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaConfig {

    private Logger logger = LoggerFactory.getLogger(KafkaConfig.class);

    @KafkaListener(topics = AppConstants.LOCATION_UPDATED, groupId = AppConstants.GROUP_ID)
    public void updatedLocation(String location){
        logger.info("Location UPDATED LIVE ",location);
        System.out.println("message consume" + location);

        //If you want store db or any operation you caj perform here
    }
}
