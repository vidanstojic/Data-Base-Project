package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import project.model.utility.JDBCUtils;
import project.view.CartView;

public class CartControl implements EventHandler<ActionEvent> {


    @Override
    public void handle(ActionEvent actionEvent) {
        CartView stage = new CartView();
        stage.refreshTable();
        stage.show();

    }
}
