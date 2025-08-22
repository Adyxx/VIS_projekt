package com.example.zoo.mapper;

import com.example.zoo.model.VisitorEvent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VisitorEventMapper {

    @PersistenceContext
    private EntityManager entityManager;

    public List<VisitorEvent> findAll() {
        return entityManager.createQuery("SELECT ve FROM VisitorEvent ve", VisitorEvent.class).getResultList();
    }

    public VisitorEvent findById(Long id) {
        return entityManager.find(VisitorEvent.class, id);
    }

    public VisitorEvent save(VisitorEvent visitorEvent) {
        if (visitorEvent.getId() == null) {
            entityManager.persist(visitorEvent);
        } else {
            visitorEvent = entityManager.merge(visitorEvent);
        }
        return visitorEvent;
    }

    public void deleteById(Long id) {
        VisitorEvent visitorEvent = findById(id);
        if (visitorEvent != null) {
            entityManager.remove(visitorEvent);
        }
    }
}
