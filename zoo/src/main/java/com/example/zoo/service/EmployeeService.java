package com.example.zoo.service;

import com.example.zoo.identityMap.IdentityMap;
import com.example.zoo.identityMap.IdentityMapManager;
import com.example.zoo.mapper.EmployeeMapper;
import com.example.zoo.model.Employee;
import com.example.zoo.unitofwork.UnitOfWork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeMapper employeeMapper;
    private final UnitOfWork unitOfWork;
    private final IdentityMap<Employee> employeeIdentityMap;

    @Autowired
    public EmployeeService(EmployeeMapper employeeMapper, UnitOfWork unitOfWork, IdentityMap<Employee> employeeIdentityMap) {
        this.employeeMapper = employeeMapper;
        this.unitOfWork = unitOfWork;
        this.employeeIdentityMap = employeeIdentityMap;
    }

    public List<Employee> findAll() {
        return employeeMapper.findAll();
    }

    @Autowired
    private IdentityMapManager identityMapManager;

    public Employee findById(Long id) {
        IdentityMap<Employee> employeeMap = identityMapManager.getEmployeeMap();
        if (employeeMap.contains(id)) {
            return employeeMap.get(id);
        }
        Employee employee = employeeMapper.findById(id);
        if (employee != null) {
            employeeMap.add(id, employee);
        }
        return employee;
    }




    public Employee save(Employee employee) {
        unitOfWork.registerNew(employee);
        unitOfWork.commit();
        employeeIdentityMap.add(employee.getEmployeeId(), employee);
        return employee;
    }

    public void deleteById(Long id) {
        Employee employee = findById(id);
        if (employee != null) {
            unitOfWork.registerDeleted(employee);
            unitOfWork.commit();
            employeeIdentityMap.remove(id);
        }
    }

    public Employee findEmployeeByUsername(String username) {
        return employeeMapper.findByUsername(username);
    }
}
