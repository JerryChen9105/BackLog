package backlog.workspace.backend.message_service;

import backlog.workspace.backend.message_service.message_repository.IMessageRepository;
import backlog.workspace.backend.message_service.message_storage.IMessageStorage;

public final class MessagePersistence implements IMessagePersistencePort {

    private final IMessageRepository repository;
    private final IMessageStorage storage;

    public MessagePersistence(IMessageRepository repository,
                              IMessageStorage storage) {
        this.repository = repository;
        this.storage = storage;
    }

    @Override
    public void load() throws ServiceRequestException {
        try {
            repository.replaceAllRecords(storage.load());
        } catch (Exception e) {
            throw new ServiceRequestException(e.getMessage());
        }
    }

    @Override
    public void save() throws ServiceRequestException {
        try {
            storage.save(repository.getAllRecords());
        } catch (Exception e) {
            throw new ServiceRequestException(e.getMessage());
        }
    }


}
