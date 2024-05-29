package project.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import project.controller.LoginControl;
import project.controller.RegisterControl;


public class WelcomeView extends Stage {
    private final BorderPane root = new BorderPane();
    private Scene scene = new Scene(root, 800, 600);
    private VBox vbox = new VBox(10);
    private HBox hbox = new HBox(10);
    public WelcomeView(){
        super.setTitle("Welcome to the application!");

        this.vbox.setAlignment(javafx.geometry.Pos.CENTER);
        Label welcomeLabel = new Label("Welcome to the application!");
        Label loginFormLabel = new Label("If you are already a registered user, please proceed to the login form. If not, kindly register to create an account.");

        Button buttonLogin = new Button("Login");
        Button buttonRegister = new Button("Register");

        buttonRegister.setOnAction(new RegisterControl(this));
        buttonLogin.setOnAction(new LoginControl(this));
        hbox.getChildren().addAll(buttonLogin, buttonRegister);
        hbox.setAlignment(javafx.geometry.Pos.CENTER);


        vbox.getChildren().addAll(welcomeLabel,loginFormLabel,hbox);
        this.root.setCenter(vbox);
        this.setScene(this.scene);
    }

}
