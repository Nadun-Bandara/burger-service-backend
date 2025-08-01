package edu.icet.ecom.service;

import edu.icet.ecom.dto.Customer;

import java.util.List;

public interface CustomerService {
    public boolean add(Customer customer);

    Customer search(Long id);

    boolean delete(Long id);

    boolean update(Long id,Customer Customer);

    List<Customer> getAll();
}
