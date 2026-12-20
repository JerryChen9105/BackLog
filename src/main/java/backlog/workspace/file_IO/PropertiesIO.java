package backlog.workspace.file_IO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

public final class PropertiesIO implements IFileIO<Properties, Properties> {

    @Override
    public Properties downloadFrom(String path) {
        try (var in = new FileInputStream(path)) {
            var prop = new Properties();
            prop.load(in);
            return prop;
        } catch (Exception e) {
            System.out.println("Error downloading properties file: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean saveTo(String path, Properties obj) {
        try (var out = new FileOutputStream(path)) {
            obj.store(out, "Updated at runtime");
            return true;
        } catch (Exception e) {
            System.out.println("Error saving properties file: " + e.getMessage());
        }
        return false;
    }

}
