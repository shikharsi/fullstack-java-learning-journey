package com.shikhar.JobApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shikhar.JobApp.model.JobPost;
import com.shikhar.JobApp.repo.JobRepo;

@Service
public class JobService {
    
    @Autowired
    private JobRepo repo;

    public void addJob(JobPost job){
        repo.addJob(job);
    }

    public List<JobPost> getAllJobs(){
        return repo.getAllJobs();
    }
}
