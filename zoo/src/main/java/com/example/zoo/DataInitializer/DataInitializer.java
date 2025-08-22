package com.example.zoo.DataInitializer;

import com.example.zoo.mapper.EmployeeAssignmentMapper;
import com.example.zoo.model.*;
import com.example.zoo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final VisitorService visitorService;

    private final EmployeeService employeeService;

    private final ZooAreaService zooAreaService;
    private final EventService eventService;
    private final AnimalService animalService;
    private final ZooManagementService zooservice;

    private final EmployeeAssignmentMapper employeeAssignmentMapper;

    private PasswordEncoder passwordEncoder;

    @Autowired
    public DataInitializer(EmployeeService employeeService,
                           ZooAreaService zooAreaService, EventService eventService, AnimalService animalService,
                           ZooManagementService zooservice,
                           EmployeeAssignmentMapper employeeAssignmentMapper, VisitorService visitorService,
                           PasswordEncoder passwordEncoder) {
        this.employeeService = employeeService;

        this.zooAreaService = zooAreaService;
        this.employeeAssignmentMapper = employeeAssignmentMapper;
        this.eventService = eventService;
        this.animalService = animalService;
        this.zooservice = zooservice;
        this.visitorService = visitorService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (employeeService.findAll().isEmpty()) {

            Animal animal1 = new Animal();

            animal1.setName("Jacob");
            animal1.setAge(1);
            animal1.setGender("male");
            animal1.setSpecies("Dolphin");
            animal1.setHealthState("Good");


            Animal animal2 = new Animal();

            animal2.setName("Claire");
            animal2.setAge(2);
            animal2.setGender("female");
            animal2.setSpecies("Dolphin");
            animal2.setHealthState("Goooood");

            animalService.save(animal1);

            animalService.save(animal2);

            ZooArea area1 = new ZooArea();
            area1.setAreaName("Lion Exhibit");
            area1.setAreaDescription("The lion exhibit area");
            area1.setCapacity(10);
            area1.setState("Open");
            zooAreaService.saveZooArea(area1);

            ZooArea area2 = new ZooArea();
            area2.setAreaName("Aquarium");
            area2.setAreaDescription("Marine animals area");
            area2.setCapacity(5);
            area2.setState("Open");
            zooAreaService.saveZooArea(area2);

            zooservice.addAnimalToZooArea(1L,2L);
            zooservice.addAnimalToZooArea(2L,2L);


            Person person1 = new Person();
            person1.setFirstName("John");
            person1.setSurname("Doe");
            person1.setAge(30);
            person1.setGender("Male");

            Employee emp1 = new Employee();
            emp1.setPerson(person1);
            emp1.setArea(area1);
            emp1.setRole("Zookeeper");
            emp1.setPay(3000);
            emp1.setEmail("john.doe@example.com");
            emp1.setPassword(passwordEncoder.encode("b"));
            emp1.setUsername("b");



            Person person2 = new Person();
            person2.setFirstName("Jane");
            person2.setSurname("Smith");
            person2.setAge(28);
            person2.setGender("Female");

            Employee emp2 = new Employee();
            emp2.setPerson(person2);
            emp2.setArea(area2);
            emp2.setRole("Veterinarian");
            emp2.setPay(4000);
            emp2.setEmail("jane.smith@example.com");
            employeeService.save(emp2);
            employeeService.save(emp1);

            Event event1 = new FeedingEvent();
            event1.setDescription("Animal Feeding");
            event1.setEventTimeFrom(LocalDateTime.now());
            event1.setEventTimeTo(LocalDateTime.now().plusHours(2));


            eventService.save(event1);


            Person person3 = new Person();
            person2.setFirstName("Janess");
            person2.setSurname("Smixxcth");
            person2.setAge(28);
            person2.setGender("Female");


            Visitor v1 = new Visitor();
            v1.setPerson(person3);
            v1.setDateOfVisit(LocalDate.now());

            visitorService.save(v1);

            System.out.println("Sample data added.");
        }
    }
}


