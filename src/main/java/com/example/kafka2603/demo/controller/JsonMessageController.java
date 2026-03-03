package com.example.kafka2603.demo.controller;

import com.example.kafka2603.demo.kafka.JsonKafkaProducer;
import com.example.kafka2603.demo.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kafka")
public class JsonMessageController {

    private JsonKafkaProducer kafkaProducer;

    public JsonMessageController(JsonKafkaProducer kafkaProducer) {

        this.kafkaProducer = kafkaProducer;
    }

    //http://localhost:8080/api/v1/kafka/publishJson?message=hello%20world
    @PostMapping("/publishJson")
    public ResponseEntity<String> publish(@RequestBody User user){
    kafkaProducer.sendMessage(user);
    return ResponseEntity.ok("Hi Rishi json message successfully sent");
    }

    

}
