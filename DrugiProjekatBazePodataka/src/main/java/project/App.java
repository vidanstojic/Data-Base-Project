package project;

import javafx.application.Application;
import javafx.stage.Stage;
import project.model.utility.JDBCUtils;
import project.view.WelcomeView;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        JDBCUtils.connect();
        stage = new WelcomeView();
        stage.show();
    }
}
