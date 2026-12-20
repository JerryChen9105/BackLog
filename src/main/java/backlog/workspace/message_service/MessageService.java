package backlog.workspace.message_service;

import backlog.workspace.message_service.id_generator.IIdGenerator;
import backlog.workspace.message_service.id_generator.IdGenerationException;
import backlog.workspace.message_service.message_repository.IMessageRepository;
import backlog.workspace.file_IO.IFileIO;

import java.util.Map;
import java.util.Properties;

public final class MessageService {

    private final String pathStr;
    private final IIdGenerator generator;
    private final IMessageRepository repository;
    private final IFileIO<Properties, Map<Long, String>> mapPropertiesIO;

    public MessageService(String pathStr,
                          IIdGenerator generator,
                          IMessageRepository repository,
                          IFileIO<Properties, Map<Long, String>> mapPropertiesIO
                        ) {
        this.pathStr = pathStr;
        this.generator = generator;
        this.repository = repository;
        this.mapPropertiesIO = mapPropertiesIO;
    }

    public long add(String msg) {
        long id = 0L;
        while (true) {
            try {
                id = generator.nextId();
                break;
            }
            catch (IdGenerationException _) {}
        }
        repository.pushMessage(id, msg);
        return id;
    }

    public String remove(long id) {
        return repository.popMessage(id);
    }

    public Map<Long, String> findAll() {
        return repository.getAllRecords();
    }

    public boolean load() {
        var variable = mapPropertiesIO.downloadFrom(pathStr);
        if (variable == null) return false;

        variable.forEach((k, v) -> {
            try {
                repository.pushMessage(
                        Long.parseLong(k.toString()),
                        v.toString()
                );
            } catch (NumberFormatException _) {}
        });
        return true;
    }

    public boolean save() {
        return mapPropertiesIO.saveTo(pathStr, repository.getAllRecords());
    }


}
