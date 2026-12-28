package com.clinic.vet.repository;

import com.clinic.vet.model.Customer.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource
public interface CustomerRepository extends PagingAndSortingRepository<Customer, Long>, CrudRepository<Customer, Long> {
    List<Customer> findByLastName(@Param("lastName")String lastName);
    List<Customer> findAll();
}
