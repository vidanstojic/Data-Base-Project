package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.stage.Stage;
import project.view.MainView;
import project.view.RegistrationView;

public class RegisterControl implements EventHandler<ActionEvent> {
    private MainView mainView;

    public RegisterControl(MainView mainView) {
        this.mainView = mainView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Stage stage = new RegistrationView();
        stage.show();
        this.mainView.close();

    }
}
