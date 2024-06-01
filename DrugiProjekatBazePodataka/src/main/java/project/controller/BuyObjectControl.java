package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import project.model.base.Server;
import project.model.utility.JDBCUtils;

import java.util.Optional;

public class BuyObjectControl  implements EventHandler<ActionEvent> {
    private int idObject;

    public BuyObjectControl(int idObject) {
        this.idObject = idObject;
    }


    @Override
    public void handle(ActionEvent actionEvent) {
        JDBCUtils.insertBoughtObjects(idObject, Server.SERVER.getTempUsername());
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation Dialog");
        alert.setHeaderText("Please confirm");
        alert.setContentText("Do you want to proceed?");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            System.out.println("User chose OK");
            // Ovde možete dodati kod za obradu odabira "Da"
        } else {
            System.out.println("User chose Cancel or closed the dialog");
            // Ovde možete dodati kod za obradu odabira "Ne" ili zatvaranja dijaloga
        }
    }
}
