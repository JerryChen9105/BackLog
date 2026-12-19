package message_queue.workspace.screen_GUI.screen1;

import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import message_queue.workspace.screen_GUI.GUI_interface.INode;
import message_queue.workspace.screen_GUI.screen1.message_block.IMessageBlock;

import java.util.Arrays;
import java.util.Map;
import java.util.function.LongConsumer;

public class MessagesScrollPane implements INode {

    private final VBox messageBox;
    private final ScrollPane scrollPane;

    public MessagesScrollPane() {
        messageBox = new VBox(20);

        scrollPane = new ScrollPane(messageBox);
        scrollPane.setPrefSize(500, 430);
    }

    public MessagesScrollPane addMessagesNode(IMessageBlock... blocks) {
        messageBox.getChildren().addAll(
                Arrays.stream(blocks)
                        .map(IMessageBlock::node)
                        .toArray(Node[]::new)
        );
        return this;
    }

    public MessagesScrollPane addMessagesNode(IMessageBlock block) {
        messageBox.getChildren().add(block.node());
        return this;
    }

    public MessagesScrollPane clearAllMessages() {
        messageBox.getChildren().clear();
        return this;
    }

    public void refreshMessages(LongConsumer onSelected, IMessageBlock... blocks) {
        clearAllMessages();
        for (var block : blocks) {
            block.setOnSelected(event -> onSelected.accept(block.getId()));
        }
        addMessagesNode(blocks);
    }

    @Override
    public Node node() {
        return scrollPane;
    }
}
