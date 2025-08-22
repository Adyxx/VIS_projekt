package com.example.zoo.service;

import com.example.zoo.identityMap.IdentityMap;
import com.example.zoo.mapper.EmployeeAssignmentMapper;
import com.example.zoo.model.Employee;
import com.example.zoo.model.EmployeeAssignment;
import com.example.zoo.unitofwork.UnitOfWork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeAssignmentService {

    private final EmployeeAssignmentMapper employeeAssignmentMapper;
    private final UnitOfWork unitOfWork;
    private final IdentityMap<EmployeeAssignment> employeeAssignmentIdentityMap;

    @Autowired
    public EmployeeAssignmentService(EmployeeAssignmentMapper employeeAssignmentMapper, UnitOfWork unitOfWork, IdentityMap<EmployeeAssignment> employeeAssignmentIdentityMap) {
        this.employeeAssignmentMapper = employeeAssignmentMapper;
        this.unitOfWork = unitOfWork;
        this.employeeAssignmentIdentityMap = employeeAssignmentIdentityMap;
    }

    public List<Employee> findEmployeesByEventId(Long eventId) {
        return employeeAssignmentMapper.findEmployeesByEventId(eventId);
    }


    public List<EmployeeAssignment> findByEventId(Long eventId) {
        return employeeAssignmentMapper.findByEventId(eventId);
    }

    public EmployeeAssignment findByEventIdAndEmployeeId(Long eventId, Long employeeId) {
        return employeeAssignmentMapper.findByEventIdAndEmployeeId(eventId, employeeId);
    }


    public List<EmployeeAssignment> findAll() {
        List<EmployeeAssignment> employeeAssignments = employeeAssignmentMapper.findAll();

        for (EmployeeAssignment employeeAssignment : employeeAssignments) {
            if (!employeeAssignmentIdentityMap.contains(employeeAssignment.getId())) {
                employeeAssignmentIdentityMap.add(employeeAssignment.getId(), employeeAssignment);
            }
        }

        return employeeAssignments;
    }


    public EmployeeAssignment findById(Long id) {
        if (employeeAssignmentIdentityMap.contains(id)) {
            return employeeAssignmentIdentityMap.get(id);
        }

        EmployeeAssignment employeeAssignment = employeeAssignmentMapper.findById(id);
        if (employeeAssignment != null) {
            employeeAssignmentIdentityMap.add(id, employeeAssignment);
        }
        return employeeAssignment;
    }


    public EmployeeAssignment save(EmployeeAssignment employeeAssignment) {
        unitOfWork.registerNew(employeeAssignment);
        unitOfWork.commit();
        employeeAssignmentIdentityMap.add(employeeAssignment.getId(), employeeAssignment);
        return employeeAssignment;
    }


    public void deleteById(Long id) {
        EmployeeAssignment employeeAssignment = findById(id);
        if (employeeAssignment != null) {
            unitOfWork.registerDeleted(employeeAssignment);
            unitOfWork.commit();
            employeeAssignmentIdentityMap.remove(id);
        }
    }
}
