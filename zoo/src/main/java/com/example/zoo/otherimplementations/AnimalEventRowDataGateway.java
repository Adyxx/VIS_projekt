package com.example.zoo.otherimplementations;

import com.example.zoo.model.AnimalEvent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import jakarta.transaction.Transactional;
import java.util.Optional;


@Component
public class AnimalEventRowDataGateway {

    @PersistenceContext
    private EntityManager entityManager;

    public Optional<AnimalEvent> findById(Long id) {
        AnimalEvent animalEvent = entityManager.find(AnimalEvent.class, id);
        return Optional.ofNullable(animalEvent);
    }

    @Transactional
    public void insert(AnimalEvent animalEvent) {
        entityManager.persist(animalEvent);
    }

    @Transactional
    public void update(AnimalEvent animalEvent) {
        entityManager.merge(animalEvent);
    }

    @Transactional
    public void deleteById(Long id) {
        Optional<AnimalEvent> animalEvent = findById(id);
        animalEvent.ifPresent(entityManager::remove);
    }

    public Optional<AnimalEvent> findByEventId(Long eventId) {
        try {
            AnimalEvent animalEvent = (AnimalEvent) entityManager.createQuery(
                            "SELECT ae FROM AnimalEvent ae WHERE ae.event.eventId = :eventId")
                    .setParameter("eventId", eventId)
                    .getSingleResult();
            return Optional.of(animalEvent);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}

