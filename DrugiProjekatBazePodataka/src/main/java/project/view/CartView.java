package project.view;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.model.KupljeneKarte;
import project.model.KupljeniObjekti;
import project.model.base.Server;
import project.model.utility.JDBCUtils;

public class CartView extends Stage {


    private BorderPane root = new BorderPane();
    private Scene scene = new Scene(root, 600, 400);
    private TableView<KupljeniObjekti> boughtObjectsTable = new BoughtObjectsTable(Server.SERVER.getBoughtObjects());
    private TableView<KupljeneKarte> boughtTicketsTable = new BoughtTicketsTable(Server.SERVER.getBoughtTickets());

    public CartView() {

        Label objectsTitle = new Label("Your objects:");
        Label ticketsTitle = new Label("Your tickets:");


        VBox objectsBox = new VBox();
        objectsBox.getChildren().addAll(objectsTitle, boughtObjectsTable);

        VBox ticketsBox = new VBox();
        ticketsBox.getChildren().addAll(ticketsTitle, boughtTicketsTable);


        HBox hbox = new HBox();
        hbox.setSpacing(10);
        hbox.getChildren().addAll(objectsBox, ticketsBox);

        root.setCenter(hbox);

        super.setScene(scene);
    }

    public void refreshTable() {


        boughtObjectsTable.setItems(FXCollections.observableArrayList(JDBCUtils.addBoughtObjects(Server.SERVER.getTempUsername())));
        boughtTicketsTable.setItems(FXCollections.observableArrayList(JDBCUtils.addBoughtTickets(Server.SERVER.getTempUsername())));
        boughtObjectsTable.refresh();
        boughtTicketsTable.refresh();
    }


}
