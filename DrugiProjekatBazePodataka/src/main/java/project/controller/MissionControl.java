package project.controller;

import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import project.model.Planeta;
import project.view.MainView;
import project.view.MissionView;
import project.view.PlanetsTable;

public class MissionControl implements EventHandler<MouseEvent> {

    private PlanetsTable table;

    public MissionControl(PlanetsTable table) {
        this.table = table;
    }


    @Override
    public void handle(MouseEvent mouseEvent) {
        Planeta selectedPlanet = table.getSelectionModel().getSelectedItem();
        if (selectedPlanet != null && mouseEvent.getClickCount() == 2) {
            Stage stage = new MissionView(selectedPlanet.getImePlanete());
            stage.show();
        }
    }
}
