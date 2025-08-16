package com.manage.restfulapipracticeexercise.service.Customer;

import com.manage.restfulapipracticeexercise.model.Customer;
import com.manage.restfulapipracticeexercise.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService implements ICustomerService{
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Iterable<Customer> findAll() {
        return customerRepository.findAll();
    }
    @Override
    public Optional<Customer> findById(Long id) {
        return customerRepository.findById(id);
    }
    @Override
    public Customer save(Customer t) {
        return customerRepository.save(t);
    }
    @Override
    public void remove(Long id) {
        customerRepository.deleteById(id);
    }
    @Override
    public Iterable<Customer> findByFullName(String name) {
        return customerRepository.findByFullName(name);
    }
}
