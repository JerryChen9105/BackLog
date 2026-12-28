package backlog.workspace.backend.message_service.id_allocator;

import backlog.workspace.backend.message_service.id_generator.IIdGenerator;
import backlog.workspace.backend.message_service.id_generator.IdGenerationException;
import backlog.workspace.backend.message_service.message_repository.IMessageRepository;

public class RandomIdAllocator implements IIdAllocator {

    private final IIdGenerator generator;
    private final IMessageRepository repository;
    private final int maxAttempts;

    public RandomIdAllocator(IIdGenerator generator,
                             IMessageRepository repository,
                             int maxAttempts) {
        this.generator = generator;
        this.repository = repository;
        this.maxAttempts = maxAttempts;
    }

    @Override
    public long nextAvailableId() throws IdAllocationException {
        for (int i = 0; i < maxAttempts; i++) {
            try {
                long id = generator.nextId();
                if (!repository.existsById(id)) return id;
            } catch (IdGenerationException _) {}
        }
        throw new IdAllocationException("Unable to allocate a unique message id");
    }
}
