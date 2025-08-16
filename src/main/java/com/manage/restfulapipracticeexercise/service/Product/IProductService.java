package com.manage.restfulapipracticeexercise.service.Product;


import com.manage.restfulapipracticeexercise.model.Product;
import com.manage.restfulapipracticeexercise.service.IGenerateService;

public interface IProductService extends IGenerateService<Product> {
    Iterable<Product> findByName(String name);
}
