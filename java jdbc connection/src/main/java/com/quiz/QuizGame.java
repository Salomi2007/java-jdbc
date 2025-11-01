package com.quiz;

// Abstraction - Abstract base class
public abstract class QuizGame {
    protected String gameType;
    
    public QuizGame(String gameType) {
        this.gameType = gameType;
    }
    
    // Abstract methods for abstraction
    public abstract Question askQuestion();
    public abstract int evaluateAnswer(String userAnswer, String correctAnswer, long responseTime);
    
    // Common method
    public String getGameType() {
        return gameType;
    }
    
    protected boolean isCorrect(String userAnswer, String correctAnswer) {
        return userAnswer != null && userAnswer.trim().equalsIgnoreCase(correctAnswer.trim());
    }
}