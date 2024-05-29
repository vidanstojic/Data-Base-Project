package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import project.Main;
import project.view.LoginView;
import project.view.MainView;

public class LoginControl implements EventHandler<ActionEvent> {

    private MainView mainView;


    public LoginControl(MainView mainView) {
        this.mainView = mainView;
    }


    @Override
    public void handle(ActionEvent actionEvent) {
        Stage stage = new LoginView();
        stage.show();
        this.mainView.close();
    }
}
