package backlog.workspace.app.controller;

import backlog.workspace.app.composition.screen_composition.screen1.IScreen1Composition;
import backlog.workspace.backend.message_service.IMessageCommand;
import backlog.workspace.backend.message_service.IMessagePersistencePort;
import backlog.workspace.backend.message_service.IMessageQuery;
import backlog.workspace.backend.message_service.ServiceRequestException;
import backlog.workspace.desktop.screen_GUI.message_block.IMessageBlock;
import backlog.workspace.desktop.screen_GUI.message_block.MessageBlock1;
import backlog.workspace.desktop.screen_GUI.screen_scrollpane.IScrollPane;
import backlog.workspace.desktop.screen_manage.ScreenManager;
import backlog.workspace.desktop.screen_manage.ScreenType;

public class Screen1Controller implements IScreenController {

    private final IScreen1Composition composition;
    private final IMessageCommand command;
    private final IMessageQuery query;
    private final IMessagePersistencePort persistence;
    private final ScreenManager manager;

    public Screen1Controller(IScreen1Composition composition,
                             IMessageCommand command,
                             IMessageQuery query,
                             IMessagePersistencePort persistence,
                             ScreenManager manager) {
        this.composition = composition;
        this.command = command;
        this.query = query;
        this.persistence = persistence;
        this.manager = manager;
    }

    @Override
    public void setControl() {
        composition.setAddMsgBtnAction(this::addMsgAction);
        composition.setRefreshMsgBtnAction(this::refreshMsgAction);
    }

    private void addMsgAction() {
        manager.switchTo(ScreenType.screen2);
    }

    private void refreshMsgAction(IScrollPane<IMessageBlock> iScrollPane) {
        persistence.load();
        var list = iScrollPane.getAllNodes();
        var listIsEmpty = list.isEmpty();

        if (!listIsEmpty) iScrollPane.clearAllNodes();
        query.findAll().forEach(msg -> iScrollPane.addNode(
                new MessageBlock1(msg.id(), msg.content())
        ));
        if (listIsEmpty) return;

        list.forEach(msgBlock -> {
            if (!msgBlock.isSelected()) return;
            try {
                var id = msgBlock.getId();
                command.remove(id);
                iScrollPane.removeNode(id + "");
            } catch (ServiceRequestException _) {}
        });
        persistence.save();
    }

}
