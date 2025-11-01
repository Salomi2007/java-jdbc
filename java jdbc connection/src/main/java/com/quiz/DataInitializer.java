package com.quiz;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private QuestionRepository questionRepository;
    
    @Override
    public void run(String... args) {
        if (questionRepository.count() == 0) {
            // General Knowledge Questions
            questionRepository.save(new Question(
                "What is the capital of France?",
                Arrays.asList("London", "Berlin", "Paris", "Madrid"),
                "Paris",
                "general"
            ));
            
            questionRepository.save(new Question(
                "Which planet is known as the Red Planet?",
                Arrays.asList("Venus", "Mars", "Jupiter", "Saturn"),
                "Mars",
                "general"
            ));
            
            // Science Questions
            questionRepository.save(new Question(
                "What is the chemical symbol for water?",
                Arrays.asList("H2O", "CO2", "NaCl", "O2"),
                "H2O",
                "science"
            ));
            
            questionRepository.save(new Question(
                "What is the speed of light?",
                Arrays.asList("300,000 km/s", "150,000 km/s", "450,000 km/s", "200,000 km/s"),
                "300,000 km/s",
                "science"
            ));
        }
    }
}