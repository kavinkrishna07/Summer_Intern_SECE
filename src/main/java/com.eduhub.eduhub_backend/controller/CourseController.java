package com.eduhub.eduhub_backend.controller;


import com.eduhub.eduhub_backend.component.Courses;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public  class CourseController{

    {
        List<Courses> crs =new ArrayList<>();
        crs.add(new Courses(1, "JAVA", 4));
        crs.add(new Courses(2, "C++", 5));
        crs.add(new Courses(3, "C", 2));
        crs.add(new Courses(4, "PYTHON", 3));
        crs.add(new Courses(5, "RUST", 4));
    }
    {
        System.out.println("kkk");
    }




}
