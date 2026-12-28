package backlog.workspace.backend.message_process.chain_of_responsibility;

import java.time.LocalTime;

public class AddTimePrefixHandler extends MessageProcessHandler {

    private LocalTime time;

    public AddTimePrefixHandler(MessageProcessHandler handler, LocalTime time) {
        super(handler);
        this.time = time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    @Override
    public String process(String msg) {
        msg = "$" + time + msg;
        if (nextHandler == null) return msg;
        return nextHandler.process(msg);
    }
}
