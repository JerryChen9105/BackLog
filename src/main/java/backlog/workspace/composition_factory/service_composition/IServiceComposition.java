package backlog.workspace.composition_factory.service_composition;

import backlog.workspace.message_service.MessagePersistence;
import backlog.workspace.message_service.MessageService;

public interface IServiceComposition {

    MessageService getMessageService();

    MessagePersistence getMessagePersistence();

}
