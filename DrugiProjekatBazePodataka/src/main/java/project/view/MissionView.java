package project.view;

import javafx.beans.property.SimpleIntegerProperty;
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
import project.model.Misija;
import project.model.Planeta;
import project.model.base.Server;
import project.model.utility.JDBCUtils;

import java.util.ArrayList;
import java.util.List;

public class MissionView extends Stage {
    private BorderPane root = new BorderPane();
    private Scene scene = new Scene(root, 600, 400);
    private Planeta planet;
    private TableView<Planeta> table;
    private List<Misija> listamisija;

    private int counterForTcMission = 0;

    private Planeta izvuciplanetu(String imeplanete){
        Planeta planeta = null;
        for(Planeta p : Server.SERVER.getPlanets()){
            if(p.getImePlanete().equals(imeplanete)){
                planeta = p;
                break;
            }
        }
        return planeta;
    }


    private int[] indexMisija; // Polje za čuvanje indeksa misija
    private int counterForArrayMission = 0; // Brojač za popunjavanje niza

    private void popuniNizMisija() {
        indexMisija = new int[listamisija.size()]; // Inicijalizacija niza sa veličinom liste misija
        for (Misija m : listamisija) {
            indexMisija[counterForArrayMission] = m.getIdMisije(); // Pretpostavljam da Misija ima getId() metodu
            counterForArrayMission++;
        }
        counterForArrayMission = 0; // Resetovanje brojača za eventualne buduće pozive ove metode
    }





    public MissionView(String imePlanete) {
        this.setTitle("Mission Overview");
        table = new TableView<>();



        listamisija = (ArrayList) JDBCUtils.dodajmisije(imePlanete);
        popuniNizMisija();
        int cnt = listamisija.size();


        List<Planeta> planetsForTable = new ArrayList<>();
        this.planet = izvuciplanetu(imePlanete);

        while(cnt != 0) {
            Planeta p = new Planeta(planet.getIdPlanete(), planet.getUdaljenostOdNajblizeZvezde(),planet.getNajviseZabelezenaTemp(),planet.getNajnizeZabelezenaTemp(), planet.getProcenatKiseonika(), planet.getProcenatGasa(), planet.getMaksimalnaVisina(), planet.getBrzinaOrbitiranja(), planet.getImePlanete(), planet.getGasKojiJeRastvoriv());

            p.setIdMisije(indexMisija[counterForArrayMission]);
            counterForArrayMission++;
            planetsForTable.add(p);

            cnt--;
        }
        ObservableList<Planeta> data = FXCollections.observableArrayList(planetsForTable);

        TableColumn<Planeta, Integer> tcZvezda = new TableColumn<>("Udaljenost od najblize zvezde");
        TableColumn<Planeta, Integer> tcTempMin = new TableColumn<>("Najnize zabelezena temperatura");
        TableColumn<Planeta, Integer> tcTempMax = new TableColumn<>("Najvise zabelezena temperatura");
        TableColumn<Planeta, Integer> tcO = new TableColumn<>("Procenat kisika");
        TableColumn<Planeta, String> tcGas = new TableColumn<>("Gas koji je rastvoriv u kisiku");
        TableColumn<Planeta, Integer> tcProcenatGasa = new TableColumn<>("Procenat gasa");
        TableColumn<Planeta, Integer> tcMaxHeight = new TableColumn<>("Maksimalna visina");
        TableColumn<Planeta, Integer> tcSpeed = new TableColumn<>("Brzina orbitiranja");
        TableColumn<Planeta, Integer> tcMission = new TableColumn<>("Id misije");

        tcZvezda.setCellValueFactory(new PropertyValueFactory<>("udaljenostOdNajblizeZvezde"));
        tcTempMin.setCellValueFactory(new PropertyValueFactory<>("najnizeZabelezenaTemp"));
        tcTempMax.setCellValueFactory(new PropertyValueFactory<>("najviseZabelezenaTemp"));
        tcO.setCellValueFactory(new PropertyValueFactory<>("procenatKiseonika"));
        tcGas.setCellValueFactory(new PropertyValueFactory<>("gasKojiJeRastvoriv"));
        tcProcenatGasa.setCellValueFactory(new PropertyValueFactory<>("procenatGasa"));
        tcMaxHeight.setCellValueFactory(new PropertyValueFactory<>("maksimalnaVisina"));
        tcSpeed.setCellValueFactory(new PropertyValueFactory<>("brzinaOrbitiranja"));
        tcMission.setCellValueFactory(new PropertyValueFactory<>("idMisije"));



        table.setItems(data);
        table.getColumns().addAll(tcZvezda, tcTempMin, tcTempMax, tcO, tcGas, tcProcenatGasa, tcMaxHeight, tcSpeed, tcMission);




        VBox tableContainer = new VBox(this.table);
        tableContainer.setPadding(new Insets(10));
        root.setCenter(tableContainer);
        this.setScene(scene);
    }


}

/**
 * 1. Prebaciti sve podatke u vezi planete u tabelu misija umesto da budu u tabeli Planeta.Ispraviti Jdbc na svakom mestu gde se uzimaju ti podaci.
 * 2. Dodati id misija prilikom ispisivanja podataka u vezi planete.
 *      2.1. Napraviti da se MissionView salje lista podataka za tu konkretnu planetu.
 *
 *
 *
 *
 * */

















