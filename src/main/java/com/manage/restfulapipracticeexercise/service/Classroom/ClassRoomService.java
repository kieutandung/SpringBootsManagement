package com.manage.restfulapipracticeexercise.service.Classroom;

import com.manage.restfulapipracticeexercise.model.Classroom;
import com.manage.restfulapipracticeexercise.repository.ClassroomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClassRoomService implements IClassRoomService{
    @Autowired
    private ClassroomRepository classroomRepository;
    @Override
    public Iterable<Classroom> findByClassName(String name) {
        return classroomRepository.findByClassName(name);
    }

    @Override
    public Iterable<Classroom> findAll() {
        return classroomRepository.findAll();
    }

    @Override
    public Optional<Classroom> findById(Long id) {
        return classroomRepository.findById(id);
    }

    @Override
    public Classroom save(Classroom t) {
        return classroomRepository.save(t);
    }


    @Override
    public void remove(Long id) {
        classroomRepository.deleteById(id);
    }
}
