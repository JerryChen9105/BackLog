package backlog.workspace.backend.message_process.functional_interface;

import java.time.LocalDate;
import java.time.LocalTime;

public final class MessageProcessors {

    public static IMessageProcessor compose(IMessageProcessor... processors) {
        return message -> {
            var result = message;
            for (IMessageProcessor processor : processors)
                result = processor.process(result);
            return result;
        };
    }

    public static IMessageProcessor addDatePrefix(LocalDate date) {
        return message -> "$" + date + message;
    }

    public static IMessageProcessor addTimePrefix(LocalTime time) {
        return message -> "$" + time + message;
    }

    public static IMessageProcessor addTagHead() {
        return message -> ":\n" + message;
    }
}

