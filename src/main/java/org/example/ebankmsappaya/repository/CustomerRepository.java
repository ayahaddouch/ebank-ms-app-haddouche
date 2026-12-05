package org.example.ebankmsappaya.repository;

import org.example.ebankmsappaya.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
