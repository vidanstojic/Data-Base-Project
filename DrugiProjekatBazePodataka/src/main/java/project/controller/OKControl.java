package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import project.view.ObjectsView;

public class OKControl implements EventHandler<ActionEvent> {

    public OKControl(){

    }



    @Override
    public void handle(ActionEvent actionEvent) {
        Stage stage = new ObjectsView();
        stage.show();
    }
}
