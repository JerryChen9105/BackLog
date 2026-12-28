package backlog.workspace.app.controller;

import backlog.workspace.app.composition.screen_composition.screen2.IScreen2Composition;
import backlog.workspace.backend.message_service.IMessageCommand;
import backlog.workspace.backend.message_service.IMessagePersistencePort;
import backlog.workspace.backend.message_service.ServiceRequestException;
import backlog.workspace.desktop.screen_GUI.screen_textfield.ITextField;
import backlog.workspace.desktop.screen_manage.ScreenManager;
import backlog.workspace.desktop.screen_manage.ScreenType;

public class Screen2Controller implements IScreenController {

    private final IScreen2Composition composition;
    private final IMessageCommand command;
    private final IMessagePersistencePort persistence;
    private final ScreenManager manager;

    public Screen2Controller(IScreen2Composition composition,
                             IMessageCommand command,
                             IMessagePersistencePort persistence,
                             ScreenManager manager) {
        this.composition = composition;
        this.command = command;
        this.persistence = persistence;
        this.manager = manager;
    }

    @Override
    public void setControl() {
        composition.setCancelBtnAction(this::cancelAction);
        composition.setConfirmBtnAction(this::confirmAction);
    }

    private void cancelAction(ITextField iTextField) {
        iTextField.clear();
        manager.switchTo(ScreenType.screen1);
    }

    private void confirmAction(ITextField iTextField) {
        var msg = iTextField.getText();
        if (msg == null || msg.isEmpty()) {
            cancelAction(iTextField);
            return;
        }

        try {
            command.add(msg);
            persistence.save();
        } catch (ServiceRequestException e) {
            System.out.println(e.getMessage());
        } finally {
            cancelAction(iTextField);
        }
    }
}
