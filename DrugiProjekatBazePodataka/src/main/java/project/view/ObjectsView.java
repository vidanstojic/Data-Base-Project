package project.view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.controller.BuyObjectControl;
import project.controller.BuyTicketControl;
import project.controller.OKControl;
import project.model.Planeta;
import project.model.Putovanje;
import project.model.StambeniObjekat;
import project.model.base.Server;
import project.model.utility.JDBCUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ObjectsView extends Stage {

    private BorderPane root = new BorderPane();
    private List<StambeniObjekat> objects;
    private List<Putovanje> travels;
    private TableView<StambeniObjekat> objectTableView;
    private final TableView<Putovanje> travelTableView;
    private int idObject;

    public ObjectsView(String imeplanete) {
        this.setTitle("Objects and Travels Overview");

        objects = JDBCUtils.addObjects(imeplanete);
        travels = JDBCUtils.addTravel(imeplanete);

        objectTableView = new ObjectsTable(objects);
        travelTableView = new TravelTable(travels);

        HBox tablesBox = new HBox(10); // Horizontal box with 10px spacing
        tablesBox.getChildren().addAll(objectTableView, travelTableView);
        tablesBox.setPadding(new Insets(10));

        Button buyObject = new Button("Buy selected object");
        Button buyTicket = new Button("Buy selected ticket");

        buyObject.setOnAction(event -> {
            StambeniObjekat selectedObject = objectTableView.getSelectionModel().getSelectedItem();
            if (selectedObject != null) {
                idObject = selectedObject.getIdObjekta();
                new BuyObjectControl(idObject, selectedObject.getImePlaneteLokacijeObjekta()).handle(event);

                objects = JDBCUtils.addObjects(imeplanete);
                objectTableView.setItems(FXCollections.observableArrayList(objects));

            } else {
                System.out.println("No object selected.");
            }
        });


        buyTicket.setOnAction(event -> {
          Putovanje selectedItem = travelTableView.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                int idTicket = selectedItem.getIdPutovanja();
                new BuyTicketControl(idTicket, idObject).handle(event);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Bought ticket(s)");
                alert.setHeaderText("You bought tickets for all passengers");
                alert.show();
            } else {
                System.out.println("No ticket selected.");
            }
        });


        VBox vbox = new VBox(10); // Vertical box with 10px spacing
        vbox.getChildren().addAll(tablesBox, buyObject, buyTicket);
        vbox.setPadding(new Insets(10));
        vbox.setAlignment(Pos.CENTER);
        root.setCenter(vbox);

        Scene scene = new Scene(root, 800, 600);
        this.setScene(scene);
    }
}
