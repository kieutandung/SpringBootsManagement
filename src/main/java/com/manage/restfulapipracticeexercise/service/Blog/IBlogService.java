package com.manage.restfulapipracticeexercise.service.Blog;

import com.manage.restfulapipracticeexercise.model.Blog;
import com.manage.restfulapipracticeexercise.model.Book;
import com.manage.restfulapipracticeexercise.service.IGenerateService;

public interface IBlogService extends IGenerateService<Blog> {
    Iterable<Blog> findByTitle(String title);
}
