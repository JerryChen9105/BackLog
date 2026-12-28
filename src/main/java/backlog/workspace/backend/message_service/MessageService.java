package backlog.workspace.backend.message_service;

import backlog.workspace.backend.message_service.id_allocator.IIdAllocator;
import backlog.workspace.backend.message_service.message_repository.IMessageRepository;

import java.util.ArrayList;
import java.util.List;

public final class MessageService implements IMessageQuery, IMessageCommand {

    private final IMessageRepository repository;
    private final IIdAllocator allocator;

    public MessageService(IMessageRepository repository,
                          IIdAllocator allocator) {
        this.repository = repository;
        this.allocator = allocator;
    }

    @Override
    public long add(String msg) throws ServiceRequestException {
        try {
            long id = allocator.nextAvailableId();
            repository.addById(id, msg);
            return id;
        } catch (Exception e) {
            throw new ServiceRequestException(e.getMessage());
        }
    }

    @Override
    public String remove(long id) throws ServiceRequestException {
        return repository.popById(id).orElseThrow(() -> new ServiceRequestException("id does not exist"));
    }

    @Override
    public List<Message> findAll() {
        var list = new ArrayList<Message>();
        repository.getAllRecords().forEach((k, v) -> list.add(new Message(k, v)));
        return list;
    }

}
