package backlog.workspace.message_service.message_storage;

import backlog.workspace.file_IO.IFileIO;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

public class PropertiesMessageStorage implements IMessageStorage {

    private final String pathStr;
    private final IFileIO<Properties, Map<Long, String>> propertiesMapIO;

    public PropertiesMessageStorage(String pathStr,
                                    IFileIO<Properties, Map<Long, String>> propertiesMapIO) {
        this.pathStr = pathStr;
        this.propertiesMapIO = propertiesMapIO;
    }

    @Override
    public Map<Long, String> load() {
        try {
            var variable = propertiesMapIO.downloadFrom(pathStr);
            Map<Long, String> map = new LinkedHashMap<>();
            variable.forEach((k, v) -> {
                try { map.put(Long.parseLong(k.toString()), v.toString()); }
                catch (NumberFormatException _) {}
            });
            return map;
        } catch (IOException e) {
            return null;
        }
    }

    @Override
    public boolean save(Map<Long, String> idMsgMap) {
        try {
            propertiesMapIO.saveTo(pathStr, idMsgMap);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

}
