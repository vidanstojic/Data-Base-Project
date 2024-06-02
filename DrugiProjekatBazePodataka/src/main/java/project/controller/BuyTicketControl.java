package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import project.model.base.Server;
import project.model.utility.JDBCUtils;
import project.view.ObjectsView;

import java.time.LocalDate;
import java.util.Optional;

public class BuyTicketControl implements EventHandler<ActionEvent> {

    private int idTicket;
    private int idObject;

    public BuyTicketControl(int idTicket, int idObject) {
        this.idTicket = idTicket;
        this.idObject = idObject;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        // Prikaži dijalog za unos datuma
        DatePicker datePicker = new DatePicker();
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Select Travel Date");
        dialog.setHeaderText("Please select the date for your travel:");

        DialogPane dialogPane = dialog.getDialogPane();
        dialogPane.getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        VBox vBox = new VBox(new Label("Travel Date:"), datePicker);
        dialogPane.setContent(vBox);

        // Prikazivanje dijaloga i čekanje na unos korisnika
        Optional<ButtonType> result = dialog.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            LocalDate date = datePicker.getValue();
            if (date != null) {
                String selected = ObjectsView.strStatic;
                JDBCUtils.insertBoughtTickets(idTicket, idObject, Server.SERVER.getTempUsername(), selected, date);
            } else {
                // Prikazivanje greške ako datum nije izabran
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Date Error");
                alert.setHeaderText("No Date Selected");
                alert.setContentText("Please select a date for your travel.");
                alert.showAndWait();
            }
        }
    }
}
