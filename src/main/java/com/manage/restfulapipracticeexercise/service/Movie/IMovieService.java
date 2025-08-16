package com.manage.restfulapipracticeexercise.service.Movie;

import com.manage.restfulapipracticeexercise.model.Movie;
import com.manage.restfulapipracticeexercise.service.IGenerateService;

public interface IMovieService extends IGenerateService<Movie> {
    Iterable<Movie> findByTitle(String name);
}
