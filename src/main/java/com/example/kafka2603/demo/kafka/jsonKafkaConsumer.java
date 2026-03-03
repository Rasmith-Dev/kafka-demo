package com.example.kafka2603.demo.kafka;

import com.example.kafka2603.demo.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class jsonKafkaConsumer {

    private static final Logger logger = LoggerFactory.getLogger(JsonKafkaProducer.class);

    @KafkaListener( topics = "jsonTopic", groupId = "myGroup")
    public void consume(User user){
        logger.info(String.format("Message Recieved -> : %s", user.toString()));
    }
}
