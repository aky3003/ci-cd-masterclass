package com.substring.stringbootapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class WelcomeController {

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(){
        return ResponseEntity.ok("Welcome to String Boot App");
    }

    @GetMapping("/users")
    public ResponseEntity<Map<String,Object>> getUser(){
        return ResponseEntity.ok(Map.of("name","substring technologies","Live",true));
    }
}
