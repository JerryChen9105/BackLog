module MessageQueue.main {

    requires javafx.graphics;
    requires java.desktop;
    requires javafx.controls;

    exports backlog.workspace to javafx.graphics;
    exports backlog.workspace.properties_io to javafx.graphics;
    exports backlog.workspace.message_process to javafx.graphics;

}