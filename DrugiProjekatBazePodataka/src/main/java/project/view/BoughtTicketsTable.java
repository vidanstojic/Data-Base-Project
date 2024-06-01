package project.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import project.model.KupljeneKarte;

import java.util.List;

public class BoughtTicketsTable extends TableView<KupljeneKarte> {

    public BoughtTicketsTable(List<KupljeneKarte> values) {
        super(FXCollections.observableArrayList(values));

        TableColumn<KupljeneKarte, Integer> tcidBoughtTicket = new TableColumn<>("ID of ticket");
        TableColumn<KupljeneKarte, String> tcUsername = new TableColumn<>("Username");
        TableColumn<KupljeneKarte, Integer> tcBrojKupljenihKarata = new TableColumn<>("Number of tickets");


        tcidBoughtTicket.setCellValueFactory(new PropertyValueFactory<>("idKupljenogObjekta"));
        tcUsername.setCellValueFactory(new PropertyValueFactory<>("usernameKorisnika"));
        tcBrojKupljenihKarata.setCellValueFactory(new PropertyValueFactory<>("brojKupljenihKarata"));


        super.getColumns().add(tcidBoughtTicket);
        super.getColumns().add(tcUsername);
        super.getColumns().add(tcBrojKupljenihKarata);

    }
}
