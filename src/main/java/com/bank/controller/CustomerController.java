package com.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bank.entity.Customer;
import com.bank.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    CustomerService service;

    @PostMapping
    public Customer saveCustomer(
            @RequestBody Customer customer){

        return service.saveCustomer(customer);
    }

    @GetMapping
    public List<Customer> getCustomers(){

        return service.getAllCustomers();
    }
}