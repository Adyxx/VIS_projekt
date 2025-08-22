package com.example.zoo.mapper;

import com.example.zoo.model.Event;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EventMapper {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Event> findAll() {
        return entityManager.createQuery("SELECT e FROM Event e", Event.class).getResultList();
    }

    public Event findById(Long id) {
        return entityManager.find(Event.class, id);
    }

    public Event save(Event event) {
        if (event.getEventId() == null) {
            entityManager.persist(event);
        } else {
            event = entityManager.merge(event);
        }
        return event;
    }

    public void deleteById(Long id) {
        Event event = findById(id);
        if (event != null) {
            entityManager.createQuery("DELETE FROM AnimalEvent ae WHERE ae.event.eventId = :eventId")
                    .setParameter("eventId", id)
                    .executeUpdate();

            entityManager.createQuery("DELETE FROM EmployeeAssignment ea WHERE ea.event.eventId = :eventId")
                    .setParameter("eventId", id)
                    .executeUpdate();

            entityManager.remove(event);
        }
    }
}
