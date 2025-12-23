package org.demo.springboot4.virtualthread;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }


    @GetMapping(value = "/all")
    public List<Order> getAllOrder() {
        // Affiche le type de thread dans la console
        System.out.println("Thread utilisé : " + Thread.currentThread());
        return repository.findAll();
    }


    @GetMapping
    public List<Order> getAll() {
        // Affiche le type de thread dans la console
        System.out.println("Thread utilisé : " + Thread.currentThread());
        return repository.findAll();
    }

    @PostMapping
    public Order create(@RequestBody Order order) {
        return repository.save(order);
    }
}
