import java.sql.*;

public class DatabaseManager {

    private static final String URL = "jdbc:mysql://localhost:3306/quiz_db";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    private Connection connection;

    // ─── Connect ────────────────────────────────────────────────────────────
    public boolean connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("[DB] Connected to MySQL.");
            return true;
        } catch (ClassNotFoundException e) {
            System.out.println("[DB] MySQL Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("[DB] Connection failed: " + e.getMessage());
        }
        return false;
    }

    // ─── Disconnect ─────────────────────────────────────────────────────────
    public void disconnect() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("[DB] Connection closed.");
            }
        } catch (SQLException e) {
            System.out.println("[DB] Error closing connection: " + e.getMessage());
        }
    }

    // ─── Create Tables ──────────────────────────────────────────────────────
    public void createTables() {
        String studentsTable = """
                    CREATE TABLE IF NOT EXISTS students (
                        id         INT AUTO_INCREMENT PRIMARY KEY,
                        name       VARCHAR(100) NOT NULL,
                        score      INT NOT NULL,
                        total      INT NOT NULL,
                        grade      VARCHAR(2) NOT NULL,
                        percentage DOUBLE NOT NULL,
                        played_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    );
                """;

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(studentsTable);
            System.out.println("[DB] Tables ready.");
        } catch (SQLException e) {
            System.out.println("[DB] Error creating tables: " + e.getMessage());
        }
    }

    // ─── Save Result ─────────────────────────────────────────────────────────
    public void saveResult(Student student) {
        String sql = "INSERT INTO students (name, score, total, grade, percentage) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setInt(2, student.getScore());
            ps.setInt(3, student.getTotalQuestions());
            ps.setString(4, student.getGrade());
            ps.setDouble(5, student.getPercentage());
            ps.executeUpdate();
            System.out.println("[DB] Result saved.");
        } catch (SQLException e) {
            System.out.println("[DB] Error saving result: " + e.getMessage());
        }
    }

    // ─── Show Leaderboard ────────────────────────────────────────────────────
    public void showLeaderboard() {
        String sql = "SELECT name, score, total, grade, percentage, played_at " +
                "FROM students ORDER BY score DESC LIMIT 10";
        try (Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n==============================");
            System.out.println("        LEADERBOARD (Top 10)");
            System.out.println("==============================");
            System.out.printf("  %-15s %-7s %-7s %-5s%n", "Name", "Score", "%", "Grade");
            System.out.println("  ------------------------------");

            while (rs.next()) {
                System.out.printf("  %-15s %d/%-5d %-6.1f %s%n",
                        rs.getString("name"),
                        rs.getInt("score"),
                        rs.getInt("total"),
                        rs.getDouble("percentage"),
                        rs.getString("grade"));
            }
            System.out.println("==============================");

        } catch (SQLException e) {
            System.out.println("[DB] Error fetching leaderboard: " + e.getMessage());
        }
    }

    public boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}