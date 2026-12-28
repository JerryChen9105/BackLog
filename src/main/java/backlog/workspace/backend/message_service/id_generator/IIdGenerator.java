package backlog.workspace.backend.message_service.id_generator;

public interface IIdGenerator {

    long nextId() throws IdGenerationException;

}
