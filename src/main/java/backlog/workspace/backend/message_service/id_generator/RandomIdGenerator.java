package backlog.workspace.backend.message_service.id_generator;

import java.util.random.RandomGenerator;

public class RandomIdGenerator implements IIdGenerator {

    private RandomGenerator randomGenerator;

    public RandomIdGenerator(RandomGenerator randomGenerator) {
        this.randomGenerator = randomGenerator;
    }


    @Override
    public long nextId() throws IdGenerationException {
        long id = 0L;
        int count = 0;
        do {
            id = randomGenerator.nextLong();
            count++;
        } while (id == 0L && count <= 20);
        if (id == 0L) throw new IdGenerationException("generated 0L ID");
        return id;
    }
}
