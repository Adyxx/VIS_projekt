package com.example.zoo.controller;

import com.example.zoo.model.Employee;
import com.example.zoo.model.Person;
import com.example.zoo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistrationController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String showRegistrationForm() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String firstName,
            @RequestParam String surname,
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String gender,
            @RequestParam String email,
            @RequestParam String role) {

        Person person = new Person();
        person.setFirstName(firstName);
        person.setSurname(surname);
        person.setAge(age);
        person.setGender(gender);

        Employee employee = new Employee();
        employee.setUsername(username.toLowerCase());
        employee.setPassword(passwordEncoder.encode(password));
        employee.setPerson(person);
        employee.setEmail(email);
        employee.setRole(role);

        employeeService.save(employee);

        return "redirect:/login";
    }
}
