package com.jobportal.project.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.jobportal.project.model.Job;

@Service
public class JobService {

    @Autowired
    private com.jobportal.project.repository.JobRepository jobRepo;

    public Job postJob(Job job) {
        return jobRepo.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }
}
