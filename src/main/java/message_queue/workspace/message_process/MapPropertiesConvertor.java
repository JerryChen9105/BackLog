package message_queue.workspace.message_process;

import message_queue.workspace.properties_io.PropertiesGetter;
import message_queue.workspace.properties_io.PropertiesIO;
import message_queue.workspace.properties_io.PropertiesUpdater;

import java.util.Map;
import java.util.Properties;

public class MapPropertiesConvertor {

    public static void mapToProperties(Map<Long, String> map) {
        PropertiesIO.load();
        Properties prop = PropertiesGetter.getProp();

        prop.forEach((id, str) -> {
            if (id.equals("LAST_SAVED")) return;
            if (id.equals("RECORD_NUM")) return;
            if (id.equals("LOADED_CACHE")) return;
            if (map.get(Long.parseLong(id.toString())) != null) return;
            PropertiesUpdater.delete(id + "");
        });

        map.forEach((id, str) -> {
            if (!prop.getProperty(id + "").isEmpty()) return;
            PropertiesUpdater.update(id + "", str);
        });

        PropertiesIO.save();
    }

}
