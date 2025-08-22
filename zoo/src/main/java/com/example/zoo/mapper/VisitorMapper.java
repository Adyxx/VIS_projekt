package com.example.zoo.mapper;

import com.example.zoo.model.Visitor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VisitorMapper {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Visitor> findAll() {
        return entityManager.createQuery("SELECT v FROM Visitor v", Visitor.class).getResultList();
    }

    public Visitor findById(Long id) {
        return entityManager.find(Visitor.class, id);
    }

    public Visitor save(Visitor visitor) {
        if (visitor.getVisitorId() == null) {
            entityManager.persist(visitor);
        } else {
            visitor = entityManager.merge(visitor);
        }
        return visitor;
    }

    public void deleteById(Long id) {
        Visitor visitor = findById(id);
        if (visitor != null) {
            entityManager.remove(visitor);
        }
    }

    public List<Object[]> countVisitorsByDate() {
        String query = "SELECT v.dateOfVisit, COUNT(v) FROM Visitor v GROUP BY v.dateOfVisit ORDER BY v.dateOfVisit ASC";
        return entityManager.createQuery(query, Object[].class).getResultList();
    }

}
