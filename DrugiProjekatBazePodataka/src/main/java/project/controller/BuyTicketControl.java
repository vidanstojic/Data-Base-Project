package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import project.model.base.Server;
import project.model.utility.JDBCUtils;

public class BuyTicketControl  implements EventHandler<ActionEvent> {

    private int idTicket;
    private int idObject;

    public BuyTicketControl(int idTicket, int idObject) {
        this.idTicket = idTicket;
        this.idObject = idObject;
    }


    @Override
    public void handle(ActionEvent actionEvent) {
        JDBCUtils.insertBoughtTickets(idTicket, idObject, Server.SERVER.getTempUsername());
    }
}
