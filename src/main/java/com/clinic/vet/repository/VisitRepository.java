package com.clinic.vet.repository;

import com.clinic.vet.model.History.Visit;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel = "visit", path = "visit")
public interface VisitRepository extends PagingAndSortingRepository<Visit, Long>, CrudRepository<Visit, Long> {
}
