package message_queue.workspace.screen_GUI.screen2;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import message_queue.workspace.screen_GUI.GUI_interface.IButton;
import message_queue.workspace.screen_GUI.GUI_interface.INode;

public class ConfirmButton implements INode, IButton {

    private final Button btn;

    public ConfirmButton() {
        btn = new Button("confirm");
    }

    @Override
    public void setText(String str) {
        btn.setText(str);
    }

    @Override
    public void setOnAction(EventHandler<ActionEvent> value) {
        btn.setOnAction(value);
    }

    @Override
    public Node node() {
        return btn;
    }
}