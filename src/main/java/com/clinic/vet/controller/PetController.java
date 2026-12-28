package com.clinic.vet.controller;

import com.clinic.vet.advice.PetNotFoundException;
import com.clinic.vet.model.History.Pet;
import com.clinic.vet.model.History.Visit;
import com.clinic.vet.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

@RestController
public class PetController {

    private final PetRepository repository;
    @Autowired
    private ObjectMapper objectMapper;

    PetController(PetRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/pet/profile")
    Pet profile() {
        return new Pet();
    }

    @GetMapping("/pet")
    List<Pet> all() {
        return repository.findAll();
    }

    @GetMapping("/pet/{id}")
    Pet getPet(@PathVariable long id) {
        return repository.findById(id).orElseThrow(() -> new PetNotFoundException(id));
    }

    @PostMapping("/pet")
    Pet newPet(@RequestBody Pet newPet) {
        return repository.save(newPet);
    }

    @PutMapping("/pet/{id}")
    Pet replacePet(@RequestBody Pet newPet, @PathVariable Long id) {
        return repository.findById(id).map(pet -> {
            pet.setName(newPet.getName());
            pet.setAge(newPet.getAge());
            pet.setLastVisit(new Date());
            return repository.save(pet);
        }).orElseGet(() -> {
            return repository.save(newPet);
        });
    }

    @PatchMapping("/pet/{id}")
    Pet addVisit(@PathVariable Long id, @RequestBody Map<String, Object> updates) {

        return repository.findById(id).map(pet -> {
            if (updates.containsKey("visit")) {
                Visit newVisit = objectMapper.convertValue(updates.get("visit"), Visit.class);
                pet.setLastVisit(newVisit.getVisitDate());
                pet.addVisit(newVisit);
            }
            if (updates.containsKey("name")) {
                System.out.println(updates.get("name").toString());
                pet.setName(updates.get("name").toString());
            }
            if (updates.containsKey("age")) {
                List<?> rawList = (List<?>) updates.get("age");
                short[] age = new short[rawList.size()];
                for (int i = 0; i < rawList.size(); i++) {
                    age[i] = ((Number) rawList.get(i)).shortValue();
                }

                pet.setAge(age);
            }
            return repository.save(pet);
        }).orElseThrow(() -> new PetNotFoundException(id));
    }

    @DeleteMapping("/pet/delete/{id}")
    void deletePet(@PathVariable Long id) {
        repository.deleteById(id);
    }

}
