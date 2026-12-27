package com.anish.spring_boot_anish;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier("whatsapp")
@ConditionalOnProperty(
        name = "notification.type",
        havingValue = "wp"
)

public class WhatsAppService implements NotificationServiceInterface {
    @Override
    public void sends(String title) {
        System.out.println("sending whatsapp notification");
        System.out.println("the title is " + title);
    }
}
