package com.knowlege.cloud.service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/containers")
public class ContainerController {

    @GetMapping("/hello")
    public String helloContainer() {
        return "Hello from Container Service!";
    }
}
