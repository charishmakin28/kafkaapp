package com.kafka.producer.service;


import com.kafka.producer.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class kafkaService {

    @Autowired
    private KafkaTemplate<String,Course>  kafkaTemplate;

    public String sendMessage(Course course){

        kafkaTemplate.send("kafka","course",course);
        return "course message sent to kafka server";
    }
}
