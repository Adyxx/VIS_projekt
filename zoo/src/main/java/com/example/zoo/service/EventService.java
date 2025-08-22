
package com.example.zoo.service;

import com.example.zoo.mapper.EventMapper;
import com.example.zoo.mapper.EmployeeAssignmentMapper;
import com.example.zoo.model.*;
import com.example.zoo.service.AnimalEventService;
import com.example.zoo.unitofwork.UnitOfWork;
import jakarta.persistence.Transient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.zoo.service.EmployeeAssignmentService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class EventService {

    private final EventMapper eventMapper;
    private final EmployeeAssignmentMapper assignmentMapper;

    private final EmployeeAssignmentService employeeAssignmentService;
    private final UnitOfWork unitOfWork;
    private final AnimalEventService animalEventService;

    @Autowired
    public EventService(EventMapper eventMapper, EmployeeAssignmentMapper assignmentMapper, UnitOfWork unitOfWork, EmployeeAssignmentService employeeAssignmentService, AnimalEventService animalEventService) {
        this.eventMapper = eventMapper;
        this.assignmentMapper = assignmentMapper;
        this.unitOfWork = unitOfWork;
        this.employeeAssignmentService = employeeAssignmentService;
        this.animalEventService = animalEventService;
    }

    public List<Event> findAll() {
        return eventMapper.findAll();
    }

    public Event findById(Long id) {
        return eventMapper.findById(id);
    }

    public Event save(Event event) {
        unitOfWork.registerNew(event);
        unitOfWork.commit();
        return event;
    }

public void deleteById(Long id) {
    Event event = findById(id);
    if (event != null) {

        List<AnimalEvent> animalEvents = animalEventService.findByEventId(id);
        for (AnimalEvent animalEvent : animalEvents) {
            animalEventService.deleteById(animalEvent.getId());
        }

        List<EmployeeAssignment> assignments = employeeAssignmentService.findByEventId(id);
        for (EmployeeAssignment assignment : assignments) {
            employeeAssignmentService.deleteById(assignment.getId());
        }

        unitOfWork.registerDeleted(event);
        unitOfWork.commit();
    }
}

}


