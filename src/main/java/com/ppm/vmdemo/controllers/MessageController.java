package com.ppm.vmdemo.controllers;

import com.ppm.vmdemo.repository.TestTableRepository;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin("*")
public class MessageController {

    private final TestTableRepository testTableRepository;


    public MessageController(TestTableRepository testTableRepository){
        this.testTableRepository = testTableRepository;
    }

    @GetMapping("/api/test")
    public String Testing(){
        return "Hello World";
    }

    @GetMapping("/api/messages")
    public List<String> getAllMessages(){
        return testTableRepository.findAll()
                                  .stream()
                                  .map(item -> item.getText())
                                  .collect(Collectors.toList());
    }
}
