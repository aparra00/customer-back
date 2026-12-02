package org.aparra00.customer.repository;

import org.aparra00.customer.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CustomerRepository extends JpaRepository<Customer, String> {


}
