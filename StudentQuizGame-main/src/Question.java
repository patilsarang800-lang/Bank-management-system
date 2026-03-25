public class Question {
    private final String text;
    private final String[] options;
    private final int correctIndex; // 0-based

    public Question(String text, String[] options, int correctIndex) {
        this.text = text;
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public boolean isCorrect(int answerIndex) {
        return answerIndex == correctIndex;
    }

    public void display(int questionNumber) {
        System.out.println("\nQ" + questionNumber + ": " + text);
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ") " + options[i]);
        }
    }
}
