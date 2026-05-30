package org.example.gui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import org.example.dao.CourseDAO;
import org.example.dao.RegistrationDAO;
import org.example.model.Course;
import org.example.model.Registration;

import java.util.List;

public class TimetableGUI {

    public TimetableGUI() {

        // Create a new window
        Stage stage = new Stage();
        stage.setTitle("Student Timetable");

        // Input field for student ID
        TextField idField = new TextField();
        idField.setPromptText("Enter Student ID");

        // Button to load timetable
        Button loadBtn = new Button("Load Timetable");

        // Output area
        TextArea output = new TextArea();
        output.setEditable(false);
        output.setPrefHeight(300);

        // Layout container
        VBox root = new VBox(10, idField, loadBtn, output);
        root.setPadding(new Insets(15));

        // DAO objects
        RegistrationDAO regDAO = new RegistrationDAO();
        CourseDAO courseDAO = new CourseDAO();

        // Button action
        loadBtn.setOnAction(e -> {
            try {
                int studentId = Integer.parseInt(idField.getText());

                // Load all registrations
                List<Registration> regs = regDAO.getAllRegistrations();

                output.clear();
                output.appendText("Timetable:\n\n");

                boolean found = false;

                // Loop through all registrations
                for (Registration r : regs) {
                    if (r.getStudentId() == studentId) {

                        // Load course details
                        Course c = courseDAO.getCourseById(r.getCourseId());

                        if (c != null) {
                            output.appendText(
                                    c.getCourseName() + " (Instructor: " + c.getInstructor() + ")\n"
                            );
                            found = true;
                        }
                    }
                }

                if (!found) {
                    output.appendText("No courses registered.");
                }

            } catch (Exception ex) {
                output.setText("Invalid Student ID.");
            }
        });

        // Show window
        stage.setScene(new Scene(root, 400, 400));
        stage.show();
    }
}
