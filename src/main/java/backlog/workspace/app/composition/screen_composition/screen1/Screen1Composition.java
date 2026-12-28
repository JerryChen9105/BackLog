package backlog.workspace.app.composition.screen_composition.screen1;

import backlog.workspace.desktop.screen_GUI.message_block.IMessageBlock;
import backlog.workspace.desktop.screen_GUI.screen_button.IScreenButton;
import backlog.workspace.desktop.screen_GUI.screen_button.ScreenButton1;
import backlog.workspace.desktop.screen_GUI.screen_scrollpane.IScrollPane;
import backlog.workspace.desktop.screen_GUI.screen_scrollpane.MessagesScrollPane;
import backlog.workspace.desktop.screen_GUI.screen_title.ScreenTitle1;
import backlog.workspace.desktop.screen_manage.screen_status.IScreenStatus;
import backlog.workspace.desktop.screen_manage.screen_status.ScreenVBox1;

import java.util.function.Consumer;

public class Screen1Composition implements IScreen1Composition {

    private final IScreenButton addMsgBtn;
    private final IScrollPane<IMessageBlock> msgScrollPane;
    private final IScreenButton refreshMsgBtn;

    private final IScreenStatus screen1;


    public Screen1Composition() {
        var mainTitle = new ScreenTitle1("Back Log");
        this.addMsgBtn = new ScreenButton1("add message");
        this.msgScrollPane = new MessagesScrollPane();
        this.refreshMsgBtn = new ScreenButton1("refresh");

        this.screen1 = new ScreenVBox1(
                10,
                mainTitle.node(),
                addMsgBtn.node(),
                refreshMsgBtn.node(),
                msgScrollPane.node()
        );
    }

    @Override
    public IScreenStatus getScreen() {
        return screen1;
    }

    @Override
    public void setAddMsgBtnAction(Runnable action) {
        addMsgBtn.setOnAction(_ -> action.run());
    }

    @Override
    public void setRefreshMsgBtnAction(Consumer<IScrollPane<IMessageBlock>> action) {
        refreshMsgBtn.setOnAction(_ -> action.accept(msgScrollPane));
    }

}
