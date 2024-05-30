package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import project.view.LoginView;
import project.view.WelcomeView;

public class LoginControl implements EventHandler<ActionEvent> {

    private WelcomeView welcomeView;


    public LoginControl(WelcomeView welcomeView) {
        this.welcomeView = welcomeView;
    }


    @Override
    public void handle(ActionEvent actionEvent) {
        Stage stage = new LoginView();
        stage.show();
        this.welcomeView.close();
    }
}
