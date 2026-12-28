package backlog.workspace.backend.message_process.chain_of_responsibility;

public class TagHeadHandler extends MessageProcessHandler {

    public TagHeadHandler(MessageProcessHandler handler) {
        super(handler);
    }

    @Override
    public String process(String msg) {
        msg = ":\n" + msg;
        if (nextHandler == null) return msg;
        return nextHandler.process(msg);
    }
}
