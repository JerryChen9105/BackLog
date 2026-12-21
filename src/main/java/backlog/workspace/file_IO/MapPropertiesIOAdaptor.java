package backlog.workspace.file_IO;

import java.io.IOException;
import java.util.Map;
import java.util.Properties;

public class MapPropertiesIOAdaptor implements IFileIO<Properties, Map<Long, String>> {

    private final IFileIO<Properties, Properties> propertiesIO;

    public MapPropertiesIOAdaptor(IFileIO<Properties, Properties> propertiesIO) {
        this.propertiesIO = propertiesIO;
    }

    @Override
    public Properties downloadFrom(String path) throws IOException {
        return propertiesIO.downloadFrom(path);
    }

    @Override
    public void saveTo(String path, Map<Long, String> obj) throws IOException {
        var variable = new Properties();
        obj.forEach((id, msg) -> variable.setProperty(id.toString(), msg));
        propertiesIO.saveTo(path, variable);
    }

}
