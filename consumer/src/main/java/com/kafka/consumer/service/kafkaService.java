package com.kafka.consumer.service;


import com.kafka.consumer.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class kafkaService {

   private String message;

    @KafkaListener(topics = "kafka",groupId = "kafka-group")
    public String consume(Course course){
        message =course+"Got the data from kafka";
        System.out.println(message);

        return "course message sent to kafka server";
    }

    public String getMessage() {
        return message;
    }
}
