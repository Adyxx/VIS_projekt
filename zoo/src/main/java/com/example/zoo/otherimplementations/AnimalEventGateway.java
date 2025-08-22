
package com.example.zoo.otherimplementations;

import com.example.zoo.model.AnimalEvent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AnimalEventGateway {

    @PersistenceContext
    private EntityManager entityManager;

    public List<AnimalEvent> findAll() {
        return entityManager.createQuery("SELECT ae FROM AnimalEvent ae", AnimalEvent.class)
                .getResultList();
    }

    public AnimalEvent findById(Long id) {
        return entityManager.createQuery("SELECT ae FROM AnimalEvent ae WHERE ae.id = :id", AnimalEvent.class)
                .setParameter("id", id)
                .getSingleResult();
    }

    public void insert(AnimalEvent animalEvent) {
        entityManager.persist(animalEvent);
    }

    public void update(AnimalEvent animalEvent) {
        entityManager.merge(animalEvent);
    }

    public void deleteById(Long id) {
        AnimalEvent animalEvent = findById(id);
        if (animalEvent != null) {
            entityManager.remove(animalEvent);
        }
    }

    public List<AnimalEvent> findByEventId(Long eventId) {
        return entityManager.createQuery("SELECT ae FROM AnimalEvent ae WHERE ae.event.id = :eventId", AnimalEvent.class)
                .setParameter("eventId", eventId)
                .getResultList();
    }
}

