package org.example.reporthibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Testcontainers
public class EventRepositoryTest {

    private EntityManagerFactory entityManagerFactory;

    @Container
    static PostgreSQLContainer postgres = new PostgreSQLContainer(DockerImageName.parse("postgres:latest"));

    @BeforeEach
    void init() {
        Map<String, String> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.url", postgres.getJdbcUrl());
        properties.put("jakarta.persistence.jdbc.user", postgres.getUsername());
        properties.put("jakarta.persistence.jdbc.password", postgres.getPassword());
        entityManagerFactory = Persistence.createEntityManagerFactory("templatePU", properties);
    }

    @AfterEach
    void destroy() {
        entityManagerFactory.close();
    }

    @Test
    void shouldFindAdditionalInfo() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        entityManager.getTransaction().begin();

        AdditionalInfo info = new AdditionalInfo("Info-1", 34, "credentials");
        Event event = new Event(null, "test1", "test", "decr", 200.0, info);
        entityManager.persist(event);

        entityManager.getTransaction().commit();
        entityManager.clear();

        entityManager.getTransaction().begin();

        AdditionalInfo result = entityManager.createQuery(
                        "SELECT e.additionalInfo FROM Event e WHERE e.id = :eventId",
                        AdditionalInfo.class)
                .setParameter("eventId", event.getId())
                .getSingleResult();

        entityManager.getTransaction().commit();
        entityManager.close();

        assertNotNull(result);
        assertEquals(info.name(), result.name());
        assertEquals(info.credentials(), result.credentials());
        assertEquals(info.maxPlace(), result.maxPlace());
    }

}
