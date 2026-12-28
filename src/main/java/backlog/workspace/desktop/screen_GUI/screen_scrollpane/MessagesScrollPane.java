package backlog.workspace.desktop.screen_GUI.screen_scrollpane;

import backlog.workspace.desktop.screen_GUI.message_block.IMessageBlock;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;


public class MessagesScrollPane implements IScrollPane<IMessageBlock> {

    private final VBox messageBox;
    private final ScrollPane scrollPane;
    private final List<IMessageBlock> blockList;

    public MessagesScrollPane() {
        messageBox = new VBox(20);

        scrollPane = new ScrollPane(messageBox);
        scrollPane.setPrefSize(500, 430);

        blockList = new ArrayList<>();
    }

    @Override
    public void addNode(IMessageBlock block) {
        messageBox.getChildren().add(block.node());
        blockList.add(block);
    }

    @Override
    public void removeNode(String id) {
        messageBox.getChildren().removeIf(node -> id.equals(node.getId()));
        blockList.removeIf(block -> id.equals(block.getId()));
    }

    @Override
    public void clearAllNodes() {
        messageBox.getChildren().clear();
        blockList.clear();
    }

    @Override
    public List<IMessageBlock> getAllNodes() {
        return List.copyOf(blockList);
    }

    @Override
    public Node node() {
        return scrollPane;
    }
}
