package com.run.deploy.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestEndpoints {

    @Autowired
    private Environment environment;

    @GetMapping("/")
    public String hello() {
        return "Hello, World!";
    }

    @GetMapping("/env")
    public  String getProperty(String property) {
        return environment.getProperty(property);
    }
}

