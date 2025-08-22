package com.example.zoo.mapper;

import com.example.zoo.model.AnimalEvent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AnimalEventMapper {

    @PersistenceContext
    private EntityManager entityManager;

    public List<AnimalEvent> findAll() {
        return entityManager.createQuery("SELECT ae FROM AnimalEvent ae", AnimalEvent.class).getResultList();
    }

    public AnimalEvent findById(Long id) {
        return entityManager.find(AnimalEvent.class, id);
    }

    public AnimalEvent save(AnimalEvent animalEvent) {
        if (animalEvent.getId() == null) {
            entityManager.persist(animalEvent);
        } else {
            animalEvent = entityManager.merge(animalEvent);
        }
        return animalEvent;
    }

    public void deleteById(Long id) {
        AnimalEvent animalEvent = findById(id);
        if (animalEvent != null) {
            entityManager.remove(animalEvent);
        }
    }

    public AnimalEvent findByEventIdAndAnimalId(Long eventId, Long animalId) {
        return entityManager.createQuery(
                        "SELECT ae FROM AnimalEvent ae WHERE ae.event.eventId = :eventId AND ae.animal.animalId = :animalId",
                        AnimalEvent.class)
                .setParameter("eventId", eventId)
                .setParameter("animalId", animalId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }
    public List<AnimalEvent> findByEventId(Long eventId) {
        return entityManager.createQuery("SELECT ae FROM AnimalEvent ae WHERE ae.event.eventId = :eventId", AnimalEvent.class)
                .setParameter("eventId", eventId)
                .getResultList();
    }

}
