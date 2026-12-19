package backlog.workspace.properties_io;


public final class PropertiesUpdater extends PropertiesIO {

    private PropertiesUpdater() {
        super();
    }

    public static void update(String key, String value) {
        prop.setProperty(key, value);
    }

    public static void delete(String key) {
        prop.remove(key);
    }

}
