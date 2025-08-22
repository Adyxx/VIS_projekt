package com.example.zoo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Data
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE) // SINGLE_TABLE  ||  JOINED || TABLE_PER_CLASS
@DiscriminatorColumn(name = "event_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    private LocalDateTime eventTimeFrom;
    private LocalDateTime eventTimeTo;
    private String description;
    private Boolean passed;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<EmployeeAssignment> employeeAssignments = new HashSet<>();

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<AnimalEvent> animalEvents = new HashSet<>();


    @Transient
    public Set<Animal> getAnimals() {
        return this.animalEvents.stream()
                .map(AnimalEvent::getAnimal)
                .collect(Collectors.toSet());
    }

    @Transient
    public Set<Employee> getEmployees() {
        return this.employeeAssignments.stream()
                .map(EmployeeAssignment::getEmployee)
                .collect(Collectors.toSet());
    }


    public Long getId() {
        return eventId;
    }

    @Transient
    public String getEventType() {
        return this.getClass().getAnnotation(DiscriminatorValue.class).value();
    }

}
