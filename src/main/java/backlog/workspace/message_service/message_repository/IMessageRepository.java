package backlog.workspace.message_service.message_repository;

import java.util.Map;

public interface IMessageRepository {

    String retrieveMessage(long id);

    String popMessage(long id);

    void pushMessage(long id, String msg);

    Map<Long, String> getAllRecords();

}
