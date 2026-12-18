package se.iths.felix.springdatamongo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "messages")
public class Message {
    @Id
    private String id;

    @Field(name = "text")
    private String text;
    private String sender;
    private Boolean important;

    // Denna recipient
    @DocumentReference
    private Recipient reccipient;

    private List<Image> images = new ArrayList<>();

    public Message(String text) {
        this.text = text;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public void setImportant(Boolean important) {
        this.important = important;
    }

    public void setReccipient(Recipient reccipient) {
        this.reccipient = reccipient;
    }

    public void addImage(Image image) {
        this.images.add(image);
    }

    public List<Image> getImages() {
        return images;
    }

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public String getSender() {
        return sender;
    }

    public Boolean getImportant() {
        return important;
    }

    public Recipient getReccipient() {
        return reccipient;
    }
}
