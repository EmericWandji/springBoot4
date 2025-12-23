package org.demo.springboot4;

import org.demo.springboot4.virtualthread.Order;
import org.demo.springboot4.virtualthread.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Springboot4Application {

    public static void main(String[] args) {
        SpringApplication.run(Springboot4Application.class, args);
    }

    @Bean
    CommandLineRunner start(OrderRepository repo) {
        return args -> {
            repo.save(new Order("MacBook Pro", 2500.0));
            repo.save(new Order("iPhone 15", 1000.0));
            System.out.println("Données H2 initialisées !");
        };
    }

}
