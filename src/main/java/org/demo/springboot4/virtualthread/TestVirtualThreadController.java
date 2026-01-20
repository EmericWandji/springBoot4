package org.demo.springboot4.virtualthread;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/virtual-thread")
public class TestVirtualThreadController {
    private final NotificationService notificationService;

    public TestVirtualThreadController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/test-massif")
    public String test() {
        // On lance 10 000 tâches asynchrones d'un coup
        for (int i = 0; i < 10000; i++) {
            notificationService.sendEmail("user" + i + "@test.com", "Hello");
        }
        return "10 000 threads virtuels lancés !";
    }
}