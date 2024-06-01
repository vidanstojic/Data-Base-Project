package project.view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import project.controller.BuyObjectControl;
import project.controller.OkCompanionControl;
import project.model.StambeniObjekat;
import project.model.utility.JDBCUtils;

public class CompanionsView extends Stage {

    private String name;
    private String userName;
    private String planetName;
    private String userNameRegister;
    private int idObject;

    public CompanionsView(String planetName, String userNameRegister, int idObject) {
        setTitle("Companions View");

        this.planetName = planetName;
        this.userNameRegister = userNameRegister;
        this.idObject = idObject;

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Label firstNameLabel = new Label("First Name:");
        grid.add(firstNameLabel, 0, 1);

        TextField firstNameTextField = new TextField();
        grid.add(firstNameTextField, 1, 1);

        Label lastNameLabel = new Label("Last Name:");
        grid.add(lastNameLabel, 0, 2);

        TextField lastNameTextField = new TextField();
        grid.add(lastNameTextField, 1, 2);

        Button btn = new Button("OK");
        HBox hbBtn = new HBox(10);
        hbBtn.setAlignment(Pos.BOTTOM_RIGHT);
        hbBtn.getChildren().add(btn);
        grid.add(hbBtn, 1, 4);

        btn.setOnAction(event -> {
                new OkCompanionControl(firstNameTextField.getText(), lastNameTextField.getText(), planetName, userNameRegister, idObject).handle(event);
                this.close();
        });

        Scene scene = new Scene(grid, 300, 275);
        this.setScene(scene);
    }

}
