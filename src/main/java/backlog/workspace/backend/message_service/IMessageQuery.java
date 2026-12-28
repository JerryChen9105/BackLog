package backlog.workspace.backend.message_service;

import java.util.List;

public interface IMessageQuery {

    List<Message> findAll();

}
