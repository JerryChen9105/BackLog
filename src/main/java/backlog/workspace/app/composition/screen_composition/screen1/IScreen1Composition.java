package backlog.workspace.app.composition.screen_composition.screen1;

import backlog.workspace.app.composition.screen_composition.IScreenComposition;
import backlog.workspace.desktop.screen_GUI.message_block.IMessageBlock;
import backlog.workspace.desktop.screen_GUI.screen_scrollpane.IScrollPane;

import java.util.function.Consumer;

public interface IScreen1Composition extends IScreenComposition {
    void setAddMsgBtnAction(Runnable action);

    void setRefreshMsgBtnAction(Consumer<IScrollPane<IMessageBlock>> action);
}
