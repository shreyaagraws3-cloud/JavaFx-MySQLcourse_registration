package org.example;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.gui.MainGUI;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        new MainGUI(); // opens main menu window
    }

    public static void main(String[] args) {
        launch();
    }
}
