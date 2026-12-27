package com.anish.spring_boot_anish;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class appConfig {

    NotificationService notificationService (){

        //custom logic
        return new NotificationService();
    }
}
