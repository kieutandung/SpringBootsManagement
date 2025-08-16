package com.manage.restfulapipracticeexercise.service.Order;

import com.manage.restfulapipracticeexercise.model.Order;
import com.manage.restfulapipracticeexercise.service.IGenerateService;

public interface IOrderService extends IGenerateService<Order> {
    Iterable<Order> findByOrderId(Long id);
}
