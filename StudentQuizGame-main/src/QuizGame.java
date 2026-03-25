import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuizGame {

    private final List<Question> questions = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private final DatabaseManager db = new DatabaseManager();

    public QuizGame() {
        loadQuestions();
    }

    private void loadQuestions() {
        questions.add(new Question(
                "What does JVM stand for?",
                new String[] { "Java Virtual Machine", "Java Variable Method", "Java Version Manager",
                        "Just Virtual Memory" },
                0));
        questions.add(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[] { "implements", "extends", "inherits", "super" },
                1));
        questions.add(new Question(
                "What is the default value of an int variable in Java?",
                new String[] { "null", "1", "0", "-1" },
                2));
        questions.add(new Question(
                "Which of these is NOT a primitive type in Java?",
                new String[] { "int", "boolean", "String", "char" },
                2));
        questions.add(new Question(
                "What does OOP stand for?",
                new String[] { "Object Oriented Programming", "Open Operational Process", "Object Output Protocol",
                        "Optimal Object Processing" },
                0));
        questions.add(new Question(
                "Which method is the entry point of a Java program?",
                new String[] { "start()", "run()", "init()", "main()" },
                3));
        questions.add(new Question(
                "What is the size of an int in Java?",
                new String[] { "8 bits", "16 bits", "32 bits", "64 bits" },
                2));
        questions.add(new Question(
                "Which collection allows duplicate elements?",
                new String[] { "Set", "Map", "List", "HashSet" },
                2));
        questions.add(new Question(
                "What is the output of: System.out.println(10 % 3)?",
                new String[] { "3", "1", "0", "2" },
                1));
        questions.add(new Question(
                "Which access modifier makes a member accessible only within its class?",
                new String[] { "public", "protected", "default", "private" },
                3));
    }

    public void start() {
        printBanner();

        // Try DB connection (optional — game works without it)
        boolean dbOn = db.connect();
        if (dbOn)
            db.createTables();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty())
            name = "Student";

        Student student = new Student(name);

        System.out.println("\nHello, " + name + "! Get ready for " + questions.size() + " questions.");
        System.out.println("Type the option number (1-4) and press Enter.");
        System.out.println("Press Enter to start...");
        scanner.nextLine();

        int qNum = 1;
        for (Question q : questions) {
            q.display(qNum++);
            int answer = getValidAnswer();
            boolean correct = q.isCorrect(answer - 1);
            student.addResult(correct);

            if (correct) {
                System.out.println("  >> Correct!");
            } else {
                System.out.println("  >> Wrong! Correct answer: "
                        + (q.getCorrectIndex() + 1) + ") "
                        + q.getOptions()[q.getCorrectIndex()]);
            }
        }

        student.printReport();

        // Save to DB if connected
        if (dbOn) {
            db.saveResult(student);
            db.showLeaderboard();
            db.disconnect();
        }

        System.out.print("\nPlay again? (y/n): ");
        String again = scanner.nextLine().trim().toLowerCase();
        if (again.equals("y")) {
            start();
        } else {
            System.out.println("\nThanks for playing, " + student.getName() + "! Goodbye.");
        }
    }

    private int getValidAnswer() {
        while (true) {
            System.out.print("  Your answer (1-4): ");
            String input = scanner.nextLine().trim();
            try {
                int val = Integer.parseInt(input);
                if (val >= 1 && val <= 4)
                    return val;
                System.out.println("  Please enter a number between 1 and 4.");
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input. Please enter 1, 2, 3, or 4.");
            }
        }
    }

    private void printBanner() {
        System.out.println("==============================");
        System.out.println("    STUDENT JAVA QUIZ GAME   ");
        System.out.println("==============================");
    }
}