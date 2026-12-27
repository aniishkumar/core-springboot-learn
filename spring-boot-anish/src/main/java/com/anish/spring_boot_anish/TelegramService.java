package com.anish.spring_boot_anish;

import org.springframework.stereotype.Component;

@Component
public class TelegramService implements NotificationServiceInterface{

    @Override
    public void sends(String title) {
        System.out.println("Sending Telegeram notification");
        System.out.println("received tite " + title);
    }
}
