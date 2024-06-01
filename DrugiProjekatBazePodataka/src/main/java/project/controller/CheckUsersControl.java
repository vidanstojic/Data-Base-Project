package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import project.model.base.Server;
import project.model.utility.JDBCUtils;
import project.view.MainView;

public class CheckUsersControl implements EventHandler<ActionEvent> {
    private final Stage closedStage;
    private final TextField usernameTf;
    private final PasswordField passwordPf;

    public CheckUsersControl(Stage closedStage,TextField usernameTf, PasswordField passwordPf) {
        this.closedStage = closedStage;
        this.usernameTf = usernameTf;
        this.passwordPf = passwordPf;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        String usernameStr = usernameTf.getText();
        String passwordStr = passwordPf.getText();
        boolean correctAccount = JDBCUtils.checkUsers(usernameStr, passwordStr, true);
        Server.SERVER.setTempUsername(usernameStr);
        if(!correctAccount){
            Alert alert  = new Alert(Alert.AlertType.ERROR, "Wrong usernameKorisnikaTicket or password.....Try again.");
            alert.show();
            return;
        }
        closedStage.close();
        JDBCUtils.addNastanjivFlag();
        JDBCUtils.addPlanets();
        Stage stage = new MainView();
        stage.show();

    }
}
