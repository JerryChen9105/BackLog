package backlog.workspace.app.composition.app_composition;

import backlog.workspace.app.arguments.ApplicationArguments;
import backlog.workspace.app.composition.screen_composition.screen1.IScreen1Composition;
import backlog.workspace.app.composition.screen_composition.screen1.Screen1Composition;
import backlog.workspace.app.composition.screen_composition.screen2.IScreen2Composition;
import backlog.workspace.app.composition.screen_composition.screen2.Screen2Composition;
import backlog.workspace.app.controller.IScreenController;
import backlog.workspace.app.controller.Screen1Controller;
import backlog.workspace.app.controller.Screen2Controller;
import backlog.workspace.backend.message_service.IMessageCommand;
import backlog.workspace.backend.message_service.IMessagePersistencePort;
import backlog.workspace.backend.message_service.IMessageQuery;
import backlog.workspace.desktop.screen_manage.ScreenType;
import backlog.workspace.desktop.screen_manage.screen_status.IScreenStatus;
import backlog.workspace.desktop.screen_manage.ScreenManager;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class BackLogApp implements IApplication {

    @Override
    public void start(Stage stage,
                      ApplicationArguments arguments) throws Exception {
        // message command
        IMessageCommand command = arguments.getMessageCommand();
        // message query
        IMessageQuery query = arguments.getMessageQuery();
        // message persistence
        IMessagePersistencePort persistence = arguments.getPersistencePort();
        persistence.load();
        // screen manager
        ScreenManager screenManager = new ScreenManager();


        // screen 1
        IScreen1Composition screen1Composition = new Screen1Composition();
        IScreenStatus screen1 = screen1Composition.getScreen();
        IScreenController screen1Controller = new Screen1Controller(
                screen1Composition,
                command,
                query,
                persistence,
                screenManager
        );
        screen1Controller.setControl();


        // screen 2
        IScreen2Composition screen2Composition = new Screen2Composition();
        IScreenStatus screen2 = screen2Composition.getScreen();
        IScreenController screen2Controller = new Screen2Controller(
                screen2Composition,
                command,
                persistence,
                screenManager
        );
        screen2Controller.setControl();


        // config screens
        screenManager.register(ScreenType.screen1, screen1);
        screenManager.register(ScreenType.screen2, screen2);
        screenManager.switchTo(ScreenType.screen1);


        // config stage
        Group root = new Group();
        root.getChildren().addAll(
                screen1.getRoot(),
                screen2.getRoot()
        );
        Scene scene = new Scene(root, 500, 500);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setTitle("BackLog");
        Image icon = new Image("/checkbox.png");
        stage.getIcons().add(icon);
        stage.show();
    }

}
