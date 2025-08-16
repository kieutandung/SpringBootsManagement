package com.manage.restfulapipracticeexercise.repository;

import com.manage.restfulapipracticeexercise.model.Classroom;
import com.manage.restfulapipracticeexercise.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie,Long> {
    Iterable<Movie> findByTitle(String name);

}
