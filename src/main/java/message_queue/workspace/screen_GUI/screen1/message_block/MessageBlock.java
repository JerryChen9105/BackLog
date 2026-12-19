package message_queue.workspace.screen_GUI.screen1.message_block;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import message_queue.workspace.screen_GUI.GUI_interface.INode;

public class MessageBlock implements IMessageBlock {

    private final long id;
    private final Text txt;
    private final CheckBox checkBox;
    private final HBox msgBlock;

    public MessageBlock(long id, String msg) {
        this.id = id;

        this.txt = new Text(msg);
        this.txt.setFont(Font.font(16));

        this.checkBox = new CheckBox();
        this.checkBox.setSelected(false);

        this.msgBlock = new HBox(30, txt, checkBox);
    }

    public long getId() {
        return id;
    }

    @Override
    public Node node() {
        return msgBlock;
    }

    @Override
    public void setOnSelected(EventHandler<ActionEvent> value) {
        checkBox.setOnAction(value);
    }
}
