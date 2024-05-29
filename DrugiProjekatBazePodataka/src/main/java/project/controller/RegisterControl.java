package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import project.view.WelcomeView;
import project.view.RegistrationView;

public class RegisterControl implements EventHandler<ActionEvent> {
    private WelcomeView mainView;

    public RegisterControl(WelcomeView mainView) {
        this.mainView = mainView;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Stage stage = new RegistrationView();
        stage.show();
        this.mainView.close();

    }
}
