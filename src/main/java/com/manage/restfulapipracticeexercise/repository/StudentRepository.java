package com.manage.restfulapipracticeexercise.repository;

import com.manage.restfulapipracticeexercise.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
    Iterable<Student> findByLastName(String name);
}
