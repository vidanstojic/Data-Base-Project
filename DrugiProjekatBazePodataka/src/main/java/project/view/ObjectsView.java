package project.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import lombok.Getter;
import lombok.Setter;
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
@Setter
@Getter
public class ObjectsView extends Stage {

    private BorderPane root = new BorderPane();
    private List<StambeniObjekat> objects;
    private List<Putovanje> travels;
    private TableView<StambeniObjekat> objectTableView;
    private final TableView<Putovanje> travelTableView;
    private int idObject;

    public static String strStatic;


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
                Stage comboBoxStage = new Stage();
                comboBoxStage.setTitle("Select Option");

                ComboBox<String> comboBox = new ComboBox<>();
                ObservableList<String> options = FXCollections.observableArrayList(JDBCUtils.ticketBuyers(idObject));
                options.add("Buy for all");
                options.add("For registered user");

                comboBox.setItems(options);

                VBox comboBoxVBox = new VBox(10, new Label("Choose an option:"), comboBox);
                comboBoxVBox.setPadding(new Insets(10));
                comboBoxVBox.setAlignment(Pos.CENTER);

                Scene comboBoxScene = new Scene(comboBoxVBox, 300, 200);
                comboBoxStage.setScene(comboBoxScene);
                comboBoxStage.show();
                comboBox.setVisible(true);
                comboBox.show();
                comboBox.setOnAction(e -> {
                    String selectedOption = comboBox.getSelectionModel().getSelectedItem();
                    System.out.println("User selected: " + selectedOption);
                    comboBoxStage.close(); // Zatvara prozor nakon izbora
                    strStatic = String.copyValueOf(selectedOption.toCharArray());
                    new BuyTicketControl(idTicket, idObject).handle(event);
                });

            } else {
                System.out.println("No ticket selected.");
            }
        });


        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(tablesBox, buyObject, buyTicket);
        vbox.setPadding(new Insets(10));
        vbox.setAlignment(Pos.CENTER);
        root.setCenter(vbox);

        Scene scene = new Scene(root, 800, 600);
        this.setScene(scene);
    }
}
