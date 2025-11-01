package com.quiz;

import jakarta.persistence.*;

@Entity
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private int score; // Encapsulated score
    private String sessionId;
    
    public Player() {}
    
    public Player(String name, String sessionId) {
        this.name = name;
        this.sessionId = sessionId;
        this.score = 0;
    }
    
    // Encapsulation - controlled access to score
    public void addScore(int points) {
        this.score += points;
    }
    
    public void resetScore() {
        this.score = 0;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
}