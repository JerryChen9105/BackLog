package backlog.workspace.backend.message_service;

public interface IMessageCommand {

    long add(String content) throws ServiceRequestException;
    String remove(long id) throws ServiceRequestException;


}
