package com.clinic.vet.controller;

import com.clinic.vet.advice.PetNotFoundException;
import com.clinic.vet.model.Customer.Customer;
import com.clinic.vet.model.History.Pet;
import com.clinic.vet.model.History.Visit;
import com.clinic.vet.repository.CustomerRepository;
import com.clinic.vet.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@RestController
public class CustomerController {

    private final CustomerRepository repository;
    private final PetRepository petRepository;

    @Autowired
    private ObjectMapper objectMapper;

    CustomerController(CustomerRepository repository,PetRepository petRepository) {
        this.repository = repository;
        this.petRepository=petRepository;
    }

    @GetMapping("/customer")
    public List<Customer> getCustomers() {
        return repository.findAll();
    }
    @GetMapping("/customer/{id}")
    public Customer getCustomer(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(()->new PetNotFoundException(id));
    }

    @PostMapping("/customer")
    public Customer createCustomer(@RequestBody Customer customer) {
        return repository.save(customer);
    }

    @PostMapping("/customerbulk")
    public HttpStatus addListCustomers(@RequestBody List<Customer> customers){
        repository.saveAll(customers);
        return HttpStatus.CREATED;
    }

    @PatchMapping("/customer/{id}")
    Customer addAnimal(@PathVariable Long id, @RequestBody Map<String, Object> updates) {

        return repository.findById(id).map(customer -> {
            if (updates.containsKey("pet_id")){
                Long pet_id = objectMapper.convertValue(updates.get("pet_id"),Long.class);
                customer.addAnimal(petRepository.findById(pet_id).orElseThrow(()->new PetNotFoundException(pet_id)));
            }
            if (updates.containsKey("pet")) {
                Pet pet = objectMapper.convertValue(updates.get("pet"), Pet.class);
                pet.setLastVisit(pet.getLastVisit());
                customer.addAnimal(pet);
            }
            return repository.save(customer);
        }).orElseThrow(() -> new PetNotFoundException(id));
    }


}
