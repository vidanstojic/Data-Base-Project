package project.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.controller.CheckUsersControl;

public class LoginView extends Stage {

    private BorderPane root = new BorderPane();
    private Scene scene = new Scene(root, 800,600);
    private VBox vbox = new VBox();
    private HBox usernameHb = new HBox();
    private HBox passwordHb = new HBox();
    private static final double LABEL_MIN_WIDTH = 100;

    public LoginView() {
        super.setTitle("Create an account.");
        Label titleLb = new Label("Login to your account:");


        Label usernameLb = new Label("Username:");
        usernameLb.setMinWidth(LABEL_MIN_WIDTH);
        TextField usernameTf = new TextField();
        usernameHb.getChildren().addAll(usernameLb, usernameTf);
        usernameHb.setAlignment(javafx.geometry.Pos.CENTER);
        usernameHb.setSpacing(10);

        Label passwordLb = new Label("Password:");
        passwordLb.setMinWidth(LABEL_MIN_WIDTH);
        PasswordField passwordPf = new PasswordField();
        passwordHb.getChildren().addAll(passwordLb, passwordPf);
        passwordHb.setAlignment(javafx.geometry.Pos.CENTER);
        passwordHb.setSpacing(10);

        Button confirmBtn = new Button("Confirm");
        confirmBtn.setOnAction(new CheckUsersControl(this,usernameTf, passwordPf));



        vbox.getChildren().addAll(titleLb, usernameHb,passwordHb,confirmBtn);
        vbox.setSpacing(10);
        vbox.setAlignment(javafx.geometry.Pos.CENTER);
        this.root.setCenter(vbox);
        scene.setRoot(root);
        this.setScene(scene);
    }


}
