package backlog.workspace.database.file_IO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public final class PropertiesIO implements IFileIO<Properties, Properties> {

    @Override
    public Properties downloadFrom(String path) throws IOException {
        try (var in = new FileInputStream(path)) {
            var prop = new Properties();
            prop.load(in);
            return prop;
        } catch (IOException e) {
            throw new IOException("Error downloading properties file: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unknown Exception: " + e.getMessage());
        }
    }

    @Override
    public void saveTo(String path, Properties obj) throws IOException {
        try (var out = new FileOutputStream(path)) {
            obj.store(out, "Updated at runtime");
        } catch (IOException e) {
            throw new IOException("Error saving properties file: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Unknown Exception: " + e.getMessage());
        }
    }

}
