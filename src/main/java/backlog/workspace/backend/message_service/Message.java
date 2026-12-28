package backlog.workspace.backend.message_service;

public record Message(long id, String content) {

    @Override
    public String toString() {
        return "<" + id + ": " + content + ">";
    }
}
