package com.quiz;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Random;

// Inheritance - extends QuizGame
@Component
public class ScienceQuiz extends QuizGame {
    
    @Autowired
    private QuestionRepository questionRepository;
    
    private Random random = new Random();
    
    public ScienceQuiz() {
        super("Science");
    }
    
    @Override
    public Question askQuestion() {
        List<Question> questions = questionRepository.findByCategory("science");
        if (questions.isEmpty()) return null;
        return questions.get(random.nextInt(questions.size()));
    }
    
    // Polymorphism - Override evaluateAnswer with bonus points for quick answers
    @Override
    public int evaluateAnswer(String userAnswer, String correctAnswer, long responseTime) {
        if (isCorrect(userAnswer, correctAnswer)) {
            int basePoints = 15; // Higher base points for science
            
            // Bonus points for quick answers (under 5 seconds)
            if (responseTime < 5000) {
                int bonusPoints = Math.max(1, (int)(10 - responseTime / 500));
                return basePoints + bonusPoints;
            }
            return basePoints;
        }
        return 0;
    }
}