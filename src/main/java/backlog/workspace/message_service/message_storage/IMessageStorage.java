package backlog.workspace.message_service.message_storage;

import java.io.IOException;
import java.util.Map;

public interface IMessageStorage {

    Map<Long, String> load() throws MessageStorageException;

    void save(Map<Long, String> idMsgMap) throws MessageStorageException;


}
