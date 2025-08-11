package com.crudfullstack.full_stack_angular.service;


import com.crudfullstack.full_stack_angular.entity.Customer;
import java.util.List;

public interface CustomerService {
    Customer save(Customer customer);
    List<Customer> findAll();
    Customer findById (Integer id);
    void deleteById(Integer id);
    Customer update(Customer customer);
}