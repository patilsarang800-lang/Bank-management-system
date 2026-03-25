public class Student {
    private final String name;
    private int score;
    private int totalQuestions;

    public Student(String name) {
        this.name = name;
        this.score = 0;
        this.totalQuestions = 0;
    }

    public void addResult(boolean correct) {
        totalQuestions++;
        if (correct)
            score++;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public double getPercentage() {
        if (totalQuestions == 0)
            return 0;
        return (score * 100.0) / totalQuestions;
    }

    public String getGrade() {
        double pct = getPercentage();
        if (pct >= 90)
            return "A";
        if (pct >= 75)
            return "B";
        if (pct >= 60)
            return "C";
        if (pct >= 40)
            return "D";
        return "F";
    }

    public void printReport() {
        System.out.println("\n==============================");
        System.out.println("        REPORT CARD");
        System.out.println("==============================");
        System.out.printf("  Student : %s%n", name);
        System.out.printf("  Score   : %d / %d%n", score, totalQuestions);
        System.out.printf("  Grade   : %s (%.1f%%)%n", getGrade(), getPercentage());
        System.out.println("  Status  : " + (getPercentage() >= 40 ? "PASSED" : "FAILED"));
        System.out.println("==============================");
    }
}