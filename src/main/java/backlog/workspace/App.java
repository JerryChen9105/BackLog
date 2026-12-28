package backlog.workspace;

import backlog.workspace.app.arguments.BackLogArguments;
import backlog.workspace.app.composition.app_composition.BackLogAppComposition;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    public static void main(String[] args) {
        Application.launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        final String propertiesPathStr = "src/main/resources/message.properties";

        var composition = new BackLogAppComposition();
        var arguments = new BackLogArguments(propertiesPathStr);

        var app = composition.createApplication();
        app.start(primaryStage, arguments);
    }

}
