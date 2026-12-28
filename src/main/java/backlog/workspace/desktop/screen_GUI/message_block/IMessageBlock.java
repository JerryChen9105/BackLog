package backlog.workspace.desktop.screen_GUI.message_block;

import backlog.workspace.desktop.screen_GUI.INode;

public interface IMessageBlock extends INode {

    public long getId();
    public void select();
    public boolean isSelected();

}
