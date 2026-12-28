package backlog.workspace.app.arguments;

import backlog.workspace.backend.message_service.*;
import backlog.workspace.database.file_IO.IO_adaptor.PropertiesMapIOAdaptor;
import backlog.workspace.database.file_IO.PropertiesIO;
import backlog.workspace.backend.message_service.id_allocator.IIdAllocator;
import backlog.workspace.backend.message_service.id_allocator.RandomIdAllocator;
import backlog.workspace.backend.message_service.id_generator.RandomIdGenerator;
import backlog.workspace.backend.message_service.message_repository.IMessageRepository;
import backlog.workspace.backend.message_service.message_repository.PropertiesMessageRepository;
import backlog.workspace.backend.message_service.message_storage.IMessageStorage;
import backlog.workspace.backend.message_service.message_storage.PropertiesMessageStorage;

import java.security.SecureRandom;

public class BackLogArguments extends ApplicationArguments {

    private final IMessageRepository repository;
    private final IMessageStorage storage;
    private final IIdAllocator idAllocator;

    public BackLogArguments(String path) {
        this.repository = new PropertiesMessageRepository();

        var adaptor = new PropertiesMapIOAdaptor(new PropertiesIO());
        this.storage = new PropertiesMessageStorage(path, adaptor);

        var idGenerator = new RandomIdGenerator(new SecureRandom());
        this.idAllocator = new RandomIdAllocator(idGenerator, repository, 10);
    }

    @Override
    public IMessageCommand getMessageCommand() {
        return new MessageService(repository, idAllocator);
    }

    @Override
    public IMessageQuery getMessageQuery() {
        return new MessageService(repository, idAllocator);
    }

    @Override
    public IMessagePersistencePort getPersistencePort() {
        return new MessagePersistence(repository, storage);
    }

}
