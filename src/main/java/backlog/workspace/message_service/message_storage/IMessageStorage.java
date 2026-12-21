package backlog.workspace.message_service.message_storage;

import java.io.IOException;
import java.util.Map;

public interface IMessageStorage {

    Map<Long, String> load();

    boolean save(Map<Long, String> idMsgMap);


}
