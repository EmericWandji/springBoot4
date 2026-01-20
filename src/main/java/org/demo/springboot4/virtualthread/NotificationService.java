package org.demo.springboot4.virtualthread;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final EmailClient emailClient;

    public NotificationService(EmailClient emailClient) {
        this.emailClient = emailClient;
    }

    @Async
    public void sendEmail(String to, String message) {
        // S'exécute sur un virtual thread
        emailClient.send(to, message);
    }
}
