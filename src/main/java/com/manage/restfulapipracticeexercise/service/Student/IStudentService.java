package com.manage.restfulapipracticeexercise.service.Student;

import com.manage.restfulapipracticeexercise.model.Student;
import com.manage.restfulapipracticeexercise.service.IGenerateService;

public interface IStudentService extends IGenerateService<Student> {
    Iterable<Student> findByName(String name);
}
