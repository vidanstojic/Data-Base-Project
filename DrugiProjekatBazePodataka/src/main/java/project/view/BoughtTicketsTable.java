package project.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import project.model.KupljeneKarte;

import java.time.LocalDate;
import java.util.List;

public class BoughtTicketsTable extends TableView<KupljeneKarte> {

    public BoughtTicketsTable(List<KupljeneKarte> values) {
        super(FXCollections.observableArrayList(values));

        TableColumn<KupljeneKarte, Integer> tcidBoughtTicket = new TableColumn<>("ID of ticket");
        TableColumn<KupljeneKarte, String> tcUsername = new TableColumn<>("Username");
        TableColumn<KupljeneKarte, Integer> tcBrojKupljenihKarata = new TableColumn<>("Number of tickets");
        TableColumn<KupljeneKarte, LocalDate> tcDatumPutovanja = new TableColumn<>("Date");


        tcidBoughtTicket.setCellValueFactory(new PropertyValueFactory<>("idPutovanja"));
        tcUsername.setCellValueFactory(new PropertyValueFactory<>("usernameKorisnikaTicket"));
        tcBrojKupljenihKarata.setCellValueFactory(new PropertyValueFactory<>("brojKupljenihKarata"));
        tcDatumPutovanja.setCellValueFactory(new PropertyValueFactory<>("datumPutovanja"));


        super.getColumns().add(tcidBoughtTicket);
        super.getColumns().add(tcUsername);
        super.getColumns().add(tcBrojKupljenihKarata);
        super.getColumns().add(tcDatumPutovanja);

    }
}
