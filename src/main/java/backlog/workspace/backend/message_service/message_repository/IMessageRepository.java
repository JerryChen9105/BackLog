package backlog.workspace.backend.message_service.message_repository;

import java.util.Map;
import java.util.Optional;

public interface IMessageRepository {

    Optional<String> findById(long id);

    Optional<String> popById(long id);

    void addById(long id, String msg);

    boolean existsById(long id);

    Map<Long, String> getAllRecords();

    void replaceAllRecords(Map<Long, String> messages);

}
