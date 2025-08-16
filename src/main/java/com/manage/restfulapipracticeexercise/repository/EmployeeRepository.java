package com.manage.restfulapipracticeexercise.repository;

import com.manage.restfulapipracticeexercise.model.Employee;
import com.manage.restfulapipracticeexercise.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Iterable<Employee> findByName(String name);
}
