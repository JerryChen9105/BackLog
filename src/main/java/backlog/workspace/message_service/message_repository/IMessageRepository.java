package backlog.workspace.message_service.message_repository;

import java.util.Map;
import java.util.Optional;

public interface IMessageRepository {

    Optional<String> retrieveMessage(long id);

    Optional<String> popMessage(long id);

    void pushMessage(long id, String msg);

    boolean isIdExisted(long id);

    Map<Long, String> getAllRecords();

}
