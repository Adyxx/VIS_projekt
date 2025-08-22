package com.example.zoo.otherimplementations;

import com.example.zoo.model.Animal;
import com.example.zoo.model.Event;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Optional;

@Entity
@Data
@NoArgsConstructor
public class AnimalEvent2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "animal_id")
    private Animal animal;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "event_id")
    private Event event;

    @PersistenceContext
    private static EntityManager entityManager;

    public AnimalEvent2(Animal animal, Event event) {
        this.animal = animal;
        this.event = event;
    }

    public void save() {
        if (this.id == null) {
            entityManager.persist(this);
        } else {
            entityManager.merge(this);
        }
    }

    public void delete() {
        if (this.id != null) {
            entityManager.remove(this);
        }
    }

    public static Optional<AnimalEvent2> findById(Long id) {
        AnimalEvent2 animalEvent = entityManager.find(AnimalEvent2.class, id);
        return Optional.ofNullable(animalEvent);
    }

    public static Optional<AnimalEvent2> findByEventId(Long eventId) {
        try {
            AnimalEvent2 animalEvent = (AnimalEvent2) entityManager.createQuery(
                            "SELECT ae FROM AnimalEvent2 ae WHERE ae.event.eventId = :eventId")
                    .setParameter("eventId", eventId)
                    .getSingleResult();
            return Optional.of(animalEvent);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

}
