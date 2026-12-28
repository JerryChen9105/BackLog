package backlog.workspace.desktop.screen_GUI.screen_button;

import backlog.workspace.desktop.screen_GUI.INode;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public interface IScreenButton extends INode {

    void setOnAction(EventHandler<ActionEvent> value);

}
