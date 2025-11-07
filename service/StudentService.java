package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    @Transactional
    public void addStudent(Student student) {
        repository.save(student);
    }

    @Transactional(readOnly = true)
    public Student getStudent(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @Transactional
    public void updateStudent(Student student) {
        repository.update(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        repository.delete(id);
    }
}
