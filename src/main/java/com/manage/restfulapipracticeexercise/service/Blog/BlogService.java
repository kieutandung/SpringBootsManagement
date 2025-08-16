package com.manage.restfulapipracticeexercise.service.Blog;

import com.manage.restfulapipracticeexercise.model.Blog;
import com.manage.restfulapipracticeexercise.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BlogService implements IBlogService{
    @Autowired
    private BlogRepository blogRepository;
    @Override
    public Iterable<Blog> findAll() {
        return blogRepository.findAll();
    }

    @Override
    public Optional<Blog> findById(Long id) {
        return blogRepository.findById(id);
    }

    @Override
    public Blog save(Blog t) {
        return blogRepository.save(t);
    }

    @Override
    public void remove(Long id) {
        blogRepository.deleteById(id);
    }

    @Override
    public Iterable<Blog> findByTitle(String title) {
        return blogRepository.findByTitle(title);
    }
}
