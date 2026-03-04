package org.main.backend.controller;

import org.main.backend.entity.JobApplication;
import org.main.backend.service.JobApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/jobs")
@CrossOrigin(origins = "http://localhost:5173")
public class JobApplicationController {
    private final JobApplicationService _service;

    public JobApplicationController(JobApplicationService service) {
        this._service = service;
    }

    // GET /api/jobs
    @GetMapping
    public List<JobApplication> getAllJobs() {
        return _service.getAll();
    }

    // POST /api/jobs
    @PostMapping
    public JobApplication createJob(@RequestBody JobApplication jobApplication) {
        return _service.create(jobApplication);
    }

    // GET /api/jobs/{id}
    @GetMapping("/{id}")
    public JobApplication getJob(@PathVariable Long id) {
        return _service.getById(id);
    }

}
