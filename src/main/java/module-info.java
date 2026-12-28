module MessageQueue.main {

    requires javafx.graphics;
    requires java.desktop;
    requires javafx.controls;

    exports backlog.workspace to javafx.graphics;
    exports backlog.workspace.backend.message_service to javafx.graphics;
    exports backlog.workspace.backend.message_service.id_generator to javafx.graphics;
    exports backlog.workspace.backend.message_service.message_repository to javafx.graphics;
    exports backlog.workspace.database.file_IO to javafx.graphics;
    exports backlog.workspace.backend.message_service.message_storage to javafx.graphics;
    exports backlog.workspace.backend.message_service.id_allocator to javafx.graphics;
    exports backlog.workspace.database.file_IO.IO_adaptor to javafx.graphics;

}