package com.anish.spring_boot_anish;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootAnishApplication implements CommandLineRunner {
	@Autowired
	NotificationService notificationService1;
	@Autowired
	NotificationService notificationService2;

	public static void main(String[] args) {
		SpringApplication.run(SpringBootAnishApplication.class, args);


	}
	@Override
	public void run(String... args) throws Exception{
		System.out.println(notificationService1.hashCode());
		System.out.println(notificationService2.hashCode());
	}

}
