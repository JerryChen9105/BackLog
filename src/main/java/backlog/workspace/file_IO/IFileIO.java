package backlog.workspace.file_IO;

import java.util.Properties;

public interface IFileIO<T, V> {
    T downloadFrom(String path);

    boolean saveTo(String path, V obj);
}
