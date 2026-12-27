package com.anish.spring_boot_anish;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@Qualifier("telegram")
@ConditionalOnProperty(
        name = "notification.type",
        havingValue = "telegram"
)
public class TelegramService implements NotificationServiceInterface{

    @Override
    public void sends(String title) {
        System.out.println("Sending Telegeram notification");
        System.out.println("received tite " + title);
    }
}
