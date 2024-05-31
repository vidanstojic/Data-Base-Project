package project.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import project.controller.MissionControl;
import project.model.Planeta;
import project.model.StambeniObjekat;

import java.util.List;

public class ObjectsTable extends TableView<StambeniObjekat> {

    public ObjectsTable(List<StambeniObjekat> values) {

        super(FXCollections.observableArrayList(values));

        TableColumn<StambeniObjekat, Integer> idObject = new TableColumn<>("ID objekta");
        TableColumn<StambeniObjekat, String> tcAdress = new TableColumn<>("Adress");
        TableColumn<StambeniObjekat, String> tcPlanetName = new TableColumn<>("Planet name");

        idObject.setCellValueFactory(new PropertyValueFactory<>("idObjekta"));
        tcAdress.setCellValueFactory(new PropertyValueFactory<>("adresaObjekta"));
        tcPlanetName.setCellValueFactory(new PropertyValueFactory<>("imePlaneteLokacijeObjekta"));
      //  this.setOnMouseClicked(new MissionControl(this));

        super.getColumns().add(idObject);
        super.getColumns().add(tcAdress);
        super.getColumns().add(tcPlanetName);
        }
    }
