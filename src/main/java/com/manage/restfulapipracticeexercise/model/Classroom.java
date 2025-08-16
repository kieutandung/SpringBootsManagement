package com.manage.restfulapipracticeexercise.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "classroom")
public class Classroom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long classId;
    private String className, teacherName, schedule;
    @OneToMany(mappedBy = "classroom" , cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Student> students;

    public Classroom(Long classId, String className, String teacherName, String schedule, List<Student> students) {
        this.classId = classId;
        this.className = className;
        this.teacherName = teacherName;
        this.schedule = schedule;
        this.students = students;
    }

    public Classroom() {
    }

    public Long getClassId() {
        return classId;
    }

    public void setClassId(Long classId) {
        this.classId = classId;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
