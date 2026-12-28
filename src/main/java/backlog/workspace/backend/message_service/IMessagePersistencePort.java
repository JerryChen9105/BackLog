package backlog.workspace.backend.message_service;

public interface IMessagePersistencePort {

    void load() throws ServiceRequestException;
    void save() throws ServiceRequestException;

}
