package edu.icet.ecom.controller;

import edu.icet.ecom.dto.Customer;
import edu.icet.ecom.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService service;

    @PostMapping("/addcustomer")
    public boolean add(@RequestBody Customer customer){
        return service.add(customer);
    }

    @GetMapping("/search/{id}")
    public Customer search(@PathVariable Long id){
        return service.search(id);
    }
    @DeleteMapping("/delete/{id}")
    public boolean delete(@PathVariable Long id){
        return service.delete(id);
    }
    @PatchMapping("/update/{id}")
    public boolean update(@PathVariable Long id, @RequestBody Customer customer){
        return service.update(id,customer);
    }
    @GetMapping("/getAll")
    public List<Customer> getAll(){
        return service.getAll();
    }
}
