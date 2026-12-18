package se.iths.felix.springdatamongo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "recipients")
public class Recipient {
    @Id
    private String id;
    private String name;

    public Recipient(String name) {
        this.name = name;
    }

    public Recipient() {

    }

    public String getName() {
        return this.name;
    }
}
