package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.WindowEvent;
import project.model.base.Server;
import project.model.utility.JDBCUtils;
import project.view.CompanionsView;

import java.util.Optional;

public class BuyObjectControl  implements EventHandler<ActionEvent> {
    private int idObject;
    private String planetName;
    public BuyObjectControl(int idObject, String planetName) {
        this.idObject = idObject;
        this.planetName = planetName;
    }


    @Override
    public void handle(ActionEvent actionEvent) {
        JDBCUtils.insertBoughtObjects(idObject, Server.SERVER.getTempUsername());
        popUp();
    }
    private void popUp(){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Will anyone else live with you?");
        alert.setHeaderText("Select OK for companion questionnaire.");
        alert.setContentText("Do you want to proceed?");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            System.out.println("User chose OK");
            CompanionsView companionsView = new CompanionsView(planetName, Server.SERVER.getTempUsername(),idObject);
            companionsView.show();
            companionsView.setOnHidden((WindowEvent event) -> {
                if (!companionsView.isShowing()) {
                    popUp();
                }
            });
        }
//        else {
//            System.out.println("User chose Cancel or closed the dialog");
//        }
    }
}
