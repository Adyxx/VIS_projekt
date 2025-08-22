package com.example.zoo.mapper;

import com.example.zoo.model.ZooArea;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ZooAreaMapper {

    @PersistenceContext
    private EntityManager entityManager;

    public List<ZooArea> findAll() {
        return entityManager.createQuery("SELECT za FROM ZooArea za", ZooArea.class).getResultList();
    }

    public ZooArea findById(Long id) {
        return entityManager.find(ZooArea.class, id);
    }

    public ZooArea save(ZooArea zooArea) {
        if (zooArea.getAreaId() == null) {
            entityManager.persist(zooArea);
        } else {
            zooArea = entityManager.merge(zooArea);
        }
        return zooArea;
    }

    public void deleteById(Long id) {
        ZooArea zooArea = findById(id);
        if (zooArea != null) {
            entityManager.remove(zooArea);
        }
    }
}
