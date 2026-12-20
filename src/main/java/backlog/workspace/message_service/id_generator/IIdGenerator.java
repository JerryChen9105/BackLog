package backlog.workspace.message_service.id_generator;

public interface IIdGenerator {

    long nextId() throws IdGenerationException;

}
