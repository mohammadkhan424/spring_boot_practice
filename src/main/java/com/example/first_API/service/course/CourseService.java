package com.example.first_API.service.course;

import com.example.first_API.entity.Course;

import java.util.List;

public interface CourseService {
    Course createCourse(Course course);
    Course updateCourse(Long id, Course course);
    Course getCourse(Long id);
    List<Course> getAllCourses();
    void deleteCourse(Long id);
}
