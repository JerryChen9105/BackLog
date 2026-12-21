package backlog.workspace.message_service;

import backlog.workspace.message_service.id_allocator.IIdAllocator;
import backlog.workspace.message_service.message_repository.IMessageRepository;

import java.util.Map;

public final class MessageService {

    private final IMessageRepository repository;
    private final IIdAllocator allocator;

    public MessageService(IMessageRepository repository,
                          IIdAllocator allocator) {
        this.repository = repository;
        this.allocator = allocator;
    }

    public long add(String msg) throws ServiceRequestException {
        try {
            long id = allocator.nextAvailableId();
            repository.pushMessage(id, msg);
            return id;
        } catch (Exception e) {
            throw new ServiceRequestException(e.getMessage());
        }
    }

    public String remove(long id) {
        return repository.popMessage(id).orElse(null);
    }

    public Map<Long, String> findAll() {
        return repository.getAllRecords();
    }

}
