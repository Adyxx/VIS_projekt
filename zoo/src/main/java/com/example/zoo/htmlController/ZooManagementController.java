package com.example.zoo.htmlController;

import com.example.zoo.model.*;
import com.example.zoo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Controller
@RequestMapping("/management")
public class ZooManagementController {
    private final VisitorService visitorService;
    private final ZooManagementService zooManagementService;
    private final AnimalService animalService;
    private final ZooAreaService zooAreaService;
    private final EventService eventService;
    private final EmployeeService employeeService;
    private final EmployeeAssignmentService employeeAssignmentService;
    private final AnimalEventService animalEventService;

    @Autowired
    public ZooManagementController(ZooManagementService zooManagementService, AnimalService animalService,
                                   ZooAreaService zooAreaService, VisitorService visitorService,
                                   EventService eventService, EmployeeService employeeService,
                                   EmployeeAssignmentService employeeAssignmentService, AnimalEventService animalEventService) {
        this.zooManagementService = zooManagementService;
        this.animalService = animalService;
        this.zooAreaService = zooAreaService;
        this.visitorService = visitorService;
        this.eventService = eventService;
        this.employeeService = employeeService;
        this.employeeAssignmentService = employeeAssignmentService;
        this.animalEventService = animalEventService;
    }

    @GetMapping
    public String managementPage(Model model) {
        model.addAttribute("animals", animalService.findAll());
        model.addAttribute("zooAreas", zooAreaService.getAllZooAreas());

        model.addAttribute("events", eventService.findAll());
        model.addAttribute("employees", employeeService.findAll());

        List<Object[]> visitorStats = visitorService.getVisitorStatistics();

        List<Map<String, Object>> formattedStats = new ArrayList<>();
        for (Object[] stat : visitorStats) {
            Map<String, Object> statMap = new HashMap<>();
            LocalDate date = (LocalDate) stat[0];
            Long count = (Long) stat[1];

            System.out.println("Visitor Date: " + date + ", Count: " + count);

            statMap.put("date", date);
            statMap.put("count", count);
            formattedStats.add(statMap);
        }

        model.addAttribute("visitorStats", formattedStats);
        return "zoo-management";
    }


    @PostMapping("/createEvent")
    public String createEvent(@RequestParam LocalDateTime eventTimeFrom,
                              @RequestParam LocalDateTime eventTimeTo,
                              @RequestParam String description,
                              @RequestParam String eventType,
                              Model model) {
        if (eventTimeFrom.isAfter(eventTimeTo)) {
            model.addAttribute("error", "End date must be after the start date.");
            return "redirect:/management";
        }

        Event event = null;

        if ("FEEDING".equals(eventType)) {
            event = new FeedingEvent();
        } else if ("VET_CHECK".equals(eventType)) {
            event = new VeterinaryCheckEvent();
        } else {
            model.addAttribute("error", "Invalid event type.");
            return "redirect:/management";
        }

        event.setEventTimeFrom(eventTimeFrom);
        event.setEventTimeTo(eventTimeTo);
        event.setDescription(description);
        event.setPassed(false);

        eventService.save(event);

        model.addAttribute("message", "Event successfully created.");
        return "redirect:/management";
    }


    @PostMapping("/assignAnimalToEvent/{eventId}")
    public String assignAnimalToEvent(@PathVariable Long eventId, @RequestParam Long animalId, Model model) {
        Event event = eventService.findById(eventId);
        Animal animal = animalService.findById(animalId);

        if (event == null || animal == null) {
            model.addAttribute("error", "Event or Animal not found.");
            return "redirect:/management";
        }

        AnimalEvent existingAnimalEvent = animalEventService.findByEventIdAndAnimalId(eventId, animalId);
        if (existingAnimalEvent != null) {
            model.addAttribute("error", "This animal is already assigned to the event.");
            return "redirect:/management";
        }

        AnimalEvent animalEvent = new AnimalEvent();
        animalEvent.setAnimal(animal);
        animalEvent.setEvent(event);

        animalEventService.save(animalEvent);

        model.addAttribute("message", "Animal successfully assigned to the event.");
        return "redirect:/management";
    }
    @PostMapping("/assignEmployeeToEvent/{eventId}")
    public String assignEmployeeToEvent(@PathVariable Long eventId, @RequestParam Long employeeId, Model model) {
        Event event = eventService.findById(eventId);
        Employee employee = employeeService.findById(employeeId);

        if (event == null || employee == null) {
            model.addAttribute("error", "Event or Employee not found.");
            return "redirect:/management";
        }

        EmployeeAssignment existingAssignment = employeeAssignmentService.findByEventIdAndEmployeeId(eventId, employeeId);
        if (existingAssignment != null) {
            model.addAttribute("error", "This employee is already assigned to the event.");
            return "redirect:/management";
        }

        EmployeeAssignment employeeAssignment = new EmployeeAssignment();
        employeeAssignment.setEmployee(employee);
        employeeAssignment.setEvent(event);

        employeeAssignmentService.save(employeeAssignment);

        model.addAttribute("message", "Employee successfully assigned to the event.");
        return "redirect:/management";
    }

