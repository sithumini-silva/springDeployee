package org.example.springdeployeement.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.springdeployeement.entity.Customer;
import org.example.springdeployeement.repo.CustomerRepo;
import org.example.springdeployeement.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepo customerRepo;

    public CustomerServiceImpl(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    @Override
    public List<Customer> getAllCustomer() {
        return customerRepo.findAll();
    }

    @Override
    public Customer getCustomerById(Integer id) {
        return customerRepo.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Product not found: " + id)
        );
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        Customer existProduct = getCustomerById(customer.getId());
        existProduct.setName(customer.getName());
        existProduct.setAddress(customer.getAddress());
        return customerRepo.save(existProduct);
    }

    @Override
    public void deleteCustomer(Integer id) {
        Customer product = getCustomerById(id);
        customerRepo.delete(product);
    }
}
