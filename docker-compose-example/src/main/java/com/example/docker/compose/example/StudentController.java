package com.example.docker.compose.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentRepo studentRepo;
    @PostMapping
    public Student create(@RequestBody Student student){
         Student s=studentRepo.save(student);
        return s;
    }
    @GetMapping("/get")
    public List<Student> get(){
         return studentRepo.findAll();
    }


}
