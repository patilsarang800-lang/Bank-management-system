🎓 Student Java Quiz Game
A console-based Java quiz game where students answer Java programming questions and receive a grade report at the end. MySQL support is included for saving results and viewing a leaderboard.

🚀 How to Run
✅ Without MySQL (Quick Start)

Make sure Java JDK is installed

   java -version

Open CMD in the project folder
Compile:

   javac -d out src\Main.java src\Question.java src\Student.java src\QuizGame.java src\DatabaseManager.java

Run:

   java -cp out Main
Or simply double-click run.bat

🛢️ With MySQL (Optional)

Install MySQL and create the database:

   mysql -u root -p < setup.sql

Download mysql-connector-j.jar from mysql.com and place it in the lib/ folder
Update your credentials in DatabaseManager.java:

java   private static final String USER     = "root";
   private static final String PASSWORD = "your_password";

Compile with the JAR:

   javac -cp lib\mysql-connector-j.jar -d out src\*.java

Run:

   java -cp out;lib\mysql-connector-j.jar Main

🎮 How to Play

Enter your name when prompted
Answer 10 multiple choice Java questions (type 1, 2, 3, or 4)
Get instant feedback after each answer
See your Report Card with score, percentage, and grade at the end
Choose to play again or quit


📊 Grading System
PercentageGrade90% – 100%A75% – 89%B60% – 74%C40% – 59%DBelow 40%F

🛠️ Technologies Used

Java (JDK 8+)
MySQL (optional)
JDBC — MySQL Connector/J


📌 Requirements

Java JDK 8 or higher
Windows (for run.bat) — Mac/Linux users can compile manually
MySQL 8+ (only if using database features)


👨‍💻 Author - KRISHNA
Made with ❤️ as a beginner Java project.
