package backlog.workspace.message_process.functional_interface;

@FunctionalInterface
public interface IMessageProcessor {

    String process(String message);

}
