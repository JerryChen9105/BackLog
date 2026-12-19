package message_queue.workspace.screen_GUI.GUI_interface;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public interface IButton {

    void setText(String str);
    void setOnAction(EventHandler<ActionEvent> value);

}
