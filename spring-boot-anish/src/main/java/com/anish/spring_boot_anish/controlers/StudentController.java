package com.anish.spring_boot_anish.controlers;

import com.anish.spring_boot_anish.dtos.StudentDTO;
import com.anish.spring_boot_anish.entities.StudentEntity;
import com.anish.spring_boot_anish.repository.StudentRepository;
import com.anish.spring_boot_anish.services.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class StudentController {

    private StudentService studentService;

    StudentController(StudentService studentService){
        this.studentService=studentService;
    }


    @GetMapping("/students/{studentId}")
    public StudentEntity getStudentByID(
            @PathVariable Long studentId
    ){
        return studentService.getStudentById(studentId);
    }

    @GetMapping("/students")
    public String getStudent(
            @RequestParam (required = false)Integer age,
            @RequestParam(required = false) String sortBy
    ){
        return "Student details, age :" + age + " sort by :"+ sortBy;
    }

    @GetMapping("/students/all")
    public List<StudentEntity> getAllStudent(){
        return studentService.getAllStudents();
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