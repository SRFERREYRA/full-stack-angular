package com.crudfullstack.full_stack_angular.controller;

import com.crudfullstack.full_stack_angular.entity.Customer;
import com.crudfullstack.full_stack_angular.service.CustomerService;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tabla")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    
    @PostMapping("/create")
    public Customer save(@RequestBody Customer customer){
    return customerService.save(customer);
    }
    
    @GetMapping
     public List<Customer> findAll(){
     return customerService.findAll();     
     }
     
      @GetMapping("/{id}")
     public Customer findById(@PathVariable Integer id){
     return customerService.findById(id);
     }
     
         @DeleteMapping("/{id}")
     public Customer deleteById(@PathVariable Integer id){
     return customerService.findById(id);
     }
     
     
     @PutMapping
      public Customer update(@RequestBody Customer customer){
          Customer customerDb = customerService.findById(customer.getId());
          customerDb.setFirstName(customer.getFirstName());
           customerDb.setLastName(customer.getLastName());
           customerDb.setEmail(customer.getEmail());
     return customerService.update(customerDb);
     }
}
