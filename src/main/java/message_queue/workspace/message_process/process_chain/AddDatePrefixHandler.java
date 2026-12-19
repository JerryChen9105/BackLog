package message_queue.workspace.message_process.process_chain;

import java.time.LocalDate;

public class AddDatePrefixHandler extends MessageProcessHandler {

    private LocalDate date;

    public AddDatePrefixHandler(MessageProcessHandler handler, LocalDate date) {
        super(handler);
        this.date = date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String process(String msg) {
        msg = "$" + date + msg;
        if (nextHandler == null) return msg;
        return nextHandler.process(msg);
    }

}
