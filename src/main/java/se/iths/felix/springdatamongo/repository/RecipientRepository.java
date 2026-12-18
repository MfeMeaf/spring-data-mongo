package se.iths.felix.springdatamongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.felix.springdatamongo.model.Recipient;

public interface RecipientRepository extends MongoRepository<Recipient, String> {

    //Magic CRUD methods
}
