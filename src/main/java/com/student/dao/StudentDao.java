package com.student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.student.bean.Admin;
import com.student.bean.Student;

/**
 * StudentDao.java
 * This DAO class provides CRUD database operations for the table students
 * in the database.
 */
public class StudentDao {
    private String jdbcURL = "jdbc:mysql://localhost:3306/studentmanagementsystem?useSSL=false";
    private String jdbcUsername = "root";
    private String jdbcPassword = ""; // Please change this to your MySQL root password

    private static final String INSERT_STUDENT_SQL = "INSERT INTO students (roll_no, name, course, email, contact) VALUES (?, ?, ?, ?, ?);";
    private static final String SELECT_STUDENT_BY_ID = "SELECT id, roll_no, name, course, email, contact FROM students WHERE id = ?";
    private static final String SELECT_ALL_STUDENTS = "SELECT * FROM students;";
    private static final String DELETE_STUDENT_SQL = "DELETE FROM students WHERE id = ?;";
    private static final String UPDATE_STUDENT_SQL = "UPDATE students SET roll_no = ?, name = ?, course = ?, email = ?, contact = ? WHERE id = ?;";
    private static final String SEARCH_STUDENTS_SQL = "SELECT * FROM students WHERE name LIKE ? OR course LIKE ? OR roll_no LIKE ?;";
    private static final String VALIDATE_ADMIN_SQL = "SELECT * FROM admin WHERE username = ? AND password = ?;";

    public StudentDao() {}

    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    // Validate Admin Login
    public boolean validateAdmin(Admin admin) {
        boolean status = false;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(VALIDATE_ADMIN_SQL)) {
            preparedStatement.setString(1, admin.getUsername());
            preparedStatement.setString(2, admin.getPassword());
            ResultSet rs = preparedStatement.executeQuery();
            status = rs.next();
        } catch (SQLException e) {
            printSQLException(e);
        }
        return status;
    }

    // Insert Student
    public void insertStudent(Student student) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_STUDENT_SQL)) {
            preparedStatement.setString(1, student.getRollNo());
            preparedStatement.setString(2, student.getName());
            preparedStatement.setString(3, student.getCourse());
            preparedStatement.setString(4, student.getEmail());
            preparedStatement.setString(5, student.getContact());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            printSQLException(e);
        }
    }

    // Select Student by ID
    public Student selectStudent(int id) {
        Student student = null;
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_STUDENT_BY_ID)) {
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                String rollNo = rs.getString("roll_no");
                String name = rs.getString("name");
                String course = rs.getString("course");
                String email = rs.getString("email");
                String contact = rs.getString("contact");
                student = new Student(id, rollNo, name, course, email, contact);
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return student;
    }

    // Select All Students
    public List<Student> selectAllStudents() {
        List<Student> students = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_STUDENTS)) {
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String rollNo = rs.getString("roll_no");
                String name = rs.getString("name");
                String course = rs.getString("course");
                String email = rs.getString("email");
                String contact = rs.getString("contact");
                students.add(new Student(id, rollNo, name, course, email, contact));
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return students;
    }
    
    // Search Students
    public List<Student> searchStudents(String searchQuery) {
        List<Student> students = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SEARCH_STUDENTS_SQL)) {
            String queryParam = "%" + searchQuery + "%";
            preparedStatement.setString(1, queryParam);
            preparedStatement.setString(2, queryParam);
            preparedStatement.setString(3, queryParam);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String rollNo = rs.getString("roll_no");
                String name = rs.getString("name");
                String course = rs.getString("course");
                String email = rs.getString("email");
                String contact = rs.getString("contact");
                students.add(new Student(id, rollNo, name, course, email, contact));
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        return students;
    }


    // Update Student
    public boolean updateStudent(Student student) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_STUDENT_SQL)) {
            statement.setString(1, student.getRollNo());
            statement.setString(2, student.getName());
            statement.setString(3, student.getCourse());
            statement.setString(4, student.getEmail());
            statement.setString(5, student.getContact());
            statement.setInt(6, student.getId());

            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }

    // Delete Student
    public boolean deleteStudent(int id) throws SQLException {
        boolean rowDeleted;
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_STUDENT_SQL)) {
            statement.setInt(1, id);
            rowDeleted = statement.executeUpdate() > 0;
        }
        return rowDeleted;
    }

    private void printSQLException(SQLException ex) {
        for (Throwable e : ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());
                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
}
