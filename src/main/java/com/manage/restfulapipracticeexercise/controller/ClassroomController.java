package com.manage.restfulapipracticeexercise.controller;

import com.manage.restfulapipracticeexercise.model.Classroom;
import com.manage.restfulapipracticeexercise.service.Classroom.IClassRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/classroom")
public class ClassroomController {
    @Autowired
    private IClassRoomService classRoomService;
    @GetMapping
    public ResponseEntity<Iterable<Classroom>> findAll(){
        List<Classroom> classrooms = (List<Classroom>) classRoomService.findAll();
        if (classrooms.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else {
            return new ResponseEntity<>(classrooms,HttpStatus.OK);
        }
    }
    @PostMapping("/add")
    public ResponseEntity<Classroom> add(@RequestBody Classroom classroom) {
        Optional<Classroom> save = Optional.ofNullable(classRoomService.save(classroom));
        if (save.isPresent()) {
            return new ResponseEntity<>(save.get(), HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Classroom> update(@PathVariable Long id, @RequestBody Classroom classroom) {
        Optional<Classroom> update = classRoomService.findById(id);
        if (update.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        classroom.setClassId(id);
        Classroom updateClassroom = classRoomService.save(classroom);
        return new ResponseEntity<>(updateClassroom, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (classRoomService.findById(id).isPresent()) {
            classRoomService.remove(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Classroom>> search(@RequestParam String name) {
        List<Classroom> classrooms = (List<Classroom>) classRoomService.findByClassName(name);
        if (classrooms.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(classrooms, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Classroom> getDetails(@PathVariable Long id) {
        Optional<Classroom> classroom = classRoomService.findById(id);
        if (classroom.isPresent()) {
            return new ResponseEntity<>(classroom.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
