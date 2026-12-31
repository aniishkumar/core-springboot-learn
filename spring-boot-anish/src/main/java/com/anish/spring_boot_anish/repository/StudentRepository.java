package com.anish.spring_boot_anish.repository;

import com.anish.spring_boot_anish.entities.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository <StudentEntity,Long>{

}
