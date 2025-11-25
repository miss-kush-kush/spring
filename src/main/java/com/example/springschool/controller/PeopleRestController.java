package com.example.springschool.controller;

import com.example.springschool.Person;
import com.example.springschool.service.PeopleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PeopleRestController {

    private final PeopleService peopleService;

    public PeopleRestController(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    // GET ALL PEOPLE
    @GetMapping
    public List<Person> getAll() {
        return peopleService.getPeople();
    }

    // GET ONE PERSON BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Person> getPerson(@PathVariable int id) {
        Person person = peopleService.getPersonById(id);
        if (person == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(person);
    }

    // ADD PERSON (JSON)
    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        peopleService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    // UPDATE PERSON BY ID
    @PutMapping("/{id}")
    public ResponseEntity<Person> updatePerson(@PathVariable int id, @RequestBody Person updated) {
        Person existing = peopleService.getPersonById(id);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        peopleService.setPerson(id, updated);
        return ResponseEntity.ok(updated);
    }

    // DELETE PERSON BY ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable int id) {
        Person existing = peopleService.getPersonById(id);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        peopleService.removePerson(id);
        return ResponseEntity.noContent().build();
    }
}
