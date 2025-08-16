package com.manage.restfulapipracticeexercise.service.Classroom;

import com.manage.restfulapipracticeexercise.model.Classroom;
import com.manage.restfulapipracticeexercise.service.IGenerateService;

public interface IClassRoomService extends IGenerateService<Classroom> {
    Iterable<Classroom> findByClassName(String name);
}
