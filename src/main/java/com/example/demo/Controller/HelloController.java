package com.example.demo.Controller;

import org.springframework.boot.SpringBootVersion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(){
        String bootVersion = SpringBootVersion.getVersion();
        String javaVersion = System.getProperty("java.version");
        return "Spring Boot" + bootVersion + ("/java" + javaVersion);
    }
}
