package backlog.workspace.message_service;

import backlog.workspace.message_service.id_generator.IIdGenerator;
import backlog.workspace.message_service.id_generator.IdGenerationException;
import backlog.workspace.message_service.message_repository.IMessageRepository;
import backlog.workspace.message_service.message_storage.IMessageStorage;

import java.util.Map;

public final class MessageService {

    private final IIdGenerator generator;
    private final IMessageRepository repository;
    private final IMessageStorage storage;

    public MessageService(IIdGenerator generator,
                          IMessageRepository repository,
                          IMessageStorage storage) {
        this.generator = generator;
        this.repository = repository;
        this.storage = storage;
    }

    public long add(String msg) {
        long id = 0L;
        int count = 0;
        String retrieved = null;
        do {
            try {
                id = generator.nextId();
                retrieved = repository.retrieveMessage(id);
                count++;
            } catch (IdGenerationException e) {
                return 0L;
            }
        } while (retrieved != null && count <= 10);
        if (retrieved != null) return 0L;

        repository.pushMessage(id, msg);
        return id;
    }

    public String remove(long id) {
        return repository.popMessage(id);
    }

    public Map<Long, String> findAll() {
        return repository.getAllRecords();
    }

    public boolean load() {
        var variable = storage.load();
        if (variable == null) return false;

        variable.forEach(repository::pushMessage);
        return true;
    }

    public boolean save() {
        return storage.save(repository.getAllRecords());
    }

}
