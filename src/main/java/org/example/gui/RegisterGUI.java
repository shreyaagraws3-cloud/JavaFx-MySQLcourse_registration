package org.example.gui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.model.Registration;
import org.example.dao.RegistrationDAO;

public class RegisterGUI {

    public RegisterGUI() {
        Stage stage = new Stage();
        stage.setTitle("Registrations");

        TableView<Registration> table = new TableView<>();

        TableColumn<Registration, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Registration, Integer> studentCol = new TableColumn<>("Student ID");
        studentCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));

        TableColumn<Registration, Integer> courseCol = new TableColumn<>("Course ID");
        courseCol.setCellValueFactory(new PropertyValueFactory<>("courseId"));

        table.getColumns().addAll(idCol, studentCol, courseCol);

        RegistrationDAO dao = new RegistrationDAO();
        table.getItems().addAll(dao.getAllRegistrations());

        VBox root = new VBox(table);
        root.setPadding(new Insets(10));

        stage.setScene(new Scene(root, 500, 400));
        stage.show();
    }
}
