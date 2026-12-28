package backlog.workspace.desktop.screen_GUI.screen_scrollpane;

import backlog.workspace.desktop.screen_GUI.INode;

import java.util.List;

public interface IScrollPane<T extends INode> extends INode {
    void addNode(T block);

    void removeNode(String id);

    void clearAllNodes();

    List<T> getAllNodes();
}
