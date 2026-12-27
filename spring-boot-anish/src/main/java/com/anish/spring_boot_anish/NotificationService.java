package com.anish.spring_boot_anish;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class NotificationService {
    public void send(){
        System.out.println("sending");
    }
    @PostConstruct
    public void afterInit(){
        System.out.println("Before notification bean is used...");
    }

    @PreDestroy
    public void beforeDestroy(){
        System.out.println("before destroying notification bean");
    }
}
