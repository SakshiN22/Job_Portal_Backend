package com.jobportal.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.jobportal.project.model.Application;
import com.jobportal.project.repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository appRepo;

    public Application apply(Application app) {
        return appRepo.save(app);
    }
}
