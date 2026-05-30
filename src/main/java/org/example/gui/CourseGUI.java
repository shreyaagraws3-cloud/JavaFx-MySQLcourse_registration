package org.example.gui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.model.Course;
import org.example.dao.CourseDAO;

public class CourseGUI {

    public CourseGUI() {
        Stage stage = new Stage();
        stage.setTitle("Courses");

        TableView<Course> table = new TableView<>();

        TableColumn<Course, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Course, String> nameCol = new TableColumn<>("Course Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Course, Integer> creditsCol = new TableColumn<>("Credits");
        creditsCol.setCellValueFactory(new PropertyValueFactory<>("credits"));

        table.getColumns().addAll(idCol, nameCol, creditsCol);

        CourseDAO dao = new CourseDAO();
        table.getItems().addAll(dao.getAllCourses());

        VBox root = new VBox(table);
        root.setPadding(new Insets(10));

        stage.setScene(new Scene(root, 500, 400));
        stage.show();
    }
}
