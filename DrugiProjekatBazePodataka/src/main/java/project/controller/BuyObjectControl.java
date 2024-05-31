package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import project.model.base.Server;
import project.model.utility.JDBCUtils;

public class BuyObjectControl  implements EventHandler<ActionEvent> {
    private int idObject;

    public BuyObjectControl(int idObject) {
        this.idObject = idObject;
    }


    @Override
    public void handle(ActionEvent actionEvent) {
        JDBCUtils.insertBoughtObjects(idObject, Server.SERVER.getTempUsername());
    }
}
