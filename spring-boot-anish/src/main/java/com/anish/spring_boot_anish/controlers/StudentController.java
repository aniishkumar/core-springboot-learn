package com.anish.spring_boot_anish.controlers;

import com.anish.spring_boot_anish.dtos.StudentDTO;
import com.anish.spring_boot_anish.entities.StudentEntity;
import com.anish.spring_boot_anish.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;


@RestController
public class StudentController {
    private StudentRepository studentRepository;

    StudentController(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }



    @GetMapping("/rollnumber")
    public String getRolNumber(){
        return "CSE20261234";
    }

    @GetMapping("/students/{studentId}")
    public StudentEntity getStudentByID(
            @PathVariable Long studentId
    ){
         return studentRepository.findById(studentId).orElse(null);
    }
    @GetMapping("/students")
    public String getStudent(
            @RequestParam (required = false)Integer age,
            @RequestParam(required = false) String sortBy
    ){
        return "Student details, age :" + age + " sort by :"+ sortBy;
    }
    @PostMapping("/students")
    public StudentEntity createStudent(
            @RequestBody StudentEntity student
    ){
        StudentEntity entity = new StudentEntity(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getActive()
        );
        return studentRepository.save(student);

    }
}