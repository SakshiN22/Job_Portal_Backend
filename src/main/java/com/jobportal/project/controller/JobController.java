package com.jobportal.project.controller;

import com.jobportal.project.model.Job;
import com.jobportal.project.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobRepository jobRepo;

    @PostMapping("/post")
    public Job postJob(@RequestBody Job job) {
        return jobRepo.save(job);
    }

    @GetMapping("/all")
    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }
}
