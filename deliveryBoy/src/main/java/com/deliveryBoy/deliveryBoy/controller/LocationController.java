package com.deliveryBoy.deliveryBoy.controller;

import com.deliveryBoy.deliveryBoy.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/location")
public class LocationController {


    @Autowired
    private KafkaService kafkaService;

    @PostMapping
    public ResponseEntity<?> updateLocation(){
        for (int i=0;i<100000;i++) {
            this.kafkaService.updateLocation("(" + Math.round(Math.random() * 100) + ", " + Math.round(Math.random() * 100) + "" + " )");
//        this.kafkaService.updateLocation("("+Math.round(Math.random())+")");
        }
        return new ResponseEntity<>(Map.of("message", "Location updated"), HttpStatus.OK);
    }
}
