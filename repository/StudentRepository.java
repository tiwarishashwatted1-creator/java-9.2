package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Student student) {
        entityManager.persist(student);
    }

    public Student findById(Long id) {
        return entityManager.find(Student.class, id);
    }

    public List<Student> findAll() {
        return entityManager.createQuery("from Student", Student.class).getResultList();
    }

    public void update(Student student) {
        entityManager.merge(student);
    }

    public void delete(Long id) {
        Student s = findById(id);
        if (s != null) entityManager.remove(s);
    }
}
