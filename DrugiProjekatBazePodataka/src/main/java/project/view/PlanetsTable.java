package project.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import project.controller.MissionControl;
import project.model.Planeta;

import java.time.LocalDate;
import java.util.List;

public class PlanetsTable extends TableView<Planeta> {

    public PlanetsTable(List<Planeta> values){
        super(FXCollections.observableArrayList(values));

        TableColumn<Planeta, Integer> idPlanet = new TableColumn<>("ID planete");
        TableColumn<Planeta, String> tcFirstName = new TableColumn<>("Name of planet");

        idPlanet.setCellValueFactory(new PropertyValueFactory<>("idPlanete"));
        tcFirstName.setCellValueFactory(new PropertyValueFactory<>("imePlanete"));
        this.setOnMouseClicked(new MissionControl(this));

        super.getColumns().add(idPlanet);
        super.getColumns().add(tcFirstName);

    }
}
