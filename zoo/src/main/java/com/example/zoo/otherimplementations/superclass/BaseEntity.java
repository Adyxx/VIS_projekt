package com.example.zoo.otherimplementations.superclass;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.transaction.Transactional;
import java.util.Optional;

public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void save() {
        if (this.id == null) {
            entityManager.persist(this);
        } else {
            entityManager.merge(this);
        }
    }

    @Transactional
    public void delete() {
        if (this.id != null) {
            Object entity = entityManager.find(this.getClass(), this.id);
            if (entity != null) {
                entityManager.remove(entity);
            }
        }
    }

    public Optional<BaseEntity> findById(Long id) {
        BaseEntity entity = entityManager.find(this.getClass(), id);
        return Optional.ofNullable(entity);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
