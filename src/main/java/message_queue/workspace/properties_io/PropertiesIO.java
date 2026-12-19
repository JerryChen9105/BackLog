package message_queue.workspace.properties_io;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Properties;

public abstract class PropertiesIO {

    protected static final Properties prop = new Properties();
    protected static String path = "";

    protected PropertiesIO() {}

    public static void setPath(String pathStr) {
        path = pathStr;
        PropertiesUpdater.update("LOADED_CACHE", "0");
    }

    public static boolean load() {
        try (FileInputStream in = new FileInputStream(path)) {
            prop.load(in);
            PropertiesUpdater.update("LOADED_CACHE", "1");
            return true;
        } catch (Exception e) {
            System.out.println("Error loading properties file: " + e.getMessage());
        }
        return false;
    }

    public static void drop() {
        prop.clear();
        PropertiesUpdater.update("LOADED_CACHE", "0");
    }

    public static boolean save() {
        try (FileOutputStream out = new FileOutputStream(path)) {
            int count = -1;
            if ("0".equals(prop.getProperty("LOADED_CACHE"))) count = prop.size() - 1;
            else count = prop.size() - 3;

            PropertiesUpdater.delete("LOADED_CACHE");
            PropertiesUpdater.update("RECORD_NUM", count + "");
            PropertiesUpdater.update("LAST_SAVED", LocalDateTime.now().toString());
            prop.store(out, "Updated at runtime");
            return true;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

}
