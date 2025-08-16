package com.manage.restfulapipracticeexercise.service;

import java.util.Optional;

public interface IGenerateService<I> {
    Iterable<I> findAll();

    Optional<I> findById(Long id);

    I save(I t);

    void remove(Long id);

}
