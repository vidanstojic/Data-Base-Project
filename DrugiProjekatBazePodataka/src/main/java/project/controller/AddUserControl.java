package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import project.model.base.Server;
import project.model.utility.JDBCUtils;
import project.view.MainView;

import java.time.LocalDate;

public class AddUserControl implements EventHandler<ActionEvent> {
    private Stage closedStage;
    private TextField nameTf;
    private TextField surnameTf;
    private DatePicker dateOfBirth;
    private TextField usernameTf;
    private PasswordField passwordPf;

    public AddUserControl(Stage closedStage, TextField nameTf, TextField surnameTf, TextField usernameTf, DatePicker dateOfBirth, PasswordField passwordPf) {
        this.closedStage = closedStage;
        this.nameTf = nameTf;
        this.surnameTf = surnameTf;
        this.usernameTf = usernameTf;
        this.dateOfBirth = dateOfBirth;
        this.passwordPf = passwordPf;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        String nameStr = nameTf.getText();
        String surnameStr = surnameTf.getText();
        LocalDate dateOfBirthValue = dateOfBirth.getValue();
        String usernameStr = usernameTf.getText();
        String passwordStr = passwordPf.getText();
        if(nameStr.isEmpty() || surnameStr.isEmpty() || dateOfBirthValue == null || usernameStr.isEmpty() || passwordStr.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "All fields must be completed. Please fill out all required fields to proceed.");
            alert.show();
            return;
        }
        boolean checkAccounts = JDBCUtils.checkUsers(usernameStr, passwordStr, false);
        System.out.println(checkAccounts);
        if(checkAccounts) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "The chosen usernameKorisnikaTicket is already taken. Please select a different usernameKorisnikaTicket.");
            alert.show();
            return;
        }

        JDBCUtils.insertIntoUser(nameStr, surnameStr,dateOfBirthValue, usernameStr, passwordStr);
        Server.SERVER.setTempUsername(usernameStr);
        this.closedStage.close();
        JDBCUtils.addNastanjivFlag();
        Stage mainStage = new MainView();
        mainStage.show();
    }
}
