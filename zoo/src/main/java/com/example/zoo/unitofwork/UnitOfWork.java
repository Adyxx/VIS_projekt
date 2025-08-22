package com.example.zoo.unitofwork;

import com.example.zoo.identityMap.IdentityMap;
import com.example.zoo.identityMap.IdentityMapManager;
import com.example.zoo.model.Animal;
import com.example.zoo.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UnitOfWork {

    private final EntityManager entityManager;
    private final IdentityMap<Object> identityMap;
    private final List<Object> newEntities = new ArrayList<>();
    private final List<Object> dirtyEntities = new ArrayList<>();
    private final List<Object> deletedEntities = new ArrayList<>();

    @Autowired
    public UnitOfWork(EntityManager entityManager, IdentityMap<Object> identityMap) {
        this.entityManager = entityManager;
        this.identityMap = identityMap;
    }

    public void registerNew(Object entity) {
        newEntities.add(entity);
        identityMap.add(getEntityId(entity), entity);
    }

    public void registerDirty(Object entity) {
        dirtyEntities.add(entity);
        identityMap.add(getEntityId(entity), entity);
    }

    public void registerDeleted(Object entity) {
        deletedEntities.add(entity);
        identityMap.remove(getEntityId(entity));
    }

    @Transactional
    public void commit() {
        for (Object entity : newEntities) {
            entityManager.persist(entity);
        }

        for (Object entity : dirtyEntities) {
            entityManager.merge(entity);
        }

        for (Object entity : deletedEntities) {
            entityManager.remove(entityManager.contains(entity) ? entity : entityManager.merge(entity));
        }

        newEntities.clear();
        dirtyEntities.clear();
        deletedEntities.clear();
        identityMap.clear();
    }

    private Long getEntityId(Object entity) {
        try {
            return (Long) entity.getClass().getMethod("getId").invoke(entity);
        } catch (Exception e) {
            throw new RuntimeException("Entity does not have a valid ID method", e);
        }
    }
}
