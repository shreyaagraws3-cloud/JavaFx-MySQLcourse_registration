package org.example.gui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import org.example.dao.StudentDAO;
import org.example.dao.CourseDAO;
import org.example.dao.RegistrationDAO;
import org.example.model.Student;
import org.example.model.Course;
import org.example.model.Registration;

import java.util.List;

public class MainGUI {

    public MainGUI() {

        // Create the window
        Stage stage = new Stage();
        stage.setTitle("University Registration System");

        // Student ID input
        Label idLabel = new Label("Student ID:");
        TextField idField = new TextField();
        idField.setPromptText("Enter student ID");

        HBox idBox = new HBox(10, idLabel, idField);

        // Buttons
        Button searchBtn = new Button("Search Student");
        Button registerBtn = new Button("Register Course");
        Button dropBtn = new Button("Drop Course");
        Button timetableBtn = new Button("Show Timetable");

        HBox buttonBox = new HBox(10, searchBtn, registerBtn, dropBtn, timetableBtn);

        // Output area
        TextArea output = new TextArea();
        output.setEditable(false);
        output.setPrefHeight(300);

        VBox root = new VBox(15, idBox, buttonBox, output);
        root.setPadding(new Insets(15));

        // DAO objects
        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        RegistrationDAO regDAO = new RegistrationDAO();

        // -------------------------------
        // SEARCH STUDENT
        // -------------------------------
        searchBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                Student s = studentDAO.getStudentById(id);

                output.clear();

                if (s != null) {
                    output.appendText("Student Found:\n");
                    output.appendText("ID: " + s.getId() + "\n");
                    output.appendText("Name: " + s.getName() + "\n");
                    output.appendText("Email: " + s.getEmail() + "\n");
                } else {
                    output.appendText("Student not found.\n");
                }

            } catch (Exception ex) {
                output.setText("Invalid ID.");
            }
        });

        // -------------------------------
        // REGISTER COURSE
        // -------------------------------
        registerBtn.setOnAction(e -> {
            try {
                int studentId = Integer.parseInt(idField.getText());

                TextInputDialog dialog = new TextInputDialog();
                dialog.setHeaderText("Enter Course ID to Register:");
                dialog.showAndWait();

                int courseId = Integer.parseInt(dialog.getResult());

                String result = regDAO.registerStudent(studentId, courseId);
                output.setText(result);

            } catch (Exception ex) {
                output.setText("Invalid input.");
            }
        });

        // -------------------------------
        // DROP COURSE
        // -------------------------------
        dropBtn.setOnAction(e -> {
            try {
                int studentId = Integer.parseInt(idField.getText());

                TextInputDialog dialog = new TextInputDialog();
                dialog.setHeaderText("Enter Course ID to Drop:");
                dialog.showAndWait();

                int courseId = Integer.parseInt(dialog.getResult());

                String result = regDAO.dropCourse(studentId, courseId);
                output.setText(result);

            } catch (Exception ex) {
                output.setText("Invalid input.");
            }
        });

        // -------------------------------
        // SHOW TIMETABLE  (THIS IS THE PART YOU ASKED ABOUT)
        // -------------------------------
        timetableBtn.setOnAction(e -> {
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

                        // Load the course details
                        Course c = courseDAO.getCourseById(r.getCourseId());

                        if (c != null) {
                            output.appendText(c.getCourseName() + " - " + c.getInstructor() + "\n");

                            found = true;
                        }
                    }
                }

                if (!found) {
                    output.appendText("No courses registered.");
                }

            } catch (Exception ex) {
                output.setText("Invalid ID.");
            }
        });

        // Show the window
        stage.setScene(new Scene(root, 600, 450));
        stage.show();
    }
}
