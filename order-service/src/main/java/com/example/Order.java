package com.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String item;

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getItem() {
        return item;
    }

}
