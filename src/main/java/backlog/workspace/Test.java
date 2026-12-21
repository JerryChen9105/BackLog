package backlog.workspace;

import backlog.workspace.composition_factory.service_composition.AppServiceComposition;
import backlog.workspace.composition_factory.service_composition.IServiceComposition;
import backlog.workspace.message_service.MessagePersistence;
import backlog.workspace.message_service.MessageService;

public class Test {

    public static void main(String[] args) {

        String path = "src/main/resources/message.properties";

        IServiceComposition serviceComposition = new AppServiceComposition(path);

        MessageService messageService = serviceComposition.getMessageService();

        MessagePersistence messagePersistence = serviceComposition.getMessagePersistence();



        messagePersistence.load();

        System.out.println(messageService.findAll());

        messagePersistence.save();
    }

}
