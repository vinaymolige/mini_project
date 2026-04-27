package com.miniproject.sms.dao;

import com.miniproject.sms.config.DatabaseConfig;
import com.miniproject.sms.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDao {
    private final String url;
    private final String user;
    private final String password;

    public StudentDao() {
        this(DatabaseConfig.URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD);
    }

    public StudentDao(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
        initializeSchema();
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public void initializeSchema() {
        String createTableSql = """
                CREATE TABLE IF NOT EXISTS students (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(100) NOT NULL,
                    age INT NOT NULL,
                    course VARCHAR(100) NOT NULL
                )
                """;

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(createTableSql);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize students table", e);
        }
    }

    public void insertSampleDataIfEmpty() {
        String countSql = "SELECT COUNT(*) FROM students";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(countSql);
             ResultSet rs = preparedStatement.executeQuery()) {
            if (rs.next() && rs.getInt(1) == 0) {
                addStudent(new Student("Aarav", 20, "Computer Science"));
                addStudent(new Student("Diya", 19, "Electronics"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert sample data", e);
        }
    }

    public void addStudent(Student student) {
        String sql = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, student.getName());
            preparedStatement.setInt(2, student.getAge());
            preparedStatement.setString(3, student.getCourse());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add student", e);
        }
    }

    public List<Student> getAllStudents() {
        String sql = "SELECT id, name, age, course FROM students ORDER BY id";
        List<Student> students = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery()) {
            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch students", e);
        }
        return students;
    }

    public Optional<Student> getStudentById(int id) {
        String sql = "SELECT id, name, age, course FROM students WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("course")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch student by id", e);
        }
        return Optional.empty();
    }

    public void updateStudent(Student student) {
        String sql = "UPDATE students SET name = ?, age = ?, course = ? WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, student.getName());
            preparedStatement.setInt(2, student.getAge());
            preparedStatement.setString(3, student.getCourse());
            preparedStatement.setInt(4, student.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update student", e);
        }
    }

    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete student", e);
        }
    }
}

