package com.example.zoo.mapper;

import com.example.zoo.model.FeedingEvent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FeedingEventMapper {

    @PersistenceContext
    private EntityManager entityManager;

    public List<FeedingEvent> findAll() {
        return entityManager.createQuery("SELECT f FROM FeedingEvent f", FeedingEvent.class).getResultList();
    }

    public FeedingEvent findById(Long id) {
        return entityManager.find(FeedingEvent.class, id);
    }

    public FeedingEvent save(FeedingEvent feedingEvent) {
        if (feedingEvent.getEventId() == null) {
            entityManager.persist(feedingEvent);
        } else {
            feedingEvent = entityManager.merge(feedingEvent);
        }
        return feedingEvent;
    }

    public void deleteById(Long id) {
        FeedingEvent feedingEvent = findById(id);
        if (feedingEvent != null) {
            entityManager.remove(feedingEvent);
        }
    }
}
