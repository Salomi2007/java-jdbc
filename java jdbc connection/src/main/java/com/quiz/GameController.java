package com.quiz;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/game")
public class GameController {
    
    @Autowired
    private GeneralKnowledgeQuiz generalQuiz;
    
    @Autowired
    private ScienceQuiz scienceQuiz;
    
    @Autowired
    private PlayerRepository playerRepository;
    
    @PostMapping("/join")
    public Map<String, Object> joinGame(@RequestBody Map<String, String> request) {
        String playerName = request.get("name");
        String sessionId = UUID.randomUUID().toString();
        
        Player player = new Player(playerName, sessionId);
        playerRepository.save(player);
        
        return Map.of("sessionId", sessionId, "message", "Joined game successfully");
    }
    
    @GetMapping("/question/{type}")
    public Map<String, Object> getQuestion(@PathVariable String type) {
        QuizGame quiz = type.equals("science") ? scienceQuiz : generalQuiz;
        Question question = quiz.askQuestion();
        
        if (question == null) {
            return Map.of("error", "No questions available");
        }
        
        return Map.of(
            "id", question.getId(),
            "question", question.getQuestionText(),
            "options", question.getOptions(),
            "timestamp", System.currentTimeMillis()
        );
    }
    
    @PostMapping("/answer")
    public Map<String, Object> submitAnswer(@RequestBody Map<String, Object> request) {
        String sessionId = (String) request.get("sessionId");
        String answer = (String) request.get("answer");
        String correctAnswer = (String) request.get("correctAnswer");
        String quizType = (String) request.get("quizType");
        long responseTime = ((Number) request.get("responseTime")).longValue();
        
        Player player = playerRepository.findBySessionId(sessionId).orElse(null);
        if (player == null) {
            return Map.of("error", "Player not found");
        }
        
        QuizGame quiz = quizType.equals("science") ? scienceQuiz : generalQuiz;
        int points = quiz.evaluateAnswer(answer, correctAnswer, responseTime);
        
        player.addScore(points);
        playerRepository.save(player);
        
        return Map.of(
            "correct", points > 0,
            "points", points,
            "totalScore", player.getScore()
        );
    }
}