package com.project.jobportal.controller;

	import com.project.jobportal.entity.*;
	import com.project.jobportal.service.JobPortalService;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;
	import java.util.List;

	@RestController
	@RequestMapping("/api")
	@CrossOrigin(origins = "*")
	public class JobPortalController {

	    @Autowired
	    private JobPortalService portalService;

	    @PostMapping("/jobs")
	    public ResponseEntity<Job> createJobListing(@RequestBody Job job) {
	        return ResponseEntity.ok(portalService.postJob(job));
	    }

	    @GetMapping({ "/jobs","/jobs/search"})
	    public ResponseEntity<List<Job>> handleJobSearch(
	            @RequestParam(required = false) String title,
	            @RequestParam(required = false) String location,
	            @RequestParam(required = false) Double minSalary,
	            @RequestParam(required = false) Integer maxExp) {
	        return ResponseEntity.ok(portalService.searchJobs(title, location, minSalary, maxExp));
	    }

	    @PostMapping("/applications/apply")
	    public ResponseEntity<Application> submitApplication(
	            @RequestParam Long jobId, 
	            @RequestParam Long seekerId) {
	        return ResponseEntity.ok(portalService.applyToJob(jobId, seekerId));
	    }

	    @GetMapping("/applications/job/{jobId}")
	    public ResponseEntity<List<Application>> viewApplicants(@PathVariable Long jobId) {
	        return ResponseEntity.ok(portalService.getApplicantsForJob(jobId));
	    }

	    @PutMapping("/applications/{id}/status")
	    public ResponseEntity<Application> changeStatus(
	            @PathVariable Long id, 
	            @RequestParam ApplicationStatus status) {
	        return ResponseEntity.ok(portalService.updateApplicationStatus(id, status));
	    }
	}

