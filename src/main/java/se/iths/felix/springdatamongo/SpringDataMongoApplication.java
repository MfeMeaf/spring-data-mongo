package se.iths.felix.springdatamongo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.felix.springdatamongo.model.Image;
import se.iths.felix.springdatamongo.model.Message;
import se.iths.felix.springdatamongo.model.Recipient;
import se.iths.felix.springdatamongo.repository.MessageRepository;
import se.iths.felix.springdatamongo.repository.RecipientRepository;

import java.util.List;

@SpringBootApplication
public class SpringDataMongoApplication implements CommandLineRunner {

    private final MessageRepository messageRepository;
    private final RecipientRepository recipientRepository;


    public SpringDataMongoApplication(MessageRepository messageRepository, RecipientRepository recipientRepository) {
        this.messageRepository = messageRepository;
        this.recipientRepository = recipientRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringDataMongoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Message first = new Message("Hi twin  2 :)");
        Image catStare = new Image("/images/CatStare.png");
        first.addImage(catStare);
        Recipient recipient = new Recipient("Twin");
        first.setReccipient(recipient);
        messageRepository.save(first);

        List<Message> result = messageRepository.findAll();
        for (Message m : result) {
            IO.println(m.toString());

            try {
                for (Image img : m.getImages()) {
                    IO.println(img.getImageUrl());
                }
            } catch (Exception e) {
                IO.println("Message has no images :)");
            }

        }
    }
}
