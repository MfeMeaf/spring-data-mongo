package se.iths.felix.springdatamongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.felix.springdatamongo.model.Message;

public interface MessageRepository extends MongoRepository<Message, String> {
}
