package backlog.workspace.backend.message_process.functional_interface;

@FunctionalInterface
public interface IMessageProcessor {

    String process(String message);

}
