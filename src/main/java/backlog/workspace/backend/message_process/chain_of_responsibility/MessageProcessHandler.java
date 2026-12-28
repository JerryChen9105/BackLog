package backlog.workspace.backend.message_process.chain_of_responsibility;

import java.util.Stack;

public abstract class MessageProcessHandler {

    protected MessageProcessHandler nextHandler;

    public MessageProcessHandler(MessageProcessHandler handler) {
        this.nextHandler = handler;
    }

    public void setNextHandler(MessageProcessHandler handler) {
        this.nextHandler = handler;
    }

    public abstract String process(String msg);

    public static MessageProcessHandler configHandler(MessageProcessHandler... handlers) {
        MessageProcessHandler handler = null, last = null;
        for (int i = handlers.length - 1; i >= 0; i--) {
            handler = handlers[i];
            handler.setNextHandler(last);
            last = handler;
        }
        return handler;
    }

    public static MessageProcessHandler configHandler(Stack<MessageProcessHandler> stack) {
        if (stack.isEmpty()) return null;

        MessageProcessHandler handler = null, last = null;
        do {
            handler = stack.pop();
            handler.setNextHandler(last);
            last = handler;
        } while (!stack.isEmpty());
        return handler;
    }

}
