package com.eduhub.eduhub_backend.controller;
import com.eduhub.eduhub_backend.component.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.HttpStatus.OK;


@RestController
public class StudentController {
    @GetMapping("student")

    public ResponseEntity<List<Student>> getStudent(){

        List<Student> list=new ArrayList<>();
        list.add(new Student(1,"kavin","krishna") );
        list.add(new Student(2,"kavin","krishna") );
        list.add(new Student(3,"kavin","krishna") );
        list.add(new Student(4,"kavin","krishna") );
        list.add(new Student(5,"kavin","krishna") );


        return new ResponseEntity<>(list,HttpStatus.OK);
    }

}
