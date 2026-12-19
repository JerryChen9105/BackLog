package backlog.workspace.properties_io;

import java.util.Properties;

public final class PropertiesGetter extends PropertiesIO {

    private PropertiesGetter() {
        super();
    }

    public static Properties getProp() {
        return prop;
    }

}
