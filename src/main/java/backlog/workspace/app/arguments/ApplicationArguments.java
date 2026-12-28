package backlog.workspace.app.arguments;

import backlog.workspace.backend.message_service.IMessageCommand;
import backlog.workspace.backend.message_service.IMessagePersistencePort;
import backlog.workspace.backend.message_service.IMessageQuery;

public abstract class ApplicationArguments {

    public abstract IMessageCommand getMessageCommand();
    public abstract IMessageQuery getMessageQuery();
    public abstract IMessagePersistencePort getPersistencePort();

}
