package com.fullstack.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Slf4j
public class ApplicationController {

    @GetMapping
    public ResponseEntity<String> sayHello(){
        return new ResponseEntity<>("Hey Welcome to Full Stack Java Developer", HttpStatus.OK);
    }

    @GetMapping("/services")
    public ResponseEntity<String> sayServices(){
        return new ResponseEntity<>("SOFTWARE DEVELOPMENT | MOBILE APP DEVELOPMENT", HttpStatus.OK);
    }

    @GetMapping("/address")
    public ResponseEntity<String> sayAddress(){
        return new ResponseEntity<>("INSPIRIA MALL, PUNE, INDIA", HttpStatus.OK);
    }
}
