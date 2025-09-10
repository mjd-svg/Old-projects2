# Quiz App

A Java-based command-line quiz application that tests your knowledge across various categories including general knowledge, science, and technology.

## Features

- **Multiple Quiz Categories**: Questions from general knowledge, science, and technology
- **Interactive Quiz Experience**: Answer multiple-choice questions with immediate feedback
- **Score Tracking**: Keep track of your performance with detailed results
- **Question Management**: View all questions and add new ones
- **Performance Feedback**: Get personalized feedback based on your score

## Project Structure

```
quiz-app/
├── Main.java          # Application entry point
├── QuizManager.java   # Core quiz logic and management
├── Question.java      # Question data model
└── README.md          # This documentation file
```

## How to Run

1. **Compile the application**:
   ```bash
   javac *.java
   ```

2. **Run the application**:
   ```bash
   java Main
   ```

## Usage

1. **Main Menu Options**:
   - **1. Start Quiz**: Begin a new quiz with 10 questions
   - **2. View All Questions**: See all available questions with answers
   - **3. Add New Question**: Add a custom question to the quiz
   - **4. Exit**: Quit the application

2. **Quiz Format**:
   - Each question has 4 multiple-choice options
   - Answer by entering the number (1-4) of your choice
   - Immediate feedback after each answer
   - Detailed results at the end

## Sample Questions

The app includes questions like:
- "What is the capital of France?"
- "Which planet is known as the Red Planet?"
- "What does CPU stand for?"
- "Which programming language was created by James Gosling?"

## Example Usage

```
=== Quiz App ===

Main Menu:
1. Start Quiz
2. View All Questions
3. Add New Question
4. Exit
Choose an option: 1

=== Quiz Started ===

Question 1:
What is the capital of France?
1. London
2. Berlin
3. Paris
4. Madrid
Your answer (1-4): 3
✅ Correct!

Question 2:
Which planet is known as the Red Planet?
1. Venus
2. Mars
3. Jupiter
4. Saturn
Your answer (1-4): 2
✅ Correct!

...

=== Quiz Results ===
Total Questions: 10
Correct Answers: 8
Score: 8/10
Percentage: 80.0%
🎉 Excellent! You're a quiz master!
```

## Technical Details

- **Question Storage**: Uses ArrayList for storing quiz questions
- **Categories**: General Knowledge, Science, Technology
- **Scoring System**: Tracks correct answers and calculates percentage
- **Feedback System**: Provides personalized feedback based on performance
- **Extensible**: Easy to add new questions and categories

## Future Enhancements

- Multiple difficulty levels
- Timed quizzes
- Category-specific quizzes
- High score tracking
- File-based question storage
- Graphical user interface (GUI)
- Multiplayer mode
- Question randomization
- Hint system
- Progress tracking
