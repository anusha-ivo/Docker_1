package com.example.minikube.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/minikube")
    public String hello() {
        return "Hello from Kubernetes!";
    }

}
