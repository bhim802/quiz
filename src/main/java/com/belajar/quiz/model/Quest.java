package com.belajar.quiz.model;

import jakarta.persistence.*;

@Entity
public class Quest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int orderNumber;

    public Quest() {}

    public Quest(String title, int orderNumber) {
        this.title = title;
        this.orderNumber = orderNumber;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public int getOrderNumber() { return orderNumber; }
}