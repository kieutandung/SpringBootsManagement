package com.manage.restfulapipracticeexercise.controller;

import com.manage.restfulapipracticeexercise.model.Book;
import com.manage.restfulapipracticeexercise.model.Movie;
import com.manage.restfulapipracticeexercise.service.Movie.IMovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/movie")
public class MovieController {
    @Autowired
    private IMovieService movieService;
    @GetMapping
    public ResponseEntity<Iterable<Movie>> findAll(){
        List<Movie> movies = (List<Movie>) movieService.findAll();
        if (movies.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else {
            return new ResponseEntity<>(movies,HttpStatus.OK);
        }
    }
    @PostMapping("/add")
    public ResponseEntity<Movie> add(@RequestBody Movie movie) {
        Optional<Movie> savedMovie = Optional.ofNullable(movieService.save(movie));
        if (savedMovie.isPresent()) {
            return new ResponseEntity<>(savedMovie.get(), HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Movie> update(@PathVariable Long id, @RequestBody Movie movie) {
        Optional<Movie> existingMovie = movieService.findById(id);
        if (existingMovie.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        movie.setId(id);
        Movie updatedMovie = movieService.save(movie);
        return new ResponseEntity<>(updatedMovie, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (movieService.findById(id).isPresent()) {
            movieService.remove(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Movie>> search(@RequestParam String title) {
        List<Movie> movies = (List<Movie>) movieService.findByTitle(title);
        if (movies.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(movies, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getDetails(@PathVariable Long id) {
        Optional<Movie> movie = movieService.findById(id);
        if (movie.isPresent()) {
            return new ResponseEntity<>(movie.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
