package com.manage.restfulapipracticeexercise.service.Customer;


import com.manage.restfulapipracticeexercise.model.Customer;
import com.manage.restfulapipracticeexercise.service.IGenerateService;

public interface ICustomerService extends IGenerateService<Customer> {
    Iterable<Customer> findByFullName(String name);

}
