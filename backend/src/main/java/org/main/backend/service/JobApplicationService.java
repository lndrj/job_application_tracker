package org.main.backend.service;

import org.main.backend.entity.JobApplication;
import org.main.backend.repository.JobApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class JobApplicationService {

    private final JobApplicationRepository _repository;

    public JobApplicationService(JobApplicationRepository repository){
        this._repository = repository;
    }

    public List<JobApplication> getAll(){
        return _repository.findAll();
    }

    public JobApplication create(JobApplication jobApplication){
        return _repository.save(jobApplication);
    }

    public JobApplication getById(Long id){
        return _repository.findById(id.toString()).orElseThrow(() -> new RuntimeException("Job not found"));
    }
}
