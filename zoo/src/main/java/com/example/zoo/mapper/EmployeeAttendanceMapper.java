package com.example.zoo.mapper;

import com.example.zoo.model.EmployeeAttendance;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmployeeAttendanceMapper {

    @PersistenceContext
    private EntityManager entityManager;

    public List<EmployeeAttendance> findAll() {
        return entityManager.createQuery("SELECT ea FROM EmployeeAttendance ea", EmployeeAttendance.class).getResultList();
    }

    public EmployeeAttendance findById(Long id) {
        return entityManager.find(EmployeeAttendance.class, id);
    }

    public EmployeeAttendance save(EmployeeAttendance employeeAttendance) {
        if (employeeAttendance.getAttendanceId() == null) {
            entityManager.persist(employeeAttendance);
        } else {
            employeeAttendance = entityManager.merge(employeeAttendance);
        }
        return employeeAttendance;
    }

    public void deleteById(Long id) {
        EmployeeAttendance employeeAttendance = findById(id);
        if (employeeAttendance != null) {
            entityManager.remove(employeeAttendance);
        }
    }
}
