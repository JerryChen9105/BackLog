package message_queue.workspace.screen_manage;

import javafx.scene.Node;

public interface IScreenStatus {

    void show();
    void hide();
    void refresh();
    Node getRoot();

}
