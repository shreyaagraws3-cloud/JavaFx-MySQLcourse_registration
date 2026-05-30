package org.example.dao;

import org.example.model.Course;
import org.example.model.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    // Load all courses from the database
    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();

        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM courses");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("course_id");
                String name = rs.getString("course_name");
                String instructor = rs.getString("instructor");

                list.add(new Course(id, name, instructor));
            }

            conn.close();
        } catch (Exception e) {
            System.out.println("Error loading courses: " + e.getMessage());
        }

        return list;
    }

    // Find a course by ID
    public Course getCourseById(int id) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT * FROM courses WHERE course_id = ?");
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int courseId = rs.getInt("course_id");
                String name = rs.getString("course_name");
                String instructor = rs.getString("instructor");

                conn.close();
                return new Course(courseId, name, instructor);
            }

            conn.close();
        } catch (Exception e) {
            System.out.println("Error finding course: " + e.getMessage());
        }

        return null;
    }
}
