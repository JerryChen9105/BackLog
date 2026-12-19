package message_queue.workspace.screen_GUI.screen1;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import message_queue.workspace.screen_GUI.GUI_interface.INode;
import message_queue.workspace.screen_GUI.GUI_interface.IButton;

public class RefreshScreenButton implements INode, IButton {

    private final Button btn;

    public RefreshScreenButton() {
        btn = new Button("refresh");
    }

    @Override
    public Node node() {
        return btn;
    }

    @Override
    public void setText(String str) {
        btn.setText(str);
    }

    @Override
    public void setOnAction(EventHandler<ActionEvent> value) {
        btn.setOnAction(value);
    }
}
