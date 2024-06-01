package project.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import project.model.utility.JDBCUtils;

public class OkCompanionControl implements EventHandler<ActionEvent> {

    private String name;
    private String userName;
    private String planetName;
    private String userNameRegister;
    private int idObject;

    public OkCompanionControl(String name, String userName, String planetName, String userNameRegister, int idObject) {
        this.name = name;
        this.userName = userName;
        this.planetName = planetName;
        this.userNameRegister = userNameRegister;
        this.idObject = idObject;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        JDBCUtils.insertResident(name, userName, planetName, userNameRegister, idObject);
    }
}
