package org.docker.basics.controller;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/docker")
public class HealthCheckController {

    @GetMapping("/healthcheck")
    public String display() {
     return "Hello, Spring boot application is running fine...";
    }

}
