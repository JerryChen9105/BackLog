package message_queue.workspace.message_process.process_chain;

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
