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
import project.model.utility.JDBCUtils;

import java.util.ArrayList;
import java.util.List;

public class ObjectsView extends Stage {

    private BorderPane root = new BorderPane();
    private List<StambeniObjekat> objects;
    private List<Putovanje> travels;
    private final TableView<StambeniObjekat> objectTableView;
    private final TableView<Putovanje> travelTableView;

    public ObjectsView(String imeplanete) {
        this.setTitle("Objects and Travels Overview");

        objects = JDBCUtils.addObjects(imeplanete);
        travels = JDBCUtils.addTravel(imeplanete);

        objectTableView = new ObjectsTable(objects);
        travelTableView = new TravelTable(travels);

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
