package com.Ecommerce.student_service.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.client.RestTemplate;

import com.Ecommerce.student_service.client.CourseClient;

@RestController
@RequestMapping("/studentApi")
public class StudentController {

    // @Autowired
    // private RestTemplate restTemplate;
    
    @Autowired
    private CourseClient client;

    @GetMapping("/students")
    public List<String> studentNmae() {
        ArrayList<String> name=new ArrayList<>();
        name.add("shivam");
        name.add("rajan");
        return name;


    }

    @GetMapping("/students-with-course")
    public Map<String , Object> getStudentWithCourse() {
        List<String> students=studentNmae();
        // List<String> courses=restTemplate.getForObject("http://localhost:8763/courseApi/courses", List.class);
        List<String> courses=client.getCourses();
        Map<String,Object> response=new HashMap<>();
        response.put("students", students);
        response.put("courses", courses);
        return response;
    }
}
