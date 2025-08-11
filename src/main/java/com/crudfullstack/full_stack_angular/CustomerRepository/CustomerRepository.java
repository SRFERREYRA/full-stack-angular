package com.crudfullstack.full_stack_angular.CustomerRepository;

import com.crudfullstack.full_stack_angular.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository <Customer, Integer> {
}

