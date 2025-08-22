package com.example.zoo.service;

import com.example.zoo.identityMap.IdentityMap;
import com.example.zoo.mapper.AnimalMapper;
import com.example.zoo.model.Animal;
import com.example.zoo.unitofwork.UnitOfWork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    private final AnimalMapper animalMapper;
    private final UnitOfWork unitOfWork;
    private final IdentityMap<Animal> animalIdentityMap;

    @Autowired
    public AnimalService(AnimalMapper animalMapper, UnitOfWork unitOfWork, IdentityMap<Animal> animalIdentityMap) {
        this.animalMapper = animalMapper;
        this.unitOfWork = unitOfWork;
        this.animalIdentityMap = animalIdentityMap;
    }

    public List<Animal> findAll() {
        return animalMapper.findAll();
    }

    public Animal findById(Long id) {
        if (animalIdentityMap.contains(id)) {
          //  return animalIdentityMap.get(id);
        }

        Animal animal = animalMapper.findById(id);
        if (animal != null) {
           animalIdentityMap.add(id, animal);
        }
        return animal;
    }



    public Animal save(Animal animal) {
        unitOfWork.registerNew(animal);
        unitOfWork.commit();
        animalIdentityMap.add(animal.getId(), animal);
        return animal;
    }

    public void deleteById(Long id) {
        Animal animal = findById(id);
        if (animal != null) {
            unitOfWork.registerDeleted(animal);
            unitOfWork.commit();
            animalIdentityMap.remove(id);
        }
    }
}
