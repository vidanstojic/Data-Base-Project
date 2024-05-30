package project.view;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.controller.AddUserControl;

public class RegistrationView extends Stage {
    private BorderPane root = new BorderPane();
    private Scene scene = new Scene(root, 800,600);
    private VBox vbox = new VBox();
    private HBox nameHb = new HBox();
    private HBox surnameHb = new HBox();
    private HBox dateOfBirthHb = new HBox();
    private HBox usernameHb = new HBox();
    private HBox passwordHb = new HBox();
    private static final double LABEL_MIN_WIDTH = 100;
    private static final double FIELD_PREF_WIDTH = 200;
    public RegistrationView() {
        super.setTitle("Create an account.");
        Label titleLb = new Label("Create an account:");
        Label nameLb = new Label("Name:");
        nameLb.setMinWidth(LABEL_MIN_WIDTH);
        TextField nameTf = new TextField();
        nameTf.setPrefWidth(FIELD_PREF_WIDTH);
        nameHb.getChildren().addAll(nameLb, nameTf);
        nameHb.setAlignment(javafx.geometry.Pos.CENTER);
        nameHb.setSpacing(10);



        Label surnameLb = new Label("Surname:");
        surnameLb.setMinWidth(LABEL_MIN_WIDTH);
        TextField surnameTf = new TextField();
        surnameTf.setPrefWidth(FIELD_PREF_WIDTH);
        surnameHb.getChildren().addAll(surnameLb, surnameTf);
        surnameHb.setAlignment(javafx.geometry.Pos.CENTER);
        surnameHb.setSpacing(10);

        Label dateOfBirthLb = new Label("Date of birth:");
        dateOfBirthLb.setMinWidth(LABEL_MIN_WIDTH);
        DatePicker dateOfBirth = new DatePicker();
        dateOfBirth.setPrefWidth(FIELD_PREF_WIDTH);
        dateOfBirthHb.getChildren().addAll(dateOfBirthLb, dateOfBirth);
        dateOfBirthHb.setAlignment(javafx.geometry.Pos.CENTER);
        dateOfBirthHb.setSpacing(10);

        Label usernameLb = new Label("Username:");
        usernameLb.setMinWidth(LABEL_MIN_WIDTH);
        TextField usernameTf = new TextField();
        usernameTf.setPrefWidth(FIELD_PREF_WIDTH);
        usernameHb.getChildren().addAll(usernameLb, usernameTf);
        usernameHb.setAlignment(javafx.geometry.Pos.CENTER);
        usernameHb.setSpacing(10);

        Label passwordLb = new Label("Password:");
        passwordLb.setMinWidth(LABEL_MIN_WIDTH);
        PasswordField passwordPf = new PasswordField();
        passwordPf.setPrefWidth(FIELD_PREF_WIDTH);
        passwordHb.getChildren().addAll(passwordLb, passwordPf);
        passwordHb.setAlignment(javafx.geometry.Pos.CENTER);
        passwordHb.setSpacing(10);

        Button confirmBtn = new Button("Confirm");
        confirmBtn.setOnAction(new AddUserControl(this,nameTf, surnameTf, usernameTf, dateOfBirth, passwordPf));

        vbox.getChildren().addAll(titleLb, nameHb, surnameHb, dateOfBirthHb, usernameHb, passwordHb,confirmBtn);
        vbox.setSpacing(10);
        vbox.setAlignment(javafx.geometry.Pos.CENTER);
        this.root.setCenter(vbox);

        scene.setRoot(root);
        this.setScene(scene);
    }

}
