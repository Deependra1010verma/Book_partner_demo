package com.example.bookpartner.controller;

import com.example.bookpartner.model.Job;
import com.example.bookpartner.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/jobs")
public class JobController {

    private final JobRepository jobRepository;

    @Autowired
    public JobController(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @GetMapping
    public String listJobs(Model model) {
        List<Job> jobs = jobRepository.findAll();
        model.addAttribute("jobs", jobs);
        return "jobs/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Job job) {
        return "jobs/form";
    }

    @PostMapping
    public String createJob(@Valid Job job, BindingResult result) {
        if (result.hasErrors()) {
            return "jobs/form";
        }
        jobRepository.save(job);
        return "redirect:/jobs";
    }

    @GetMapping("/{id}")
    public String viewJob(@PathVariable("id") Integer id, Model model) {
        Optional<Job> job = jobRepository.findById(id);
        if (job.isEmpty()) {
            return "redirect:/jobs";
        }
        model.addAttribute("job", job.get());
        return "jobs/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Optional<Job> job = jobRepository.findById(id);
        if (job.isEmpty()) {
            return "redirect:/jobs";
        }
        model.addAttribute("job", job.get());
        return "jobs/form";
    }

    @PostMapping("/{id}")
    public String updateJob(@PathVariable("id") Integer id, @Valid Job job, BindingResult result) {
        if (result.hasErrors()) {
            job.setJobId(id);
            return "jobs/form";
        }
        jobRepository.save(job);
        return "redirect:/jobs";
    }

    @GetMapping("/{id}/delete")
    public String deleteJob(@PathVariable("id") Integer id) {
        jobRepository.deleteById(id);
        return "redirect:/jobs";
    }
}
