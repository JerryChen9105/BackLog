package backlog.workspace.backend.message_service.id_allocator;

public class IdAllocationException extends RuntimeException {
    public IdAllocationException(String message) {
        super(message);
    }
}
