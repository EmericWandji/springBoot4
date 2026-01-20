package org.demo.springboot4.virtualthread;

import org.springframework.stereotype.Component;

// On crée une interface ou une classe pour EmailClient
@Component
public class EmailClient {
    public void send(String to, String message) {
        // Simule un délai réseau (I/O bloquant)
        try {
            Thread.sleep(1000);
            System.out.println("Email envoyé à " + to + " sur le thread : " + Thread.currentThread());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}