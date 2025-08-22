package com.example.zoo.mapper;

import com.example.zoo.model.Animal;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AnimalMapper {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Animal> findAll() {
        return entityManager.createQuery("SELECT a FROM Animal a", Animal.class).getResultList();
    }

    public Animal findById(Long id) {
        Animal animal = entityManager.find(Animal.class, id);

        if (animal == null) {
            System.out.println("No animal found with ID: " + id);
        } else {
            System.out.println("Found animal with ID: " + id + " - " + animal.getName());
        }

        return animal;
    }

    public Animal save(Animal animal) {
        if (animal.getAnimalId() == null) {
            System.out.println("Persisting new animal: " + animal.getName());
            entityManager.persist(animal);
        } else {
            System.out.println("Merging animal with ID: " + animal.getAnimalId());
            animal = entityManager.merge(animal);
        }
        return animal;
    }

    public void deleteById(Long id) {
        Animal animal = findById(id);
        if (animal != null) {
            System.out.println("Removing animal with ID: " + id);
            entityManager.remove(animal);
        } else {
            System.out.println("No animal to delete with ID: " + id);
        }
    }
}
