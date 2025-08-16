package com.manage.restfulapipracticeexercise.service.Book;

import com.manage.restfulapipracticeexercise.model.Book;
import com.manage.restfulapipracticeexercise.service.IGenerateService;

public interface IBookService extends IGenerateService<Book> {
    Iterable<Book> findByName(String name);
}
