package com.example.bookpartner.controller;

import com.example.bookpartner.model.Title;
import com.example.bookpartner.repository.TitleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/titles")
public class TitleController {

    private final TitleRepository titleRepository;

    @Autowired
    public TitleController(TitleRepository titleRepository) {
        this.titleRepository = titleRepository;
    }

    @GetMapping
    public String listTitles(Model model) {
        List<Title> titles = titleRepository.findAll();
        model.addAttribute("titles", titles);
        return "titles/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Title title) {
        return "titles/form";
    }

    @PostMapping
    public String createTitle(@Valid Title title, BindingResult result) {
        if (result.hasErrors()) {
            return "titles/form";
        }
        titleRepository.save(title);
        return "redirect:/titles";
    }

    @GetMapping("/{id}")
    public String viewTitle(@PathVariable("id") String id, Model model) {
        Optional<Title> title = titleRepository.findById(id);
        if (title.isEmpty()) {
            return "redirect:/titles";
        }
        model.addAttribute("title", title.get());
        return "titles/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Optional<Title> title = titleRepository.findById(id);
        if (title.isEmpty()) {
            return "redirect:/titles";
        }
        model.addAttribute("title", title.get());
        return "titles/form";
    }

    @PostMapping("/{id}")
    public String updateTitle(@PathVariable("id") String id, @Valid Title title, BindingResult result) {
        if (result.hasErrors()) {
            title.setTitleId(id);
            return "titles/form";
        }
        titleRepository.save(title);
        return "redirect:/titles";
    }

    @GetMapping("/{id}/delete")
    public String deleteTitle(@PathVariable("id") String id) {
        titleRepository.deleteById(id);
        return "redirect:/titles";
    }
}
