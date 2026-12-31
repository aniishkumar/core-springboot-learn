package com.anish.spring_boot_anish.controlers;

import com.anish.spring_boot_anish.dtos.StudentDTO;
import org.springframework.web.bind.annotation.*;


@RestController
public class StudentController {
    @GetMapping("/rollnumber")
    public String getRolNumber(){
        return "CSE20261234";
    }

    @GetMapping("/students/{studentId}")
    public StudentDTO getStudentByID(
            @PathVariable Long studentId
    ){
         return new StudentDTO(
                 studentId,
                 "anish",
                 "anish@gmail.com",
                 25,
                 true
         );
    }
    @GetMapping("/students")
    public String getStudent(
            @RequestParam (required = false)Integer age,
            @RequestParam(required = false) String sortBy
    ){
        return "Student details, age :" + age + " sort by :"+ sortBy;
    }
    @PostMapping("/students")
    public StudentDTO createStudent(
            @RequestBody StudentDTO student
    ){
        return student;
    }
}