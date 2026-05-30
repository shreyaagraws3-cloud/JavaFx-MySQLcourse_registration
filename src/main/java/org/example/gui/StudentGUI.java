package org.example.gui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.model.Student;
import org.example.dao.StudentDAO;

public class StudentGUI {

    public StudentGUI() {
        Stage stage = new Stage();
        stage.setTitle("Students");

        TextField searchField = new TextField();
        searchField.setPromptText("Enter Student ID");

        Button searchBtn = new Button("Search");

        TableView<Student> table = new TableView<>();

        TableColumn<Student, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Student, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Student, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        table.getColumns().addAll(idCol, nameCol, emailCol);

        StudentDAO dao = new StudentDAO();
        table.getItems().addAll(dao.getAllStudents());

        searchBtn.setOnAction(e -> {
            try {
                int id = Integer.parseInt(searchField.getText());
                Student s = dao.getStudentById(id);

                table.getItems().clear();

                if (s != null) {
                    table.getItems().add(s);
                } else {
                    Alert alert = new Alert(Alert.AlertType.WARNING, "Student not found");
                    alert.show();
                }

            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid ID");
                alert.show();
            }
        });

        VBox root = new VBox(10, searchField, searchBtn, table);
        root.setPadding(new Insets(10));

        stage.setScene(new Scene(root, 500, 450));
        stage.show();
    }
}
