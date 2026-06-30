package com.Ecommerce.student_service.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("studentApi")
public class StudentController {

    @GetMapping("/students")
    public List<String> studentNmae() {
        ArrayList<String> name=new ArrayList<>();
        name.add("shivam");
        name.add("rajan");
        return name;

    }
}
