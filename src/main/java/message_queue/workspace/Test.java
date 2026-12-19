package message_queue.workspace;


import message_queue.workspace.message_process.process_chain.AddDatePrefixHandler;
import message_queue.workspace.message_process.process_chain.AddTimePrefixHandler;
import message_queue.workspace.message_process.process_chain.MessageProcessHandler;
import message_queue.workspace.message_process.process_chain.TagHeadHandler;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Stack;

public class Test {

    public static void main(String[] args) throws InterruptedException {

        /*LocalDateTime dateTime = LocalDateTime.now();
        LocalDateTime timePinpoint = LocalDateTime.of(2026, 12, 14, 23, 33, 12);
        if (dateTime.isAfter(timePinpoint)) System.out.println(true);
        else System.out.println(true);


        TaskDisplayer displayer = new TaskDisplayer();

        LocalDateTime dt1 = LocalDateTime.now().plusSeconds(7);
        Task task1 = new Task(dt1, 1L, "task1");

        LocalDateTime dt2 = LocalDateTime.now().plusSeconds(15);
        Task task2 = new Task(dt2, 1L, "task1");

        LocalDateTime dt3 = LocalDateTime.now().plusSeconds(23);
        Task task3 = new Task(dt3, 1L, "task1");

        LocalDateTime dt4 = LocalDateTime.now().plusSeconds(31);
        Task task4 = new Task(dt4, 1L, "task1");


        displayer.addTask(task1, task2, task3, task4);


        long count = 0;
        while (count < 500) {
            LocalDateTime clock = LocalDateTime.now();
            System.out.println(clock);
            displayer.clearDueTask(clock);
            printMessages(displayer);
            Thread.sleep(100 * 10 * 4 - 2);
            count++;
        }*/

        /*PropertiesIO.setPath("src/main/resources/message.properties");
        PropertiesIO.load();

        Properties prop = PropertiesGetter.getProp();

        UniqueIdAllocator distributor = new UniqueIdAllocator(
                new SecureRandom(),
                prop
        );

        distributor.getAllRecords().forEach((id, msg) -> {
            System.out.println(id + ": " + msg);
        });

        PropertiesUpdater.save();*/

        /*IMessageDecorator decorator = new IdentityDecorator();
        decorator = new HeadTagDecorator(decorator);
        decorator = new DatePrefixDecorator(decorator, LocalDate.now());

        System.out.println(decorator.addPrefix("Hello World!"));*/

        /*Stack<MessageProcessHandler> handlerStack = new Stack<>();
        handlerStack.push(new TagHeadHandler(null));
        handlerStack.push(new AddTimePrefixHandler(null, LocalTime.now()));
        handlerStack.push(new AddDatePrefixHandler(null, LocalDate.now()));*/

        MessageProcessHandler handler = MessageProcessHandler.configHandler(
                new TagHeadHandler(null),
                new AddTimePrefixHandler(null, LocalTime.now()),
                new AddDatePrefixHandler(null, LocalDate.now())
        );

        System.out.println(handler.process("Hello world!"));
    }

}
