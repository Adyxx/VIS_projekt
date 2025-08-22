package com.example.zoo.identityMap;

import com.example.zoo.model.Animal;
import com.example.zoo.model.Employee;
import com.example.zoo.model.Visitor;
import com.example.zoo.model.ZooArea;
import org.springframework.stereotype.Component;

@Component
public class IdentityMapManager {
    private final IdentityMap<Employee> employeeMap = new IdentityMap<>();
    private final IdentityMap<Animal> animalMap = new IdentityMap<>();
    private final IdentityMap<Visitor> visitorMap = new IdentityMap<>();

    private final IdentityMap<ZooArea> zooAreaMap = new IdentityMap<>();

    public IdentityMap<Employee> getEmployeeMap() {
        return employeeMap;
    }

    public IdentityMap<Animal> getAnimalMap() {
        return animalMap;
    }

    public IdentityMap<ZooArea> getZooAreaMap() {
        return zooAreaMap;
    }

    public IdentityMap<Visitor> getVisitorMap() {
        return visitorMap;
    }


}