package com.rehaan.OrderApp.service;

import com.rehaan.OrderApp.dto.CreateCustomerRequest;
import com.rehaan.OrderApp.exception.ResourceNotFoundException;
import com.rehaan.OrderApp.model.Customer;
import com.rehaan.OrderApp.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer createCustomer(
            CreateCustomerRequest request) {

        Customer customer = new Customer();

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhoneNo(request.getPhoneNo());
        customer.setAddress(request.getAddress());

        return repository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomerById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found : " + id));
    }

    public Customer updateCustomer(
            Long id,
            CreateCustomerRequest request) {

        Customer customer =
                getCustomerById(id);

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhoneNo(request.getPhoneNo());
        customer.setAddress(request.getAddress());

        return repository.save(customer);
    }

    public void deleteCustomer(Long id) {

        Customer customer =
                getCustomerById(id);

        repository.delete(customer);
    }
}