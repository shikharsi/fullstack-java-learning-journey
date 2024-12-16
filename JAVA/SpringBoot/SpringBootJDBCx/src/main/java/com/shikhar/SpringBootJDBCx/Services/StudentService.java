package com.shikhar.SpringBootJDBCx.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shikhar.SpringBootJDBCx.Model.Student;
import com.shikhar.SpringBootJDBCx.Repository.StudentRepo;

@Service
public class StudentService {

    private StudentRepo stuRepo;

    public StudentRepo getStuRepo() {
        return stuRepo;
    }

    @Autowired
    public void setStuRepo(StudentRepo stuRepo) {
        this.stuRepo = stuRepo;
    }

    public void addStudent(Student s){
        stuRepo.save(s);
        // System.out.println(s.toString());
    }

    public List<Student> getStudents() {
        return stuRepo.findAll();
    }
}
