package isep.lab2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestJDBC {

    private static final String URL = "jdbc:mysql://localhost:3306/isimm_lab2";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Change this if your MySQL account has a password.

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
                System.out.println("Connected to the database.\n");

                // Display all students.
                System.out.println("All students:");
                displayStudents(connection);

                // Display students from section GL.
                System.out.println("\nStudents in section GL:");
                String selectBySection = "SELECT * FROM students WHERE section = ?";
                try (PreparedStatement statement = connection.prepareStatement(selectBySection)) {
                    statement.setString(1, "GL");
                    try (ResultSet result = statement.executeQuery()) {
                        displayResult(result);
                    }
                }

                // Insert a student.
                String insert = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";
                int studentId;
                try (PreparedStatement statement = connection.prepareStatement(
                        insert, Statement.RETURN_GENERATED_KEYS)) {
                    statement.setString(1, "Nour");
                    statement.setString(2, "GL");
                    statement.setDouble(3, 13.5);
                    System.out.println("\nINSERT: " + statement.executeUpdate() + " row(s) affected.");

                    try (ResultSet keys = statement.getGeneratedKeys()) {
                        keys.next();
                        studentId = keys.getInt(1);
                    }
                }

                // Update the student's grade.
                String update = "UPDATE students SET grade = ? WHERE id = ?";
                try (PreparedStatement statement = connection.prepareStatement(update)) {
                    statement.setDouble(1, 16.0);
                    statement.setInt(2, studentId);
                    System.out.println("UPDATE: " + statement.executeUpdate() + " row(s) affected.");
                }

                // Delete the student added above.
                String delete = "DELETE FROM students WHERE id = ?";
                try (PreparedStatement statement = connection.prepareStatement(delete)) {
                    statement.setInt(1, studentId);
                    System.out.println("DELETE: " + statement.executeUpdate() + " row(s) affected.");
                }

                // Display the table after the operations.
                System.out.println("\nFinal list of students:");
                displayStudents(connection);
            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC driver was not found.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    private static void displayStudents(Connection connection) throws SQLException {
        String query = "SELECT * FROM students";
        try (Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(query)) {
            displayResult(result);
        }
    }

    private static void displayResult(ResultSet result) throws SQLException {
        while (result.next()) {
            System.out.println(result.getInt("id") + " | "
                    + result.getString("name") + " | "
                    + result.getString("section") + " | "
                    + result.getDouble("grade"));
        }
    }
}
