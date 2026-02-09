package org.cic.ordermanagement.model.repository;

import org.cic.ordermanagement.model.Customer;
import org.springframework.data.repository.CrudRepository;

import java.time.Instant;
import java.util.Optional;

public interface CustomerRepository extends CrudRepository<Customer, Integer> {

    Optional<Customer> findByEmailIgnoreCase(String email);

    Optional<Customer> findByPhone(String phone);

    Customer findByEmail(String email);
}
