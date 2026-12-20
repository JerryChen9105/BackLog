package backlog.workspace.screen_GUI.screen1;

import backlog.workspace.screen_GUI.GUI_interface.IActionSource;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import backlog.workspace.screen_GUI.GUI_interface.INode;

public class RefreshScreenButton implements INode, IActionSource {

    private final Button btn;

    public RefreshScreenButton() {
        btn = new Button("refresh");
    }

    @Override
    public Node node() {
        return btn;
    }

    @Override
    public void setOnAction(EventHandler<ActionEvent> value) {
        btn.setOnAction(value);
    }
}
