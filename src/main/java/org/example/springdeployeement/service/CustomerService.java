package org.example.springdeployeement.service;

import org.example.springdeployeement.entity.Customer;

import java.util.List;

public interface CustomerService {
    List<Customer> getAllCustomer();
    Customer getCustomerById(Integer id);
    Customer createCustomer(Customer product);
    Customer updateCustomer(Customer product);
    void deleteCustomer(Integer id);

}
