package com.manage.restfulapipracticeexercise.service.Student;

import com.manage.restfulapipracticeexercise.model.Book;
import com.manage.restfulapipracticeexercise.model.Student;
import com.manage.restfulapipracticeexercise.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class StudentService implements IStudentService{
    @Autowired
    private StudentRepository studentRepository;
    @Override
    public Iterable<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    @Override
    public Student save(Student t) {
        return studentRepository.save(t);
    }

    @Override
    public void remove(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public Iterable<Student> findByName(String name) {
        return studentRepository.findByLastName(name);
    }
}
