package backlog.workspace.message_service.message_repository;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class PropertiesMessageRepository implements IMessageRepository {

    private final LinkedHashMap<Long, String> idMap;


    public PropertiesMessageRepository() {
        idMap = new LinkedHashMap<>();
    }

    @Override
    public String retrieveMessage(long id) {
        return idMap.get(id);
    }

    @Override
    public String popMessage(long id) {
        String msg = retrieveMessage(id);
        idMap.remove(id);
        return msg;
    }

    @Override
    public void pushMessage(long id, String msg) {
        idMap.put(id, msg);
    }

    @Override
    public Map<Long, String> getAllRecords() {
        return Collections.unmodifiableMap(idMap);
    }
}
