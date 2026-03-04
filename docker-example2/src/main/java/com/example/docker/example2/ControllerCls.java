package com.example.docker.example2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerCls {
    @GetMapping("/docker")
    public String con(){
        return "hii am practising docker";
    }
}
