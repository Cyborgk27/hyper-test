package com.mycompany.test;

import com.mycompany.test.view.PersonTableView;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 *
 * @author slend
 */
public class Main extends Application {
    
     @Override
    public void start(Stage stage) {
        new PersonTableView().show(stage);
    }

    public static void main(String[] args) {
        launch();
    }
}
