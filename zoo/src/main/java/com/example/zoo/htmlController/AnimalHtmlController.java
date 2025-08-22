package com.example.zoo.htmlController;

import com.example.zoo.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/animals")
public class AnimalHtmlController {

    @Autowired
    private AnimalService animalService;

    @GetMapping
    public String listAnimals(Model model) {
        model.addAttribute("animals", animalService.findAll());
        return "animal-list";
    }

    @GetMapping("/{id}")
    public String getAnimal(@PathVariable Long id, Model model) {
        model.addAttribute("animal", animalService.findById(id));
        return "animal-details";
    }
}