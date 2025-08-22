package com.example.zoo.mapper;

import com.example.zoo.model.Employee;
import com.example.zoo.model.EmployeeAssignment;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmployeeAssignmentMapper {

    @PersistenceContext
    private EntityManager entityManager;

    public List<EmployeeAssignment> findAll() {
        return entityManager.createQuery("SELECT ea FROM EmployeeAssignment ea", EmployeeAssignment.class).getResultList();
    }

    public EmployeeAssignment findById(Long id) {
        return entityManager.find(EmployeeAssignment.class, id);
    }

    public EmployeeAssignment save(EmployeeAssignment employeeAssignment) {
        if (employeeAssignment.getId() == null) {
            entityManager.persist(employeeAssignment);
        } else {
            employeeAssignment = entityManager.merge(employeeAssignment);
        }
        return employeeAssignment;
    }

    public void deleteById(Long id) {
        EmployeeAssignment employeeAssignment = findById(id);
        if (employeeAssignment != null) {
            entityManager.remove(employeeAssignment);
        }
    }

    public EmployeeAssignment findByEventIdAndEmployeeId(Long eventId, Long employeeId) {
        return entityManager.createQuery(
                        "SELECT ea FROM EmployeeAssignment ea WHERE ea.event.eventId = :eventId AND ea.employee.employeeId = :employeeId",
                        EmployeeAssignment.class)
                .setParameter("eventId", eventId)
                .setParameter("employeeId", employeeId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }


    public List<Employee> findEmployeesByEventId(Long eventId) {
        return entityManager.createQuery(
                        "SELECT ea.employee FROM EmployeeAssignment ea WHERE ea.event.eventId = :eventId", Employee.class)
                .setParameter("eventId", eventId)
                .getResultList();
    }

    public List<EmployeeAssignment> findByEventId(Long eventId) {
        return entityManager.createQuery("SELECT ea FROM EmployeeAssignment ea WHERE ea.event.eventId = :eventId", EmployeeAssignment.class)
                .setParameter("eventId", eventId)
                .getResultList();
    }

}
