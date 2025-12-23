package org.demo.springboot4.virtualthread;

import jakarta.persistence.*;
import lombok.Setter;
import org.jspecify.annotations.NullMarked;

@Entity
@Table(name = "orders")
@NullMarked // 💡 Concept JSpecify : tout est considéré comme non-nul
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String product;
    @Setter
    private Double amount;

    // Constructeurs
    public Order() {}

    public Order(String product, Double amount) {
        this.product = product;
        this.amount = amount;
    }

    // Getters / Setters
    public Long getId() { return id; }
    public String getProduct() { return product; }

    public Double getAmount() { return amount; }
}
