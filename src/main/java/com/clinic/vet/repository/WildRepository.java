package com.clinic.vet.repository;


import com.clinic.vet.model.History.Pet;
import com.clinic.vet.model.History.Wild;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel = "wild", path = "wild")
public interface WildRepository extends PagingAndSortingRepository<Wild, Long>, CrudRepository<Wild, Long> {
}
