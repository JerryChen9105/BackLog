package backlog.workspace.desktop.screen_GUI.screen_button;

import backlog.workspace.desktop.screen_GUI.INode;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;

public class ScreenButton1 implements IScreenButton {

    private final Button btn;

    public ScreenButton1(String str) {
        btn = new Button(str);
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
