package com.manage.restfulapipracticeexercise.service.BusTicket;

import com.manage.restfulapipracticeexercise.model.BusTicket;
import com.manage.restfulapipracticeexercise.service.IGenerateService;

public interface IBusTicketService extends IGenerateService<BusTicket> {
    Iterable<BusTicket> findByCustomerName(String name);

}
