package com.jj.kafka.service;

import com.jj.kafka.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private Logger logger = LoggerFactory.getLogger(KafkaService.class);

    @Autowired
    private KafkaTemplate<String,Course> kafkaTemplate;

    public String sendMessage(Course course)
    {
        kafkaTemplate.send(AppConstants.TOPIC_NAME,AppConstants.TOPIC_NAME,course);
        logger.info("MESSAGE SENT TO BROKER=>"+course);
        return  "Messsage send to kafka";
    }
}
