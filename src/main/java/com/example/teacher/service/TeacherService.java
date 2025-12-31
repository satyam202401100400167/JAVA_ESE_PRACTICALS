package com.example.teacher.service;

import com.example.teacher.model.Teacher;
import com.example.teacher.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    private final TeacherRepository repo;

    public TeacherService(TeacherRepository repo) {
        this.repo = repo;
    }

    public Teacher save(Teacher teacher) {
        return repo.save(teacher);
    }

    public List<Teacher> getAll() {
        return repo.findAll();
    }

    public Teacher update(Long id, Teacher updated) {
        Teacher teacher = repo.findById(id).orElseThrow();
        teacher.setName(updated.getName());
        teacher.setSubject(updated.getSubject());
        return repo.save(teacher);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
