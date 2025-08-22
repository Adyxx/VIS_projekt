package com.example.zoo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Data
@NoArgsConstructor
public class ZooArea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long areaId;
    private String areaName;
    private String areaDescription;
    private Integer capacity;
    private String state;

    @OneToMany(mappedBy = "area", fetch = FetchType.LAZY)
    private Set<Employee> employees;

    public Long getId() {
        return areaId;
    }
}
