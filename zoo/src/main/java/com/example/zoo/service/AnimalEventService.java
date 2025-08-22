package com.example.zoo.service;

import com.example.zoo.identityMap.IdentityMap;
import com.example.zoo.mapper.AnimalEventMapper;
import com.example.zoo.model.AnimalEvent;
import com.example.zoo.model.EmployeeAssignment;
import com.example.zoo.unitofwork.UnitOfWork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalEventService {

    private final AnimalEventMapper animalEventMapper;
    private final UnitOfWork unitOfWork;
    private final IdentityMap<AnimalEvent> animalEventIdentityMap;

    @Autowired
    public AnimalEventService(AnimalEventMapper animalEventMapper, UnitOfWork unitOfWork, IdentityMap<AnimalEvent> animalEventIdentityMap) {
        this.animalEventMapper = animalEventMapper;
        this.unitOfWork = unitOfWork;
        this.animalEventIdentityMap = animalEventIdentityMap;
    }

    public AnimalEvent findByEventIdAndAnimalId(Long eventId, Long employeeId) {
        return animalEventMapper.findByEventIdAndAnimalId(eventId, employeeId);
    }


    public List<AnimalEvent> findAll() {
        List<AnimalEvent> animalEvents = animalEventMapper.findAll();
        for (AnimalEvent animalEvent : animalEvents) {
            if (!animalEventIdentityMap.contains(animalEvent.getId())) {
                animalEventIdentityMap.add(animalEvent.getId(), animalEvent);
            }
        }
        return animalEvents;
    }

    public AnimalEvent findById(Long id) {
        if (animalEventIdentityMap.contains(id)) {
            return animalEventIdentityMap.get(id);
        }
        AnimalEvent animalEvent = animalEventMapper.findById(id);
        if (animalEvent != null) {
            animalEventIdentityMap.add(id, animalEvent);
        }
        return animalEvent;
    }

    public List<AnimalEvent> findByEventId(Long eventId) {
        return animalEventMapper.findByEventId(eventId);
    }


    public AnimalEvent save(AnimalEvent animalEvent) {
        unitOfWork.registerNew(animalEvent);
        unitOfWork.commit();
        animalEventIdentityMap.add(animalEvent.getId(), animalEvent);
        return animalEvent;
    }

    public void deleteById(Long id) {
        AnimalEvent animalEvent = findById(id);
        if (animalEvent != null) {
            unitOfWork.registerDeleted(animalEvent);
            unitOfWork.commit();
            animalEventIdentityMap.remove(id);
        }
    }
}
