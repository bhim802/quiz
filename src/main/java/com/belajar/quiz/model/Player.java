package com.belajar.quiz.model;

import jakarta.persistence.*;

@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int totalXp;

    public Player() {}

    public Player(String name) {
        this.name = name;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getTotalXp() { return totalXp; }
    public void addXp(int amount) { this.totalXp += amount; }
}