package backlog.workspace.screen_GUI.GUI_interface;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public interface IActionSource {

    public void setOnAction(EventHandler<ActionEvent> value);

}
