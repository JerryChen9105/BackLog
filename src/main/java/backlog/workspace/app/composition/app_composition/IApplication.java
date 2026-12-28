package backlog.workspace.app.composition.app_composition;

import backlog.workspace.app.arguments.ApplicationArguments;
import javafx.stage.Stage;

public interface IApplication {

    void start(Stage stage,
               ApplicationArguments arguments) throws Exception;

}
