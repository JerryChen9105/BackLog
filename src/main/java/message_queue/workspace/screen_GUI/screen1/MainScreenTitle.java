package message_queue.workspace.screen_GUI.screen1;

import javafx.scene.Node;
import javafx.scene.text.Text;
import message_queue.workspace.screen_GUI.GUI_interface.INode;

public class MainScreenTitle implements INode {

    private final Text title;

    public MainScreenTitle() {
        title = new Text("Message Queue");
    }

    @Override
    public Node node() {
        return title;
    }
}
