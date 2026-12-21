package backlog.workspace.message_service.message_repository;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class PropertiesMessageRepository implements IMessageRepository {

    private final LinkedHashMap<Long, String> idMap;


    public PropertiesMessageRepository() {
        idMap = new LinkedHashMap<>();
    }

    @Override
    public Optional<String> retrieveMessage(long id) {
        return Optional.of(idMap.get(id));
    }

    @Override
    public Optional<String> popMessage(long id) {
        var msg = retrieveMessage(id);
        idMap.remove(id);
        return msg;
    }

    @Override
    public void pushMessage(long id, String msg) {
        idMap.put(id, msg);
    }

    @Override
    public boolean isIdExisted(long id) {
        return retrieveMessage(id).isPresent() || retrieveMessage(id).isEmpty();
    }

    @Override
    public Map<Long, String> getAllRecords() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(idMap));
    }
}
