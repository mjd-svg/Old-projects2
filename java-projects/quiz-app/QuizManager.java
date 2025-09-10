import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuizManager {
    private Scanner scanner;
    private List<Question> questions;
    private int score;

    public QuizManager() {
        scanner = new Scanner(System.in);
        questions = new ArrayList<>();
        score = 0;
        
        // Initialize with sample questions
        initializeQuestions();
    }

    private void initializeQuestions() {
        // General Knowledge questions
        questions.add(new Question(
            "What is the capital of France?",
            new String[]{"London", "Berlin", "Paris", "Madrid"},
            2
        ));
        
        questions.add(new Question(
            "Which planet is known as the Red Planet?",
            new String[]{"Venus", "Mars", "Jupiter", "Saturn"},
            1
        ));
        
        questions.add(new Question(
            "What is the largest ocean on Earth?",
            new String[]{"Atlantic", "Indian", "Arctic", "Pacific"},
            3
        ));
        
        questions.add(new Question(
            "Who wrote 'Romeo and Juliet'?",
            new String[]{"Charles Dickens", "William Shakespeare", "Jane Austen", "Mark Twain"},
            1
        ));
        
        questions.add(new Question(
            "What is the chemical symbol for gold?",
            new String[]{"Go", "Gd", "Au", "Ag"},
            2
        ));
        
        // Science questions
        questions.add(new Question(
            "What is the smallest unit of life?",
            new String[]{"Atom", "Cell", "Molecule", "Organ"},
            1
        ));
        
        questions.add(new Question(
            "Which gas do plants absorb from the atmosphere?",
            new String[]{"Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen"},
            1
        ));
        
        questions.add(new Question(
            "What is the speed of light?",
            new String[]{"300,000 km/s", "150,000 km/s", "450,000 km/s", "600,000 km/s"},
            0
        ));
        
        // Technology questions
        questions.add(new Question(
            "What does CPU stand for?",
            new String[]{"Central Processing Unit", "Computer Personal Unit", "Central Processor Unit", "Central Program Unit"},
            0
        ));
        
        questions.add(new Question(
            "Which programming language was created by James Gosling?",
            new String[]{"Python", "C++", "Java", "JavaScript"},
            2
        ));
    }

    public void startQuiz() {
        System.out.println("\n=== Quiz Started ===");
        score = 0;
        
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            System.out.println("\nQuestion " + (i + 1) + ":");
            System.out.println(question.getQuestionText());
            
            String[] options = question.getOptions();
            for (int j = 0; j < options.length; j++) {
                System.out.println((j + 1) + ". " + options[j]);
            }
            
            System.out.print("Your answer (1-4): ");
            int userAnswer = Integer.parseInt(scanner.nextLine()) - 1;
            
            if (userAnswer == question.getCorrectAnswer()) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! The correct answer was: " + (question.getCorrectAnswer() + 1));
            }
        }
        
        showResults();
    }

    private void showResults() {
        System.out.println("\n=== Quiz Results ===");
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Correct Answers: " + score);
        System.out.println("Score: " + score + "/" + questions.size());
        
        double percentage = (double) score / questions.size() * 100;
        System.out.printf("Percentage: %.1f%%\n", percentage);
        
        if (percentage >= 80) {
            System.out.println("🎉 Excellent! You're a quiz master!");
        } else if (percentage >= 60) {
            System.out.println("👍 Good job! Keep learning!");
        } else if (percentage >= 40) {
            System.out.println("😊 Not bad! Practice makes perfect!");
        } else {
            System.out.println("📚 Keep studying! You'll get better!");
        }
    }

    public void viewQuestions() {
        System.out.println("\n=== All Questions ===");
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + question.getQuestionText());
            String[] options = question.getOptions();
            for (int j = 0; j < options.length; j++) {
                System.out.println("   " + (j + 1) + ". " + options[j]);
            }
            System.out.println("   Correct: " + (question.getCorrectAnswer() + 1));
        }
    }

    public void addQuestion() {
        System.out.println("\n=== Add New Question ===");
        
        System.out.print("Enter the question: ");
        String questionText = scanner.nextLine();
        
        String[] options = new String[4];
        for (int i = 0; i < 4; i++) {
            System.out.print("Enter option " + (i + 1) + ": ");
            options[i] = scanner.nextLine();
        }
        
        System.out.print("Enter the correct option number (1-4): ");
        int correctAnswer = Integer.parseInt(scanner.nextLine()) - 1;
        
        questions.add(new Question(questionText, options, correctAnswer));
        System.out.println("Question added successfully!");
    }

    public void run() {
        System.out.println("=== Quiz App ===");
        
        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Start Quiz");
            System.out.println("2. View All Questions");
            System.out.println("3. Add New Question");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    startQuiz();
                    break;
                case 2:
                    viewQuestions();
                    break;
                case 3:
                    addQuestion();
                    break;
                case 4:
                    System.out.println("Thank you for using the Quiz App!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
