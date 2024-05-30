package project.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import project.model.Planeta;

import java.time.LocalDate;
import java.util.List;

public class PlanetsTable extends TableView<Planeta> {

    public PlanetsTable(List<Planeta> values){
        super(FXCollections.observableArrayList(values));

//        TableColumn<Planeta, Integer> tcPersonId = new TableColumn<>("ID");
//        TableColumn<Planeta, String> tcFirstName = new TableColumn<>("First Name");
//        TableColumn<Planeta, String> tcLastName = new TableColumn<>("Last Name");
//        TableColumn<Planeta, LocalDate> tcDOB = new TableColumn<>("Date of Birth");
//
//        tcPersonId.setCellValueFactory(new PropertyValueFactory<>("personId"));
//        tcFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
//        tcLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
//        tcDOB.setCellValueFactory(new PropertyValueFactory<>("dateOfBirth"));
//
//        super.getColumns().add(tcPersonId);
//        super.getColumns().add(tcFirstName);
//        super.getColumns().add(tcLastName);
//        super.getColumns().add(tcDOB);

    }
}
