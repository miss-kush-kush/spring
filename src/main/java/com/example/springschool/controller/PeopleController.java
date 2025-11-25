package com.example.springschool.controller;

import com.example.springschool.Person;
import com.example.springschool.service.PeopleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PeopleController {

    private final PeopleService peopleService;

    public PeopleController(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    // LIST ALL
    @GetMapping("/people")
    public String listPeople(Model model) {
        model.addAttribute("people", peopleService.getPeople());
        return "people";
    }

    // ADD FORM
    @GetMapping("/people/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "add";
    }

    // ADD PERSON
    @PostMapping("/people/add")
    public String addPerson(Person person) {
        peopleService.addPerson(person);
        return "redirect:/people";
    }

    // VIEW PERSON BY INDEX
    @GetMapping("/people/{index}")
    public String showPerson(@PathVariable int index, Model model) {
        Person person = peopleService.getPersonById(index);
        if (person == null) {
            return "notfound";
        }
        model.addAttribute("person", person);
        model.addAttribute("index", index);
        return "show";
    }

    // EDIT FORM
    @GetMapping("/people/{index}/edit")
    public String showEditForm(@PathVariable int index, Model model) {
        Person person = peopleService.getPersonById(index);
        if (person == null) {
            return "notfound";
        }
        model.addAttribute("person", person);
        model.addAttribute("index", index);
        return "edit";
    }

    // EDIT PERSON
    @PostMapping("/people/{index}/edit")
    public String editPerson(@PathVariable int index, Person person) {
        peopleService.setPerson(index, person);
        return "redirect:/people";
    }

    // DELETE PERSON
    @PostMapping("/people/{index}/delete")
    public String deletePerson(@PathVariable int index) {
        peopleService.removePerson(index);
        return "redirect:/people";
    }
}
