package com.example.docker1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/docker")
    public String show(){
        return "hi my first docker";
    }
}
