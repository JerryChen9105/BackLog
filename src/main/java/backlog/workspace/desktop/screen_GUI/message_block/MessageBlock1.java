package backlog.workspace.desktop.screen_GUI.message_block;

import backlog.workspace.desktop.screen_GUI.INode;
import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class MessageBlock1 implements INode, IMessageBlock {

    private final HBox msgBlock;
    private boolean selected = false;

    public MessageBlock1(long id, String msg) {
        var txt = new Text(msg);
        txt.setFont(Font.font(16));

        var checkBox = new CheckBox();
        checkBox.setSelected(false);
        checkBox.setOnAction(_ -> select());

        this.msgBlock = new HBox(
                50,
                txt,
                checkBox
        );
        this.msgBlock.setId(id + "");
    }

    @Override
    public Node node() {
        return msgBlock;
    }

    @Override
    public long getId() {
        return Long.parseLong(msgBlock.getId());
    }

    @Override
    public void select() {
        selected ^= true;
    }

    @Override
    public boolean isSelected() {
        return selected;
    }
}
