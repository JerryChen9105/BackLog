module MessageQueue.main {

    requires javafx.graphics;
    requires java.desktop;
    requires javafx.controls;

    exports message_queue.workspace to javafx.graphics;
    exports message_queue.workspace.properties_io to javafx.graphics;
    exports message_queue.workspace.message_process to javafx.graphics;

}