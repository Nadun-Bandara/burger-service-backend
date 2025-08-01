package edu.icet.ecom.service.Impl;

import edu.icet.ecom.dto.Customer;
import edu.icet.ecom.entity.CustomerEntity;
import edu.icet.ecom.repository.CustomerRepository;
import edu.icet.ecom.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public boolean add(Customer customer) {
        if (customer == null) {
            return false;
        }
        repository.save(modelMapper.map(customer,CustomerEntity.class));
        return true;
    }

    @Override
    public Customer search(Long id) {
        Optional<CustomerEntity> entity=repository.findById(String.valueOf(id));
        if (entity.isPresent()) {
            return modelMapper.map(entity.get(), Customer.class);
        }
        return null;
    }

    @Override
    public boolean delete(Long id) {
            Optional<CustomerEntity> customerEntity=repository.findById(String.valueOf(id));
            if (customerEntity.isPresent()){
                repository.delete(customerEntity.get());
                return true;
            }
            return false;

    }

    @Override
    public boolean update(Long id, Customer customer) {
        if (id == null || customer == null) {
            return false;
        }

        Optional<CustomerEntity> optionalEntity = repository.findById(String.valueOf(id)); // ID එක Long type නම්

        if (optionalEntity.isPresent()) {
            CustomerEntity existingEntity = optionalEntity.get();

            // update relevant fields
            existingEntity.setName(customer.getName());
            existingEntity.setEmail(customer.getEmail());
            existingEntity.setPhoneNumber(customer.getPhoneNumber());

            repository.save(existingEntity); // Hibernate will update

            return true;
        }

        return false;
    }

    @Override
    public List<Customer> getAll() {
        List<Customer> customerList=new ArrayList<>();
        List<CustomerEntity> customerEntityList=repository.findAll();
        customerEntityList.forEach(customerEntity -> {
            customerList.add(modelMapper.map(customerEntity,Customer.class));
        });
        return customerList;
    }
}
