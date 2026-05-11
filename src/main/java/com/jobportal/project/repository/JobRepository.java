package com.jobportal.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobportal.project.model.Job;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long>
{
    List<Job> findByTitle(String title);

}