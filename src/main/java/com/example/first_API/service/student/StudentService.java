package com.example.first_API.service.student;

import com.example.first_API.entity.Student;

import java.util.List;


public interface StudentService {
    Student createStudent(Student student);
    Student updateStudent(Long id, Student student);
    Student getStudent(Long id);
    List<Student> getAllStudents();
    void deleteStudent(Long id);
    Student enrollCourse(Long studentId, Long courseId);
    Student removeCourse(Long studentId, Long courseId);
}
