package com.clinic.vet.repository;


import com.clinic.vet.model.History.Pet;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(collectionResourceRel="pets",path="pets")
public interface PetRepository extends PagingAndSortingRepository<Pet, Long>, CrudRepository<Pet, Long> {

    List<Pet> findAll();
}
