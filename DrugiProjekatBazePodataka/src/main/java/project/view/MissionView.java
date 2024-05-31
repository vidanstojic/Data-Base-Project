package project.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.controller.MissionControl;
import project.model.Planeta;

public class MissionView extends Stage {
    private BorderPane root = new BorderPane();
    private Scene scene = new Scene(root, 600, 400);
    private Planeta planet;
    private TableView<Planeta> table;
    public MissionView(Planeta planet) {
        this.planet = planet;

        this.setTitle("Mission Overview");

        table = new TableView<>();
        ObservableList<Planeta> data = FXCollections.observableArrayList(this.planet);

        TableColumn<Planeta, Integer> tcZvezda = new TableColumn<>("Udaljenost od najblize zvezde");
        TableColumn<Planeta, Integer> tcTempMin = new TableColumn<>("Najnize zabelezena temperatura");
        TableColumn<Planeta, Integer> tcTempMax = new TableColumn<>("Najvise zabelezena temperatura");
        TableColumn<Planeta, Integer> tcO = new TableColumn<>("Procenat kisika");
        TableColumn<Planeta, String> tcGas = new TableColumn<>("Gas koji je rastvoriv u kisiku");
        TableColumn<Planeta, Integer> tcProcenatGasa = new TableColumn<>("Procenat gasa");
        TableColumn<Planeta, Integer> tcMaxHeight = new TableColumn<>("Maksimalna visina");
        TableColumn<Planeta, Integer> tcSpeed = new TableColumn<>("Brzina orbitiranja");

        tcZvezda.setCellValueFactory(new PropertyValueFactory<>("udaljenostOdNajblizeZvezde"));
        tcTempMin.setCellValueFactory(new PropertyValueFactory<>("najnizeZabelezenaTemp"));
        tcTempMax.setCellValueFactory(new PropertyValueFactory<>("najviseZabelezenaTemp"));
        tcO.setCellValueFactory(new PropertyValueFactory<>("procenatKiseonika"));
        tcGas.setCellValueFactory(new PropertyValueFactory<>("gasKojiJeRastvoriv"));
        tcProcenatGasa.setCellValueFactory(new PropertyValueFactory<>("procenatGasa"));
        tcMaxHeight.setCellValueFactory(new PropertyValueFactory<>("maksimalnaVisina"));
        tcSpeed.setCellValueFactory(new PropertyValueFactory<>("brzinaOrbitiranja"));

        table.setItems(data);
        table.getColumns().addAll(tcZvezda, tcTempMin, tcTempMax, tcO, tcGas, tcProcenatGasa, tcMaxHeight, tcSpeed);

        VBox tableContainer = new VBox(this.table);
        tableContainer.setPadding(new Insets(10));
        root.setCenter(tableContainer);

        this.setScene(scene);
    }


}
