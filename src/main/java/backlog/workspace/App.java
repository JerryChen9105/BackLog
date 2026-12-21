package backlog.workspace;

import backlog.workspace.file_IO.IFileIO;
import backlog.workspace.file_IO.MapPropertiesIOAdaptor;
import backlog.workspace.file_IO.PropertiesIO;
import backlog.workspace.message_service.MessageService;
import backlog.workspace.message_service.id_generator.IIdGenerator;
import backlog.workspace.message_service.id_generator.RandomIdGenerator;
import backlog.workspace.message_service.message_repository.IMessageRepository;
import backlog.workspace.message_service.message_repository.PropertiesMessageRepository;
import backlog.workspace.message_service.message_storage.IMessageStorage;
import backlog.workspace.message_service.message_storage.PropertiesMessageStorage;
import backlog.workspace.screen_GUI.screen1.AddMessageButton;
import backlog.workspace.screen_GUI.screen1.MainScreenTitle;
import backlog.workspace.screen_GUI.screen1.MessagesScrollPane;
import backlog.workspace.screen_GUI.screen1.RefreshScreenButton;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import backlog.workspace.screen_GUI.screen2.CancelButton;
import backlog.workspace.screen_GUI.screen2.ConfirmButton;
import backlog.workspace.screen_GUI.screen2.MessageInputField;
import backlog.workspace.screen_manage.Screen1;
import backlog.workspace.screen_manage.Screen2;
import backlog.workspace.screen_manage.ScreenManager;

import java.security.SecureRandom;
import java.util.Map;
import java.util.Properties;
import java.util.random.RandomGenerator;


public class App extends Application {

    public static void main(String[] args) {
        Application.launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        // path
        String path = loadMessageDataPathStr();
        // id generator
        IIdGenerator idGenerator = new RandomIdGenerator(new SecureRandom());
        // repository
        IMessageRepository repository = new PropertiesMessageRepository();
        // adaptor
        IFileIO<Properties, Map<Long, String>> adaptor = new MapPropertiesIOAdaptor(new PropertiesIO());
        // storage
        IMessageStorage storage = new PropertiesMessageStorage(path, adaptor);


        // message service
        MessageService messageService = new MessageService(
                idGenerator,
                repository,
                storage
        );


        // screen manager
        ScreenManager screenManager = new ScreenManager();


        // screen 1
        MainScreenTitle title = new MainScreenTitle();
        AddMessageButton addMessageButton = new AddMessageButton();
        RefreshScreenButton refreshScreenButton = new RefreshScreenButton();
        MessagesScrollPane messagesScrollPane = new MessagesScrollPane();
        Screen1 screen1 = new Screen1(10,
                title.node(),
                addMessageButton.node(),
                refreshScreenButton.node(),
                messagesScrollPane.node()
        );
        screen1.setRefreshAction(() -> {
            // add code
        });


        // screen 2
        Text txt2 = new Text("Add Task Message");
        CancelButton cancelButton = new CancelButton();
        ConfirmButton confirmButton = new ConfirmButton();
        MessageInputField messageInputField = new MessageInputField();
        Screen2 screen2 = new Screen2(
                20,
                txt2,
                cancelButton.node(),
                confirmButton.node(),
                messageInputField.node()
        );
        screen2.setRefreshAction(() -> {
            // add code
        });


        // config action
        addMessageButton.setOnAction(event -> {
            screenManager.switchTo(Screen2.class);
        });
        refreshScreenButton.setOnAction(event -> {
            screen1.refresh();
        });
        cancelButton.setOnAction(event -> {
            screenManager.switchTo(Screen1.class);
            messageInputField.clearTextField();
        });
        confirmButton.setOnAction(event -> {
            // add code
            screenManager.switchTo(Screen1.class);
        });


        // config screens
        screenManager.register(Screen1.class, screen1)
                .register(Screen2.class, screen2);
        screenManager.switchTo(Screen1.class);


        // config stage
        Group root = new Group();
        root.getChildren().addAll(
                screen1.getRoot(),
                screen2.getRoot()
        );
        Scene scene = new Scene(root, 500, 500);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.setTitle("BackLog");
        Image icon = new Image("/checkbox.png");
        primaryStage.getIcons().add(icon);
        primaryStage.show();
    }

    public String loadMessageDataPathStr() throws IllegalArgumentException {
        var rawArgs = getParameters().getRaw();
        if (rawArgs.isEmpty()) {
            throw new IllegalArgumentException("have not added properties arguments: MESSAGE_DATA=relativeFilePath");
        }

        String prefix = "MESSAGE_DATA=";
        String arg = rawArgs.stream()
                .filter(a -> a.startsWith(prefix))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Missing expected argument in the form MESSAGE_DATA=relativeFilePath"));

        return arg.substring(prefix.length());
    }

}
