package com.manage.restfulapipracticeexercise.repository;

import com.manage.restfulapipracticeexercise.model.Blog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogRepository extends JpaRepository<Blog,Long> {
    Iterable<Blog> findByTitle(String title);
}
