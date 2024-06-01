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
/**
 *  1. Izlazeci prozori za stanovnike koje registrovani korisnik vodi sa sobom na put.Ovo je potrebno dodati prilikom kliktanja na dugme
 *  Buy selected object.Takodje kada korisnik navede ko ide sa njim, tog saputnika je potrebno posebno insertovati u bazu stanovnika.Pokriti i slucaj za karte korisnika i
 *  njegovih saputnika.U bazi stanovnika cuvati idRegKorisnika, idObjekta, idPlanete, ime i prezime saputnika
 *  2. Dodati kupljene objekte i kupljene karte u cart.Ovde je potrebno vezati te tabele za id korisnika, kako bi se prikazale kupljene stvari specificno za tog
 *  korisnika koji je ulogovan.
 *  3. Dodati instance za ljude koji su preminuli(bestelesni). ------> ZAJEDNO
 *  4. Proci kroz specifikaciju i testirati ceo program.Pogledati jos jednom sve nedoumice koje smo imali.Proveriti da li je sve
 *  radjeno kroz sql upite.
 *
 * */