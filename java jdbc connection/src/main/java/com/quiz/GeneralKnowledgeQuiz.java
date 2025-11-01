package com.quiz;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Random;

// Inheritance - extends QuizGame
@Component
public class GeneralKnowledgeQuiz extends QuizGame {
    
    @Autowired
    private QuestionRepository questionRepository;
    
    private Random random = new Random();
    
    public GeneralKnowledgeQuiz() {
        super("General Knowledge");
    }
    
    @Override
    public Question askQuestion() {
        List<Question> questions = questionRepository.findByCategory("general");
        if (questions.isEmpty()) return null;
        return questions.get(random.nextInt(questions.size()));
    }
    
    // Polymorphism - Override evaluateAnswer with basic scoring
    @Override
    public int evaluateAnswer(String userAnswer, String correctAnswer, long responseTime) {
        if (isCorrect(userAnswer, correctAnswer)) {
            return 10; // Base points for correct answer
        }
        return 0;
    }
}