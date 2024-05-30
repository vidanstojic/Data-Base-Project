package project.view;

import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import project.model.Planeta;
import project.model.base.Server;

public class MainView extends Stage {

    private final TableView<Planeta> planetaTableView = new PlanetsTable(Server.SERVER.getPeople());
    private BorderPane root = new BorderPane();
    public MainView() {
        super.setTitle("Travel to another planet!");

        this.root.setCenter(this.planetaTableView);

        super.setScene(new Scene(this.root));
    }

}
