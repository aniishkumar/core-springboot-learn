package com.anish.spring_boot_anish;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@SpringBootApplication
public class SpringBootAnishApplication implements CommandLineRunner {


	public static void main(String[] args) {
		SpringApplication.run(SpringBootAnishApplication.class, args);


	}
	@Override
	public void run(String... args) throws Exception{

	}

}
