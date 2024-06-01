package project.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import project.model.KupljeniObjekti;


import java.util.List;

public class BoughtObjectsTable extends TableView<KupljeniObjekti> {

    public BoughtObjectsTable(List<KupljeniObjekti> values) {

        super(FXCollections.observableArrayList(values));

        TableColumn<KupljeniObjekti, Integer> tcidBoughtObject = new TableColumn<>("ID of object");
        TableColumn<KupljeniObjekti, String> tcUsername = new TableColumn<>("Username");


        tcidBoughtObject.setCellValueFactory(new PropertyValueFactory<>("idKupljenogObjekta"));
        tcUsername.setCellValueFactory(new PropertyValueFactory<>("usernameKorisnika"));


        super.getColumns().add(tcidBoughtObject);
        super.getColumns().add(tcUsername);
    }
}
