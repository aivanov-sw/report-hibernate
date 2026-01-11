package org.example.reporthibernate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Import(TestcontainersConfiguration.class)
@ExtendWith(SpringExtension.class)
@AutoConfigureTestDatabase
@DataJpaTest
public class EventRepositoryTest {

    @Autowired
    private EventRepository eventRepository;

    @Test
    void shouldFindAdditionalInfo() {
        AdditionalInfo info = new AdditionalInfo(3L, 34, "credentials");
        Event savedEvent = eventRepository.save(new Event(null, "test1", "test", "decr", 200.0, info));

        Optional<AdditionalInfo> result = eventRepository.findAdditionalInfo(savedEvent.getId());

        assertTrue(result.isPresent());
    }

}
