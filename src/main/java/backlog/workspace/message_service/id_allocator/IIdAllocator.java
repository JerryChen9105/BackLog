package backlog.workspace.message_service.id_allocator;

public interface IIdAllocator {

    long nextAvailableId() throws IdAllocationException;

}
