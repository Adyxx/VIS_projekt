package com.example.zoo.service;


import com.example.zoo.model.Animal;
import com.example.zoo.model.ZooArea;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ZooManagementService {

    private final AnimalService animalService;
    private final ZooAreaService zooAreaService;

    @Autowired
    public ZooManagementService(AnimalService animalService, ZooAreaService zooAreaService) {
        this.animalService = animalService;
        this.zooAreaService = zooAreaService;
    }

    @Transactional
    public void addAnimalToZooArea(Long animalId, Long areaId) {


        ZooArea zooArea = zooAreaService.getZooAreaById(areaId);
        if (zooArea == null) {
            throw new IllegalArgumentException("ZooArea not found with ID: " + areaId);
        }

        int currentAnimalCount = (int) animalService.findAll().stream()
                .filter(animal -> animal.getArea() != null && animal.getArea().getId().equals(areaId))
                .count();
        if (currentAnimalCount >= zooArea.getCapacity()) {
            throw new IllegalStateException("ZooArea is at full capacity. Cannot add more animals.");
        }

        Animal animal = animalService.findById(animalId);
        if (animal == null) {
            throw new IllegalArgumentException("Animal not found with ID: " + animalId);
        }

        String newAnimalSpecies = animal.getSpecies();
        boolean isCompatible = animalService.findAll().stream()
                .filter(existingAnimal -> existingAnimal.getArea() != null && existingAnimal.getArea().getId().equals(areaId))
                .map(Animal::getSpecies)
                .allMatch(species -> species.equalsIgnoreCase(newAnimalSpecies));

        if (currentAnimalCount > 0 && !isCompatible) {
            throw new IllegalStateException("Species mismatch: Cannot add " + newAnimalSpecies + " to this ZooArea.");
        }


        animal.setArea(zooArea);
        animalService.save(animal);
    }


}

