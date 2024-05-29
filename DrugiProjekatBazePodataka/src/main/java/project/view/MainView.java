package project.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;



public class MainView extends Stage {
    private final BorderPane root = new BorderPane();
    public MainView(){
        super.setTitle("Welcome to the application!");

        VBox vBox = new VBox(10);
        vBox.setAlignment(javafx.geometry.Pos.CENTER);
        Label welcomeLabel = new Label("Welcome to the application!");
        Label loginFormLabel = new Label("If you are already a registered user, please proceed to the login form. If not, kindly register to create an account.");

        final Button button1 = new Button("Login");
        final  Button button2 = new Button("Register");
        HBox hbox = new HBox(10, button1, button2);
        hbox.setAlignment(javafx.geometry.Pos.CENTER);


        vBox.getChildren().addAll(welcomeLabel,loginFormLabel,hbox);
     //   this.root.setCenter(vBox);
        this.setScene(new Scene(vBox, 800 , 500));
    }

}
