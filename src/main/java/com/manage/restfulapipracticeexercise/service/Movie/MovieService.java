package com.manage.restfulapipracticeexercise.service.Movie;

import com.manage.restfulapipracticeexercise.model.Movie;
import com.manage.restfulapipracticeexercise.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MovieService implements IMovieService{
    @Autowired
    private MovieRepository movieRepository;

    @Override
    public Iterable<Movie> findAll() {
        return movieRepository.findAll();
    }

    @Override
    public Optional<Movie> findById(Long id) {
        return findById(id);
    }

    @Override
    public Movie save(Movie t) {
        return movieRepository.save(t);
    }

    @Override
    public void remove(Long id) {
        movieRepository.deleteById(id);
    }

    @Override
    public Iterable<Movie> findByTitle(String name) {
        return movieRepository.findByTitle(name);
    }
}
