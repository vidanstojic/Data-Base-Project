package project.view;

import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import project.model.base.Server;

public class CartView extends Stage {


    private BorderPane root = new BorderPane();
    private Scene scene = new Scene(root, 600, 400);
    private TableView boughtObjectsTable= new BoughtObjectsTable(Server.SERVER.getBoughtObjects());
    private TableView boughtTicketsTable = new BoughtTicketsTable(Server.SERVER.getBoughtTickets());


    public CartView() {


        root.setCenter(boughtObjectsTable);
        //root.setCenter(boughtObjectsTable);

        super.setScene(scene);
    }

    public void refreshTable() {
        boughtObjectsTable.refresh();
    }

}