    @GetMapping("/events/{eventId}/employees")
    public String getEventEmployees(@PathVariable Long eventId, Model model) {
        Event event = eventService.findById(eventId);
        if (event == null) {
            model.addAttribute("error", "Event not found.");
            return "redirect:/management";
        }

        model.addAttribute("employees", event.getEmployees());
        return "event-employees";
    }

    @GetMapping("/events/{eventId}/animals")
    public String getEventAnimals(@PathVariable Long eventId, Model model) {
        Event event = eventService.findById(eventId);
        if (event == null) {
            model.addAttribute("error", "Event not found.");
            return "redirect:/management";
        }

        model.addAttribute("animals", event.getAnimals());
        return "event-animals";
    }


    @PostMapping("/deleteEvent/{eventId}")
    public String deleteEvent(@PathVariable Long eventId) {
        eventService.deleteById(eventId);
        return "redirect:/management";
    }


    @PostMapping("/addAnimal")
    public String addAnimal(@RequestParam String name,
                            @RequestParam int age,
                            @RequestParam String gender,
                            @RequestParam String species,
                            @RequestParam String healthState,
                            @RequestParam Long areaId,
                            Model model) {
        try {
            ZooArea zooArea = zooAreaService.getZooAreaById(areaId);
            if (zooArea == null) {
                model.addAttribute("error", "Zoo area not found.");
                return "redirect:/management";
            }

            Animal animal = new Animal();
            animal.setName(name);
            animal.setAge(age);
            animal.setGender(gender);
            animal.setSpecies(species);
            animal.setHealthState(healthState);
            animal.setArea(zooArea);

            animalService.save(animal);

            model.addAttribute("message", "Animal added successfully.");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add animal: " + e.getMessage());
        }
        return "redirect:/management";
    }

    @PostMapping("/addZooArea")
    public String addZooArea(@RequestParam String areaName,
                             @RequestParam int capacity,
                             Model model) {
        try {
            ZooArea zooArea = new ZooArea();
            zooArea.setAreaName(areaName);
            zooArea.setCapacity(capacity);

            zooAreaService.saveZooArea(zooArea);

            model.addAttribute("message", "Zoo area added successfully.");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add zoo area: " + e.getMessage());
        }
        return "redirect:/management";
    }

    @PostMapping("/deleteAnimal/{id}")
    public String deleteAnimal(@PathVariable Long id, Model model) {
        try {
            animalService.deleteById(id);
            model.addAttribute("message", "Animal deleted successfully.");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to delete animal: " + e.getMessage());
        }
        return "redirect:/management";
    }


    @PostMapping("/deleteZooArea/{id}")
    public String deleteZooArea(@PathVariable Long id, Model model) {
        try {
            zooAreaService.deleteZooAreaById(id);
            model.addAttribute("message", "Zoo area deleted successfully.");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to delete zoo area: " + e.getMessage());
        }
        return "redirect:/management";
    }

    @GetMapping("/assign/{animalId}/{areaId}")
    public String assignAnimalToZooArea(@PathVariable Long animalId, @PathVariable Long areaId, Model model) {
        try {
            zooManagementService.addAnimalToZooArea(animalId, areaId);
            model.addAttribute("message", "Animal successfully assigned to zoo area.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            model.addAttribute("error", e.getMessage());
        }

        return "redirect:/management";
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportData(@RequestParam String fileName, @RequestParam String fileFormat) throws IOException {
        List<Animal> animals = animalService.findAll();
        List<ZooArea> zooAreas = zooAreaService.getAllZooAreas();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Writer writer = new OutputStreamWriter(baos);

        if ("csv".equalsIgnoreCase(fileFormat)) {
            writeCsvData(writer, animals, zooAreas);
        } else if ("txt".equalsIgnoreCase(fileFormat)) {
            writeTxtData(writer, animals, zooAreas);
        }

        writer.flush();
        byte[] data = baos.toByteArray();

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=" + fileName + "." + fileFormat);

        return ResponseEntity.ok()
                .headers(headers)
                .body(data);
    }

    private void writeCsvData(Writer writer, List<Animal> animals, List<ZooArea> zooAreas) throws IOException {
        writer.write("Animal ID,Species,Zoo Area,Area Name,Capacity\n");
        for (Animal animal : animals) {
            String areaName = (animal.getArea() != null) ? animal.getArea().getAreaName() : "No area assigned";
            String areaCapacity = (animal.getArea() != null) ? String.valueOf(animal.getArea().getCapacity()) : "N/A";
            writer.write(animal.getId() + "," + animal.getSpecies() + "," + areaName + "," + areaCapacity + "\n");
        }
    }

    private void writeTxtData(Writer writer, List<Animal> animals, List<ZooArea> zooAreas) throws IOException {
        writer.write("Animal List:\n");
        for (Animal animal : animals) {
            String areaName = (animal.getArea() != null) ? animal.getArea().getAreaName() : "No area assigned";
            String areaCapacity = (animal.getArea() != null) ? String.valueOf(animal.getArea().getCapacity()) : "N/A";
            writer.write("ID: " + animal.getId() + " - Species: " + animal.getSpecies() + " - Area: " + areaName + " - Capacity: " + areaCapacity + "\n");
        }
    }


}

