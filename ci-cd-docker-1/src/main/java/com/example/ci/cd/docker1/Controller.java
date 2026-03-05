package com.example.ci.cd.docker1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/cicd")
    public String shwo(){
        return "hi from ci/cd pipelines";
    }
}
