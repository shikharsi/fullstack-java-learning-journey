package com.shikhar.spring_boot_rest.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shikhar.spring_boot_rest.model.JobPost;
import com.shikhar.spring_boot_rest.repo.JobRepo;

@Service
public class JobService {
    

    List<JobPost> jobs = new ArrayList<>(List.of(new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,List.of("Core Java", "J2EE", "Spring Boot", "Hibernate"))
    ,new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React",		3, List.of("HTML", "CSS", "JavaScript", "React"))
    ,new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,List.of("Python", "Machine Learning", "Data Analysis"))
    ,new JobPost(4, "Network Engineer","Design and implement computer networks for efficient data communication", 5,List.of("Networking", "Cisco", "Routing", "Switching"))));
    
    @Autowired
    private JobRepo repo;

    public void addJob(JobPost job){
        // repo.addJob(job);
        repo.save(job);
    }

    public List<JobPost> getAllJobs(){
        // return repo.getAllJobs();
        return repo.findAll();
    }

    public JobPost getJob(int id) {
        // int num=10/0;
        // return repo.getJob(id);
        return repo.findById(id).orElse(new JobPost());
    }

    public void updateJob(JobPost job) {
        repo.save(job);
    }

    public void deleteJob(int jobId) {
        repo.deleteById(jobId);
    }

    public void load() {
        repo.saveAll(jobs);
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword,keyword);
    }
}
