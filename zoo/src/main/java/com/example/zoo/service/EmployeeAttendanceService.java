package com.example.zoo.service;

import com.example.zoo.identityMap.IdentityMap;
import com.example.zoo.mapper.EmployeeAttendanceMapper;
import com.example.zoo.model.EmployeeAttendance;
import com.example.zoo.unitofwork.UnitOfWork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeAttendanceService {

    private final EmployeeAttendanceMapper employeeAttendanceMapper;
    private final UnitOfWork unitOfWork;
    private final IdentityMap<EmployeeAttendance> employeeAttendanceIdentityMap;

    @Autowired
    public EmployeeAttendanceService(EmployeeAttendanceMapper employeeAttendanceMapper, UnitOfWork unitOfWork, IdentityMap<EmployeeAttendance> employeeAttendanceIdentityMap) {
        this.employeeAttendanceMapper = employeeAttendanceMapper;
        this.unitOfWork = unitOfWork;
        this.employeeAttendanceIdentityMap = employeeAttendanceIdentityMap;
    }

    public List<EmployeeAttendance> findAll() {
        return employeeAttendanceMapper.findAll();
    }

    public EmployeeAttendance findById(Long id) {
        if (employeeAttendanceIdentityMap.contains(id)) {
            return employeeAttendanceIdentityMap.get(id);
        }

        EmployeeAttendance employeeAttendance = employeeAttendanceMapper.findById(id);
        if (employeeAttendance != null) {
            employeeAttendanceIdentityMap.add(id, employeeAttendance);
        }
        return employeeAttendance;
    }

    public EmployeeAttendance save(EmployeeAttendance employeeAttendance) {
        unitOfWork.registerNew(employeeAttendance);
        unitOfWork.commit();
        employeeAttendanceIdentityMap.add(employeeAttendance.getId(), employeeAttendance);
        return employeeAttendance;
    }

    public void deleteById(Long id) {
        EmployeeAttendance employeeAttendance = findById(id);
        if (employeeAttendance != null) {
            unitOfWork.registerDeleted(employeeAttendance);
            unitOfWork.commit();
            employeeAttendanceIdentityMap.remove(id);
        }
    }
}
