package com.example.bookpartner.controller;

import com.example.bookpartner.model.Publisher;
import com.example.bookpartner.repository.PublisherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/publishers")
public class PublisherController {

    private final PublisherRepository publisherRepository;

    @Autowired
    public PublisherController(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    @GetMapping
    public String listPublishers(Model model) {
        List<Publisher> publishers = publisherRepository.findAll();
        model.addAttribute("publishers", publishers);
        return "publishers/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Publisher publisher) {
        return "publishers/form";
    }

    @PostMapping
    public String createPublisher(@Valid Publisher publisher, BindingResult result) {
        if (result.hasErrors()) {
            return "publishers/form";
        }
        publisherRepository.save(publisher);
        return "redirect:/publishers";
    }

    @GetMapping("/{id}")
    public String viewPublisher(@PathVariable("id") String id, Model model) {
        Optional<Publisher> publisher = publisherRepository.findById(id);
        if (publisher.isEmpty()) {
            return "redirect:/publishers";
        }
        model.addAttribute("publisher", publisher.get());
        return "publishers/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Optional<Publisher> publisher = publisherRepository.findById(id);
        if (publisher.isEmpty()) {
            return "redirect:/publishers";
        }
        model.addAttribute("publisher", publisher.get());
        return "publishers/form";
    }

    @PostMapping("/{id}")
    public String updatePublisher(@PathVariable("id") String id, @Valid Publisher publisher, BindingResult result) {
        if (result.hasErrors()) {
            publisher.setPubId(id);
            return "publishers/form";
        }
        publisherRepository.save(publisher);
        return "redirect:/publishers";
    }

    @GetMapping("/{id}/delete")
    public String deletePublisher(@PathVariable("id") String id) {
        publisherRepository.deleteById(id);
        return "redirect:/publishers";
    }
}
