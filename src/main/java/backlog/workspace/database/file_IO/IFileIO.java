package backlog.workspace.database.file_IO;

import java.io.IOException;
import java.util.Properties;

public interface IFileIO<T, V> {
    T downloadFrom(String path) throws IOException ;

    void saveTo(String path, V obj) throws IOException;
}
