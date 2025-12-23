package org.demo.springboot4.virtualthread;

import org.springframework.data.jpa.repository.JpaRepository;

// Repository simple
public interface OrderRepository extends JpaRepository<Order, Long> {

}
