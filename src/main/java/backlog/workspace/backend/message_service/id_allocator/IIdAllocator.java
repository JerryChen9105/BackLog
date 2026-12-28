package backlog.workspace.backend.message_service.id_allocator;

public interface IIdAllocator {

    long nextAvailableId() throws IdAllocationException;

}
