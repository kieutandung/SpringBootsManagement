package com.manage.restfulapipracticeexercise.service.Employee;

import com.manage.restfulapipracticeexercise.model.Employee;
import com.manage.restfulapipracticeexercise.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class EmployeeService implements IEmployeeService{
    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public Iterable<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return employeeRepository.findById(id);
    }

    @Override
    public Employee save(Employee t) {
        return employeeRepository.save(t);
    }

    @Override
    public void remove(Long id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public Iterable<Employee> findByName(String name) {
        return employeeRepository.findByName(name);
    }
}
