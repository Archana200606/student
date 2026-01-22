package com.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.student.model.Student;
import com.student.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public void register(Student s) {
        repo.save(s);
    }

    public Student login(String email, String password) {
        return repo.findByEmailAndPassword(email, password);
    }
}
