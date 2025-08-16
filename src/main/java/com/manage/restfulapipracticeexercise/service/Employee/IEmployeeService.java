package com.manage.restfulapipracticeexercise.service.Employee;

import com.manage.restfulapipracticeexercise.model.Employee;
import com.manage.restfulapipracticeexercise.service.IGenerateService;

public interface IEmployeeService extends IGenerateService<Employee> {
    Iterable<Employee> findByName(String name);
}
