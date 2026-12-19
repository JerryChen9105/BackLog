package backlog.workspace;

import backlog.workspace.screen_GUI.screen1.AddMessageButton;
import backlog.workspace.screen_GUI.screen1.MainScreenTitle;
import backlog.workspace.screen_GUI.screen1.MessagesScrollPane;
import backlog.workspace.screen_GUI.screen1.RefreshScreenButton;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import backlog.workspace.message_process.MapPropertiesConvertor;
import backlog.workspace.properties_io.PropertiesGetter;
import backlog.workspace.properties_io.PropertiesIO;
import backlog.workspace.properties_io.PropertiesUpdater;
import backlog.workspace.screen_GUI.screen1.*;
import backlog.workspace.screen_GUI.screen1.message_block.IMessageBlock;
import backlog.workspace.screen_GUI.screen1.message_block.MessageBlock;
import backlog.workspace.screen_GUI.screen2.CancelButton;
import backlog.workspace.screen_GUI.screen2.ConfirmButton;
import backlog.workspace.screen_GUI.screen2.MessageInputField;
import backlog.workspace.screen_manage.Screen1;
import backlog.workspace.screen_manage.Screen2;
import backlog.workspace.screen_manage.ScreenManager;
import backlog.workspace.message_process.UniqueIdAllocator;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;


public class App extends Application {

    public static void main(String[] args) {
        Application.launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        String path = loadMessageDataPathStr();
        PropertiesIO.setPath(path);
        PropertiesIO.load();

        UniqueIdAllocator idAllocator = new UniqueIdAllocator(
                new SecureRandom(), PropertiesGetter.getProp()
        );



        ScreenManager screenManager = new ScreenManager();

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
            MapPropertiesConvertor.mapToProperties(idAllocator.getAllRecords());
            List<IMessageBlock> list = new ArrayList<>();
            idAllocator.getAllRecords().forEach((id, msg) -> {
                list.add(new MessageBlock(id, msg));
            });
            messagesScrollPane.refreshMessages(
                    idAllocator::popId,
                    list.toArray(new IMessageBlock[0])
            );
        });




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




        screenManager.register(Screen1.class, screen1)
                .register(Screen2.class, screen2);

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
            String msg = messageInputField.extractMessage();
            messageInputField.clearTextField();
            long id = idAllocator.allocateId(msg);
            PropertiesUpdater.update(id + "", msg);
            PropertiesIO.load();
            screenManager.switchTo(Screen1.class);
        });



        idAllocator.getAllRecords().forEach((id, msg) -> {
            IMessageBlock block = new MessageBlock(id, msg);
            block.setOnSelected(selected -> {
                idAllocator.popId(block.getId());
                System.out.println(idAllocator.getAllRecords());
            });
            messagesScrollPane.addMessagesNode(block);
        });




        Group root = new Group();
        root.getChildren().addAll(
                screen1.getRoot(),
                screen2.getRoot()
        );

        Scene scene = new Scene(root, 500, 500);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();

        screenManager.switchTo(Screen1.class);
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
