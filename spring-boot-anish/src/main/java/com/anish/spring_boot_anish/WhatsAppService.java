package com.anish.spring_boot_anish;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class WhatsAppService implements NotificationServiceInterface {
    @Override
    public void sends(String title) {
        System.out.println("sending whatsapp notification");
        System.out.println("the title is " + title);
    }
}
