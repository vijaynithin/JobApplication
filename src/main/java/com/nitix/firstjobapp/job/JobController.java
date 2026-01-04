package com.nitix.firstjobapp.job;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {
    private JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    //@GetMapping("/jobs")
    @GetMapping
    public ResponseEntity<List<Job>> findAll(){
        return ResponseEntity.ok(jobService.findAll());
    }
    //@PostMapping("/jobs")
    @PostMapping
    public ResponseEntity<String> createJob(@RequestBody Job job){
        jobService.createJob(job);
        return new ResponseEntity<>("Job Added Successfully", HttpStatus.CREATED);
    }

    //@GetMapping("/jobs/{id}")
    @GetMapping
    public ResponseEntity<Job> getJobById(@PathVariable Long id){

        Job job = jobService.getJobById(id);
        if(job != null)
            return new ResponseEntity<>(job, HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //@DeleteMapping("/jobs/{id}")
    @DeleteMapping
    public ResponseEntity<String> deleteJob(@PathVariable Long id){
        boolean deleted = jobService.deleteJobById(id);
        if(deleted)
            return new ResponseEntity<>("Job Deleted Successfully", HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    //@PutMapping("/jobs/{id}")
    //@RequestMapping(value = "/jobs/{id}", method = RequestMethod.PUT)
    @PutMapping
    public ResponseEntity<String> updateJob(@PathVariable Long id,@RequestBody Job updatedJob){
        boolean updated = jobService.updateJob(id,updatedJob);
        if(updated)
            return new ResponseEntity<>("Job Updated Successfully", HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}

/*
GET/jobs: Get all jobs
GET/jobs/{id}:get specific by id
POST/jobs:create a new job (req body to contain job details)
DELETE/jobs/{id}:Delete a specific job by id
PUT/jobs/{id}: update a specific job by id (req body to contain updated job details)

Example API URLs
GET{base_url}/jobs
GET{base_url}/jobs/1
POST{base_url}/jobs
DELETE{base_url}/jobs/1
PUT{base_url}/jobs/1
*/
