package com.example.zoo.service;

import com.example.zoo.model.Employee;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {


    private final EmployeeService employeeService;

    public CustomUserDetailsService(EmployeeService employeeService) {

        this.employeeService = employeeService;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Employee employee = employeeService.findEmployeeByUsername(username);
        if (employee == null) {
            throw new UsernameNotFoundException("Employee with username " + username + " not found.");
        }

        return new org.springframework.security.core.userdetails.User(
                employee.getUsername(),
                employee.getPassword(),
                employee.isEnabled(),
                employee.isAccountNonExpired(),
                employee.isCredentialsNonExpired(),
                employee.isAccountNonLocked(),
                employee.getAuthorities()
        );
    }
}
