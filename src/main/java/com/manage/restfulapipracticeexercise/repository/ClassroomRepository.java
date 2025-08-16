package com.manage.restfulapipracticeexercise.repository;

import com.manage.restfulapipracticeexercise.model.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassroomRepository extends JpaRepository<Classroom,Long> {
    Iterable<Classroom> findByClassName(String name);
}
