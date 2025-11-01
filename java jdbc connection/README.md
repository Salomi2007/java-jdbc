# Quiz Battle Game - Spring Boot Implementation

## OOP Concepts Implemented

### 1. Encapsulation ✅
- **Question class**: Private fields for questionText, options, correctAnswer with public getters/setters
- **Player class**: Private score field with controlled access via addScore() and resetScore() methods
- Data is stored privately and accessed through controlled methods

### 2. Abstraction ✅
- **QuizGame abstract class**: Defines abstract methods askQuestion() and evaluateAnswer()
- Provides common functionality while hiding implementation details
- Forces concrete classes to implement required methods

### 3. Inheritance ✅
- **GeneralKnowledgeQuiz extends QuizGame**
- **ScienceQuiz extends QuizGame**
- Both inherit common functionality and implement abstract methods

### 4. Polymorphism ✅
- **evaluateAnswer() method overridden in both quiz types**:
  - GeneralKnowledgeQuiz: Basic 10 points for correct answers
  - ScienceQuiz: 15 base points + bonus points for quick answers (under 5 seconds)

## Setup Instructions for STS (Spring Tool Suite)

### 1. Database Setup
1. Install PostgreSQL and pgAdmin
2. Create database: `CREATE DATABASE quizdb;`
3. Update credentials in `application.properties` if needed

### 2. Import Project in STS
1. File → Import → Existing Maven Projects
2. Browse to project folder
3. Select pom.xml
4. Click Finish

### 3. Run Application
1. Right-click on QuizBattleApplication.java
2. Run As → Spring Boot App
3. Access at: http://localhost:8080

### 4. Test the Game
1. Open browser to http://localhost:8080
2. Enter player name and join game
3. Select quiz type (General Knowledge or Science)
4. Answer questions and see polymorphic scoring in action

## Key Features
- Multiplayer support with session management
- Real-time scoring with different algorithms per quiz type
- PostgreSQL integration with JPA
- RESTful API endpoints
- Responsive HTML frontend

## API Endpoints
- POST /api/game/join - Join game
- GET /api/game/question/{type} - Get question
- POST /api/game/answer - Submit answer