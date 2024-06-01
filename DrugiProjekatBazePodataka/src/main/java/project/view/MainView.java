package project.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.controller.CartControl;
import project.controller.OKControl;
import project.model.Planeta;
import project.model.base.Server;

public class MainView extends Stage {

    private final TableView<Planeta> planetaTableView = new PlanetsTable(Server.SERVER.getPlanets());
    private BorderPane root = new BorderPane();
    private TextField filterField = new TextField();
    private Button cartButton = new Button("Cart");
    private Button okButton = new Button("OK");

    public MainView() {
        super.setTitle("Travel to another planet!");

        // Inicijalizacija gornjih elemenata
        initializeTopPanel();

        // Kreiranje layouta za tabelu sa paddingom
        VBox tableContainer = new VBox(planetaTableView);
        tableContainer.setPadding(new Insets(10));
        root.setCenter(tableContainer);

        // Kreiranje scene sa root layoutom
        super.setScene(new Scene(root, 800, 600));
    }

    private void initializeTopPanel() {
        filterField.setPromptText("Filter...");
        filterField.textProperty().addListener((observable, oldValue, newValue) -> filterTable(newValue));

        okButton.setOnAction(event -> {
            Planeta selectedPlaneta = planetaTableView.getSelectionModel().getSelectedItem();
            if (selectedPlaneta != null) {
                String imePlanete = selectedPlaneta.getImePlanete();
                new OKControl(imePlanete).handle(event);
            } else {
                System.out.println("No planet selected.");
            }
        });

        cartButton.setOnAction(new CartControl());


        HBox topPanel = new HBox(10, filterField, cartButton, okButton);
        topPanel.setPadding(new Insets(10));
        root.setTop(topPanel);
    }

    private void filterTable(String filter) {
        ObservableList<Planeta> filteredList = FXCollections.observableArrayList();
        for (Planeta planeta : Server.SERVER.getPlanets()) {
            if (planeta.getImePlanete().toLowerCase().contains(filter.toLowerCase())) {
                filteredList.add(planeta);
            }
        }
        planetaTableView.setItems(filteredList);
    }


}
