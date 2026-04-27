package com.miniproject.sms.service;

import com.miniproject.sms.dao.StudentDao;
import com.miniproject.sms.model.Student;

import java.util.List;
import java.util.Optional;

public class StudentService {
    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public void seedData() {
        studentDao.insertSampleDataIfEmpty();
    }

    public void addStudent(String name, int age, String course) {
        studentDao.addStudent(new Student(name, age, course));
    }

    public List<Student> getAllStudents() {
        return studentDao.getAllStudents();
    }

    public Optional<Student> getStudentById(int id) {
        return studentDao.getStudentById(id);
    }

    public void updateStudent(int id, String name, int age, String course) {
        studentDao.updateStudent(new Student(id, name, age, course));
    }

    public void deleteStudent(int id) {
        studentDao.deleteStudent(id);
    }
}

