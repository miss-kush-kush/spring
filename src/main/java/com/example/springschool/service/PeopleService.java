package com.example.springschool.service;

import com.example.springschool.Person;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import org.springframework.web.context.WebApplicationContext;

import java.util.ArrayList;
import java.util.List;

@Service
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class PeopleService {

    private List<Person> people = new ArrayList<>();

    @PostConstruct
    public void init() {
        people.add(new Person("Anna", "Kowalska"));
        people.add(new Person("Jan", "Nowak"));
    }

    public List<Person> getPeople() {
        return people;
    }


    public void addPerson(Person person) {
        people.add(person);
    }


    public void removePerson(int index) {
        if (index >= 0 && index < people.size()) {
            people.remove(index);
        }
    }

    public Person getPersonById(int id) {
        if (id >= 0 && id < people.size()) {
            return people.get(id);
        }
        return null;
    }

    public void setPerson(int index, Person person) {
        if (index >= 0 && index < people.size()) {
            people.set(index, person);
        }
    }

}
