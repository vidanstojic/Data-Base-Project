package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import project.view.ObjectsView;

public class OKControl implements EventHandler<ActionEvent> {

    private String imePlanete;
    public OKControl(String imePlanete){
        this.imePlanete = imePlanete;
    }



    @Override
    public void handle(ActionEvent actionEvent) {
        Stage stage = new ObjectsView(imePlanete);
        stage.show();
    }
}
