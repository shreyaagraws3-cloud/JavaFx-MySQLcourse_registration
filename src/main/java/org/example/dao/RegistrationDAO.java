package org.example.dao;

import org.example.model.DatabaseConnection;
import org.example.model.Registration;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDAO {

    // Register a student to a course
    public String registerStudent(int studentId, int courseId) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            // Check student load
            PreparedStatement checkStudent = conn.prepareStatement(
                    "SELECT COUNT(*) FROM registrations WHERE student_id = ?");
            checkStudent.setInt(1, studentId);
            ResultSet rs1 = checkStudent.executeQuery();
            rs1.next();

            if (rs1.getInt(1) >= 4) {
                conn.close();
                return "Student already has 4 courses.";
            }

            // Check course capacity
            PreparedStatement checkCourse = conn.prepareStatement(
                    "SELECT COUNT(*) FROM registrations WHERE course_id = ?");
            checkCourse.setInt(1, courseId);
            ResultSet rs2 = checkCourse.executeQuery();
            rs2.next();

            if (rs2.getInt(1) >= 3) {
                conn.close();
                return "Course is full (max 3 students).";
            }

            // Check duplicate
            PreparedStatement checkDup = conn.prepareStatement(
                    "SELECT * FROM registrations WHERE student_id = ? AND course_id = ?");
            checkDup.setInt(1, studentId);
            checkDup.setInt(2, courseId);
            ResultSet rs3 = checkDup.executeQuery();

            if (rs3.next()) {
                conn.close();
                return "Student already registered for this course.";
            }

            // Insert registration
            PreparedStatement insert = conn.prepareStatement(
                    "INSERT INTO registrations (student_id, course_id) VALUES (?, ?)");
            insert.setInt(1, studentId);
            insert.setInt(2, courseId);
            insert.executeUpdate();

            conn.close();
            return "Registration successful.";

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // Load all registrations
    public List<Registration> getAllRegistrations() {
        List<Registration> list = new ArrayList<>();

        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM registrations");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int regId = rs.getInt("registration_id");
                int studentId = rs.getInt("student_id");
                int courseId = rs.getInt("course_id");

                list.add(new Registration(regId, studentId, courseId));
            }

            conn.close();
        } catch (Exception e) {
            System.out.println("Error loading registrations: " + e.getMessage());
        }

        return list;
    }

    // Drop a course
    public String dropCourse(int studentId, int courseId) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            PreparedStatement stmt = conn.prepareStatement(
                    "DELETE FROM registrations WHERE student_id = ? AND course_id = ?");
            stmt.setInt(1, studentId);
            stmt.setInt(2, courseId);

            int rows = stmt.executeUpdate();
            conn.close();

            if (rows > 0) {
                return "Course dropped successfully.";
            } else {
                return "Student was not registered in this course.";
            }

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
