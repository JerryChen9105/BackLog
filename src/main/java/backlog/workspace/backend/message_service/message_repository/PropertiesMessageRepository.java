package backlog.workspace.backend.message_service.message_repository;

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
    public Optional<String> findById(long id) {
        return Optional.ofNullable(idMap.get(id));
    }

    @Override
    public Optional<String> popById(long id) {
        var msg = findById(id);
        idMap.remove(id);
        return msg;
    }

    @Override
    public void addById(long id, String msg) {
        idMap.put(id, msg);
    }

    @Override
    public boolean existsById(long id) {
        return idMap.containsKey(id);
    }

    @Override
    public Map<Long, String> getAllRecords() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(idMap));
    }

    @Override
    public void replaceAllRecords(Map<Long, String> messages) {
        idMap.clear();
        messages.forEach(this::addById);
    }

}
