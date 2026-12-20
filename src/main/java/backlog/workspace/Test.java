package backlog.workspace;

import backlog.workspace.file_IO.IFileIO;
import backlog.workspace.file_IO.MapPropertiesIOAdaptor;
import backlog.workspace.file_IO.PropertiesIO;
import backlog.workspace.message_service.MessageService;
import backlog.workspace.message_service.id_generator.IIdGenerator;
import backlog.workspace.message_service.id_generator.RandomIdGenerator;
import backlog.workspace.message_service.message_repository.IMessageRepository;
import backlog.workspace.message_service.message_repository.PropertiesMessageRepository;

import java.security.SecureRandom;
import java.util.Map;
import java.util.Properties;
import java.util.random.RandomGenerator;

public class Test {

    public static void main(String[] args) {

        IFileIO<Properties, Properties> propertiesIO = new PropertiesIO();
        IFileIO<Properties, Map<Long, String>> adaptor = new MapPropertiesIOAdaptor(propertiesIO);

        IMessageRepository repository = new PropertiesMessageRepository();

        RandomGenerator random = new SecureRandom();
        IIdGenerator idGenerator = new RandomIdGenerator(random);

        String path = "src/main/resources/message.properties";

        MessageService messageService = new MessageService(
                path,
                idGenerator,
                repository,
                adaptor
        );
        messageService.load();

        System.out.println(messageService.findAll());

        messageService.save();
    }

}
