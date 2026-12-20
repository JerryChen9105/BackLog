package backlog.workspace.screen_GUI.screen2;

import backlog.workspace.screen_GUI.GUI_interface.IActionSource;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import backlog.workspace.screen_GUI.GUI_interface.INode;

public class ConfirmButton implements INode, IActionSource {

    private final Button btn;

    public ConfirmButton() {
        btn = new Button("confirm");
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