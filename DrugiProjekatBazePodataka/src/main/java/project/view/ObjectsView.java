package project.view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.model.Putovanje;
import project.model.StambeniObjekat;
import project.model.base.Server;

public class ObjectsView extends Stage {

    private BorderPane root = new BorderPane();
    private final TableView<StambeniObjekat> objectTableView = new ObjectsTable(Server.SERVER.getObjects());
    private final TableView<Putovanje> travelTableView = new TravelTable(Server.SERVER.getTravels());

    public ObjectsView() {
        this.setTitle("Objects and Travels Overview");

        HBox tablesBox = new HBox(10); // Horizontal box with 10px spacing
        tablesBox.getChildren().addAll(objectTableView, travelTableView);
        tablesBox.setPadding(new Insets(10));

        Button buyButton = new Button("Buy");
        buyButton.setMaxWidth(Double.MAX_VALUE); // Make button width to fill available space

        VBox vbox = new VBox(10); // Vertical box with 10px spacing
        vbox.getChildren().addAll(tablesBox, buyButton);
        vbox.setPadding(new Insets(10));

        root.setCenter(vbox);

        Scene scene = new Scene(root, 800, 600);
        this.setScene(scene);
    }
}
