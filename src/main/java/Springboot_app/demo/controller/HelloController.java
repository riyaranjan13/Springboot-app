package Springboot_app.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Hello from Spring Boot Docker Application!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World from Docker!";
    }
}
