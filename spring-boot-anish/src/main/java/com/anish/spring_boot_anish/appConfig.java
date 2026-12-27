package com.anish.spring_boot_anish;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class appConfig {
    @Bean
    NotificationService notificationService (){

        //custom logic
        System.out.println("before making the noti service object");
        return new NotificationService();
    }
}
