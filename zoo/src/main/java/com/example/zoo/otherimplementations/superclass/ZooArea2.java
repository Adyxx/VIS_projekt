package com.example.zoo.otherimplementations.superclass;

import com.example.zoo.model.Employee;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
public class ZooArea2 extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long areaId;
    private String areaName;
    private String areaDescription;
    private Integer capacity;
    private String state;

    /*
    @OneToMany(mappedBy = "area", fetch = FetchType.LAZY)
    private Set<Employee> employees;
    */

}