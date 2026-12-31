package com.anish.spring_boot_anish.dtos;

import com.anish.spring_boot_anish.controlers.StudentController;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public class StudentDTO {
    private long id;
    private String name;
    private String email;
    private int age;
    @JsonProperty("isActive")
    private Boolean isActive;

    public StudentDTO() {

    }

    public StudentDTO(long id, String name, String email, int age, Boolean isActive) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.isActive = isActive;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Boolean getisActive() {
        return isActive;
    }

    public void setisActive(Boolean active) {
        isActive = active;
    }
}
