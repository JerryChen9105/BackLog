package message_queue.workspace.properties_io;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Properties;
import java.util.Random;


public final class PropertiesUpdater extends PropertiesIO {

    private PropertiesUpdater() {
        super();
    }

    public static void update(String key, String value) {
        prop.setProperty(key, value);
    }

    public static void delete(String key) {
        prop.remove(key);
    }

}
