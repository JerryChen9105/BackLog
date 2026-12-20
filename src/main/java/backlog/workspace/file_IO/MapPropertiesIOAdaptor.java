package backlog.workspace.file_IO;

import java.util.Map;
import java.util.Properties;

public class MapPropertiesIOAdaptor implements IFileIO<Properties, Map<Long, String>> {

    private final IFileIO<Properties, Properties> propertiesIO;

    public  MapPropertiesIOAdaptor(IFileIO<Properties, Properties> propertiesIO) {
        this.propertiesIO = propertiesIO;
    }

    @Override
    public Properties downloadFrom(String path) {
        return propertiesIO.downloadFrom(path);
    }

    @Override
    public boolean saveTo(String path, Map<Long, String> obj) {
        Properties prop = new Properties();
        obj.forEach((id, msg) -> {
            prop.setProperty(id.toString(), msg);
        });
        return propertiesIO.saveTo(path, prop);
    }

}
