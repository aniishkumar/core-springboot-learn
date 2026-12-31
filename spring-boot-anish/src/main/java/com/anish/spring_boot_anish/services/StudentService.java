package com.anish.spring_boot_anish.services;

import java.util.List;
import com.anish.spring_boot_anish.entities.StudentEntity;
import com.anish.spring_boot_anish.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public StudentEntity getStudentById(Long studentId){
        return studentRepository.findById(studentId).orElse(null);
    }

    public List<StudentEntity> getAllStudents(){
        return studentRepository.findAll();

    }

}
