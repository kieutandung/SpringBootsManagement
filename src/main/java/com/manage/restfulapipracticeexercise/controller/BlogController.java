package com.manage.restfulapipracticeexercise.controller;

import com.manage.restfulapipracticeexercise.model.Blog;
import com.manage.restfulapipracticeexercise.model.Order;
import com.manage.restfulapipracticeexercise.service.Blog.IBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/blog")
public class BlogController {
    @Autowired
    private IBlogService blogService;
    @GetMapping
    public ResponseEntity<Iterable<Blog>> findAll(){
        List<Blog> blogs = (List<Blog>) blogService.findAll();
        if (blogs.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else {
            return new ResponseEntity<>(blogs,HttpStatus.OK);
        }
    }
    @PostMapping("/add")
    public ResponseEntity<Blog> add(@RequestBody Blog blog) {
        Optional<Blog> save = Optional.ofNullable(blogService.save(blog));
        if (save.isPresent()) {
            return new ResponseEntity<>(save.get(), HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Blog> update(@PathVariable Long id, @RequestBody Blog blog) {
        Optional<Blog> update = blogService.findById(id);
        if (update.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        blog.setPostId(id);
        Blog updateBlog = blogService.save(blog);
        return new ResponseEntity<>(updateBlog, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (blogService.findById(id).isPresent()) {
            blogService.remove(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Blog>> search(@RequestParam String title) {
        List<Blog> blogs = (List<Blog>) blogService.findByTitle(title);
        if (blogs.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(blogs, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Blog> getDetails(@PathVariable Long id) {
        Optional<Blog> blog = blogService.findById(id);
        if (blog.isPresent()) {
            return new ResponseEntity<>(blog.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
