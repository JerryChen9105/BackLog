package backlog.workspace.backend.message_service.message_storage;

import java.util.Map;

public interface IMessageStorage {

    Map<Long, String> load() throws MessageStorageException;

    void save(Map<Long, String> idMsgMap) throws MessageStorageException;


}
