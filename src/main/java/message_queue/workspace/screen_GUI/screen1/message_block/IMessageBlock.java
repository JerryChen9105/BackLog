package message_queue.workspace.screen_GUI.screen1.message_block;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import message_queue.workspace.screen_GUI.GUI_interface.INode;

public interface IMessageBlock extends INode {

    public long getId();
    public void setOnSelected(EventHandler<ActionEvent> value);

}
