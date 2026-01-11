package org.example.reporthibernate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Long> {

    @Query("SELECT e.additionalInfo FROM Event e WHERE e.id = :eventId")
    Optional<AdditionalInfo> findAdditionalInfo(@Param("eventId") long eventId);

}
