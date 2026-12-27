package com.anish.spring_boot_anish;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@SpringBootApplication
public class SpringBootAnishApplication implements CommandLineRunner {

	Map<String,NotificationServiceInterface> notificationServiceInterfaceMap;
	public SpringBootAnishApplication( Map<String,NotificationServiceInterface> notificationServiceInterfaceMap ){
		this.notificationServiceInterfaceMap = notificationServiceInterfaceMap;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringBootAnishApplication.class, args);


	}
	@Override
	public void run(String... args) throws Exception{
		for(Map.Entry<String,NotificationServiceInterface> notificationService : notificationServiceInterfaceMap.entrySet()){
			notificationService.getValue().sends("hello everyone");
		}
	}

}
