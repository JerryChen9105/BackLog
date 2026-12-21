package backlog.workspace.composition_factory.service_composition;

import backlog.workspace.file_IO.IO_adaptor.PropertiesMapIOAdaptor;
import backlog.workspace.file_IO.PropertiesIO;
import backlog.workspace.message_service.MessagePersistence;
import backlog.workspace.message_service.MessageService;
import backlog.workspace.message_service.id_allocator.IIdAllocator;
import backlog.workspace.message_service.id_allocator.RandomIdAllocator;
import backlog.workspace.message_service.id_generator.RandomIdGenerator;
import backlog.workspace.message_service.message_repository.IMessageRepository;
import backlog.workspace.message_service.message_repository.PropertiesMessageRepository;
import backlog.workspace.message_service.message_storage.IMessageStorage;
import backlog.workspace.message_service.message_storage.PropertiesMessageStorage;

import java.security.SecureRandom;

public class AppServiceComposition implements IServiceComposition {

    private final IMessageRepository repository;
    private final IMessageStorage storage;
    private final IIdAllocator idAllocator;

    public AppServiceComposition(String path) {
        this.repository = new PropertiesMessageRepository();

        var adaptor = new PropertiesMapIOAdaptor(new PropertiesIO());
        this.storage = new PropertiesMessageStorage(path, adaptor);

        var idGenerator = new RandomIdGenerator(new SecureRandom());
        this.idAllocator = new RandomIdAllocator(idGenerator, repository, 10);
    }

    @Override
    public MessageService getMessageService() {
        return new MessageService(repository, idAllocator);
    }

    @Override
    public MessagePersistence getMessagePersistence() {
        return new MessagePersistence(repository, storage);
    }
}
