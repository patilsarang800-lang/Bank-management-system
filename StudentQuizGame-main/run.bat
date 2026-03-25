@echo off
echo Compiling...
javac -cp lib\mysql-connector-j.jar -d out src\Main.java src\Question.java src\Student.java src\QuizGame.java src\DatabaseManager.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Running...
java -cp out;lib\mysql-connector-j.jar Main
pause
 