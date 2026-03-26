package com.example.bookpartner.controller;

import com.example.bookpartner.model.Author;
import com.example.bookpartner.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorRepository authorRepository;

    @Autowired
    public AuthorController(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // List all authors
    @GetMapping
    public String listAuthors(Model model) {
        List<Author> authors = authorRepository.findAll();
        model.addAttribute("authors", authors);
        return "authors/list";
    }

    // Show form to create new author
    @GetMapping("/new")
    public String showCreateForm(Author author) {
        return "authors/form";
    }

    // Process creation
    @PostMapping
    public String createAuthor(@Valid Author author, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "authors/form";
        }
        authorRepository.save(author);
        return "redirect:/authors";
    }

    // Show author details
    @GetMapping("/{id}")
    public String viewAuthor(@PathVariable("id") String id, Model model) {
        Optional<Author> author = authorRepository.findById(id);
        if (author.isEmpty()) {
            return "redirect:/authors";
        }
        model.addAttribute("author", author.get());
        return "authors/detail";
    }

    // Show edit form
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Optional<Author> author = authorRepository.findById(id);
        if (author.isEmpty()) {
            return "redirect:/authors";
        }
        model.addAttribute("author", author.get());
        return "authors/form";
    }

    // Process update
    @PostMapping("/{id}")
    public String updateAuthor(@PathVariable("id") String id, @Valid Author author, BindingResult result, Model model) {
        if (result.hasErrors()) {
            author.setAuId(id);
            return "authors/form";
        }
        authorRepository.save(author);
        return "redirect:/authors";
    }

    // Delete author
    @GetMapping("/{id}/delete")
    public String deleteAuthor(@PathVariable("id") String id) {
        authorRepository.deleteById(id);
        return "redirect:/authors";
    }
}
