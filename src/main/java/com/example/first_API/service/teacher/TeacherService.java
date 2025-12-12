package com.example.first_API.service.teacher;

import com.example.first_API.entity.Teacher;

import java.util.List;

public interface TeacherService {
    Teacher saveTeacher(Teacher teacher);

    Teacher updateTeacher(Long id, Teacher teacher);

    List<Teacher> getAllTeachers();

    Teacher getTeacherById(Long id);

    void deleteTeacher(Long id);
}
