package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import project.model.base.Server;
import project.model.utility.JDBCUtils;

public class BuyTicketControl  implements EventHandler<ActionEvent> {

    private int idTicket;

    public BuyTicketControl(int idTicket) {
        this.idTicket = idTicket;
    }


    @Override
    public void handle(ActionEvent actionEvent) {
        JDBCUtils.insertBoughtTickets(idTicket, Server.SERVER.getTempUsername());
    }
}
