package message_queue.workspace.message_process;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.random.RandomGenerator;

public class UniqueIdAllocator {

    private final Map<Long, String> idMap;
    private RandomGenerator randomGenerator;

    public UniqueIdAllocator(RandomGenerator randomGenerator,
                             Properties properties) {
        this.randomGenerator = randomGenerator;
        idMap = new LinkedHashMap<>();

        properties.forEach((key, value) -> {
            if (key.equals("LAST_SAVED")) return;
            if (key.equals("RECORD_NUM")) return;
            if (key.equals("LOADED_CACHE")) return;
            idMap.put(Long.parseLong(key.toString()), value.toString());
        });
    }

    public String retrieveId(long id) {
        return idMap.get(id);
    }

    public long allocateId(String msg) {
        long id = 0L;
        int count = 0;
        do {
            id = randomGenerator.nextLong();
            count++;
        } while (id == 0L || idMap.containsKey(id) || count <= 10);
        if (idMap.containsKey(id)) return 0L;

        idMap.put(id, msg);
        return id;
    }

    public String popId(long id) {
        var temp = idMap.get(id);
        idMap.remove(id);
        return temp;
    }

    public Map<Long, String> getAllRecords() {
        return idMap;
    }

    public RandomGenerator getRandomGenerator() {
        return randomGenerator;
    }

    public void setRandomGenerator(RandomGenerator randomGenerator) {
        this.randomGenerator = randomGenerator;
    }
}
