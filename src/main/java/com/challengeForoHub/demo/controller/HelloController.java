package com.challengeForoHub.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/hello")
public class HelloController {

    // Endpoint de prueba para verificar funcionamiento del servidor
    @GetMapping
    public String hello() {
        return "Hello World";
    }

}