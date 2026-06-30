package com.Ecommerce.student_service.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "course-service")
public interface CourseClient {

    @GetMapping("/courseApi/courses")
    List<String> getCourses();

}
