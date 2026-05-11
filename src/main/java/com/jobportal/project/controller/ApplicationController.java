package com.jobportal.project.controller;

import com.jobportal.project.model.Application;
import com.jobportal.project.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/jobs")
public class ApplicationController {

    @Autowired
    private ApplicationRepository appRepo;

    @PostMapping("/apply")
    public Application apply(@RequestBody Application app) {
        return appRepo.save(app);
    }
}
