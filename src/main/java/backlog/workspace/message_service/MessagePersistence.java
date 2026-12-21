package backlog.workspace.message_service;

import backlog.workspace.message_service.id_allocator.IIdAllocator;
import backlog.workspace.message_service.message_repository.IMessageRepository;
import backlog.workspace.message_service.message_storage.IMessageStorage;
import backlog.workspace.message_service.message_storage.MessageStorageException;

public final class MessagePersistence {

    private final IMessageRepository repository;
    private final IMessageStorage storage;

    public MessagePersistence(IMessageRepository repository,
                              IMessageStorage storage) {
        this.repository = repository;
        this.storage = storage;
    }

    public void load() throws ServiceRequestException {
        try {
            var variable = storage.load();
            variable.forEach(repository::pushMessage);
        } catch (Exception e) {
            throw new ServiceRequestException(e.getMessage());
        }
    }

    public void save() throws ServiceRequestException {
        try {
            storage.save(repository.getAllRecords());
        } catch (Exception e) {
            throw new ServiceRequestException(e.getMessage());
        }
    }


}
