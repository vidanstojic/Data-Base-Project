package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import project.view.WelcomeView;
import project.view.RegistrationView;

public class RegisterControl implements EventHandler<ActionEvent> {
    private WelcomeView welcomeView;

    public RegisterControl(WelcomeView welcomeView) {
        this.welcomeView = welcomeView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        this.welcomeView.close();
        Stage stage = new RegistrationView();
        stage.show();

    }
}
