package backlog.workspace.message_service;

public class ServiceRequestException extends RuntimeException {
    public ServiceRequestException(String message) {
        super(message);
    }
}
