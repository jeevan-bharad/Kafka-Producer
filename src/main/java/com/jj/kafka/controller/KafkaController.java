package com.jj.kafka.controller;

import com.jj.kafka.model.Course;
import com.jj.kafka.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaService kafkaService;

    @PostMapping("/add-course")
    public ResponseEntity<String> addCourse(@RequestBody Course course)
    {
        
       return new ResponseEntity<>(kafkaService.sendMessage(course), HttpStatus.OK);
    }
}
