package com.jpmc.midascore;

import com.jpmc.midascore.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
@DirtiesContext
@EmbeddedKafka(partitions = 1, brokerProperties = { "listeners=PLAINTEXT://localhost:9092", "port=9092" })
public class TaskFourTests {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private KafkaProducer kafkaProducer;

    @Test
    public void task_four_verifier() throws Exception {
        // Let the default project code run here to send messages...

        System.out.println(">>> WAITING FOR KAFKA TO PROCESS TRANSACTIONS...");
        // This stops the test from closing early!
        Thread.sleep(20000);

        System.out.println("=========================================");
        userRepository.findAll().forEach(user ->
                System.out.println(">>> USER: " + user.getName() + " | BALANCE: " + Math.floor(user.getBalance()))
        );
        System.out.println("=========================================");
    }
}
