import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] questions = {
            "What is the capital of Sri Lanka?",
            "Which language is used to create Android applications?",
            "What does CPU stand for?",
            "Which company developed Java?",
            "What is 10 + 20?",
            "Which one is a programming language?",
            "What does HTML stand for?",
            "Which symbol is used for comments in Java?",
            "Which data type is used to store whole numbers?",
            "What is the extension of a Java file?"
        };

        String[][] options = {
            {"A. Colombo", "B. Kandy", "C. Galle", "D. Jaffna"},
            {"A. Java", "B. HTML", "C. CSS", "D. SQL"},
            {"A. Central Processing Unit", "B. Computer Personal Unit",
             "C. Central Program Utility", "D. Control Processing Unit"},
            {"A. Microsoft", "B. Sun Microsystems", "C. Apple", "D. IBM"},
            {"A. 20", "B. 25", "C. 30", "D. 40"},
            {"A. HTML", "B. CSS", "C. Java", "D. SQL"},
            {"A. Hyper Text Markup Language", "B. High Text Machine Language",
             "C. Hyper Tool Markup Language", "D. Home Text Markup Language"},
            {"A. //", "B. ##", "C. **", "D. %%"},
            {"A. String", "B. int", "C. boolean", "D. char"},
            {"A. .java", "B. .class", "C. .txt", "D. .exe"}
        };

        char[] answers = {
            'A', 'A', 'A', 'B', 'C',
            'C', 'A', 'A', 'B', 'A'
        };

        int score = 0;

        System.out.println("================================");
        System.out.println("       ONLINE QUIZ SYSTEM");
        System.out.println("================================");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer: ");
            char answer = scanner.next().toUpperCase().charAt(0);

            if (answer == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong!");
            }
        }

        System.out.println("\n================================");
        System.out.println("         QUIZ COMPLETED");
        System.out.println("================================");
        System.out.println("Your Score: " + score + "/10");

        if (score >= 7) {
            System.out.println("Excellent!");
        } else if (score >= 5) {
            System.out.println("Good Job!");
        } else {
            System.out.println("Keep Practicing!");
        }

        System.out.println("================================");

        scanner.close();
    }
}