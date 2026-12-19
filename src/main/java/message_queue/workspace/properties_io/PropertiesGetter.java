package message_queue.workspace.properties_io;

import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class PropertiesGetter extends PropertiesIO {

    private PropertiesGetter() {
        super();
    }

    public static Properties getProp() {
        return prop;
    }

}
