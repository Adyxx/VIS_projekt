package com.example.zoo.otherimplementations.superclass;


import jakarta.persistence.*;

@Entity
public class Animal2 extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long animalId;


    @ManyToOne
    @JoinColumn(name = "area_id")
    private ZooArea2 area;

    private String name;
    private String species;
    private Integer age;
    private String gender;
    private String healthState;

}
