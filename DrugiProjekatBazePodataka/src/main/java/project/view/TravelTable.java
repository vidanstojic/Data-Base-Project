package project.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import project.model.Putovanje;
import project.model.StambeniObjekat;

import java.sql.Time;
import java.util.List;

public class TravelTable  extends TableView<Putovanje> {

    public TravelTable(List<Putovanje> values) {

        super(FXCollections.observableArrayList(values));

        TableColumn<Putovanje, Integer> tcIdPutovanja = new TableColumn<>("ID trip");
        TableColumn<Putovanje, Time> tcTimeDp = new TableColumn<>("Department time");
        TableColumn<Putovanje, Time> tcTimeLd = new TableColumn<>("Lendning time");
        TableColumn<Putovanje, String> tcVehicle = new TableColumn<>("Vehicle");
        TableColumn<Putovanje, String> tcPlanet = new TableColumn<>("Planet");


        tcIdPutovanja.setCellValueFactory(new PropertyValueFactory<>("idPutovanja"));
        tcTimeDp.setCellValueFactory(new PropertyValueFactory<>("vremePolaska"));
        tcTimeLd.setCellValueFactory(new PropertyValueFactory<>("vremeStizanja"));
        tcVehicle.setCellValueFactory(new PropertyValueFactory<>("prevoznoSredstvo"));
        tcPlanet.setCellValueFactory(new PropertyValueFactory<>("planetaPutovanja"));

        super.getColumns().add(tcIdPutovanja);
        super.getColumns().add(tcTimeDp);
        super.getColumns().add(tcTimeLd);
        super.getColumns().add(tcVehicle);
        super.getColumns().add(tcPlanet);
    }

}
