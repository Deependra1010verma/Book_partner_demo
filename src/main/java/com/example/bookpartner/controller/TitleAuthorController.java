package com.example.bookpartner.controller;

import com.example.bookpartner.model.TitleAuthor;
import com.example.bookpartner.model.TitleAuthorId;
import com.example.bookpartner.repository.AuthorRepository;
import com.example.bookpartner.repository.TitleAuthorRepository;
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
@RequestMapping("/titleauthors")
public class TitleAuthorController {

    private final TitleAuthorRepository titleAuthorRepository;
    private final TitleRepository titleRepository;
    private final AuthorRepository authorRepository;

    @Autowired
    public TitleAuthorController(TitleAuthorRepository titleAuthorRepository, TitleRepository titleRepository, AuthorRepository authorRepository) {
        this.titleAuthorRepository = titleAuthorRepository;
        this.titleRepository = titleRepository;
        this.authorRepository = authorRepository;
    }

    @GetMapping
    public String listTitleAuthors(Model model) {
        List<TitleAuthor> titleAuthors = titleAuthorRepository.findAll();
        model.addAttribute("titleAuthors", titleAuthors);
        return "titleauthors/list";
    }

    @GetMapping("/new")
    public String showCreateForm(TitleAuthor titleAuthor, Model model) {
        if (titleAuthor.getId() == null) {
            titleAuthor.setId(new TitleAuthorId());
        }
        model.addAttribute("titles", titleRepository.findAll());
        model.addAttribute("authors", authorRepository.findAll());
        return "titleauthors/form";
    }

    @PostMapping
    public String createTitleAuthor(@Valid TitleAuthor titleAuthor, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("titles", titleRepository.findAll());
            model.addAttribute("authors", authorRepository.findAll());
            return "titleauthors/form";
        }
        titleAuthorRepository.save(titleAuthor);
        return "redirect:/titleauthors";
    }

    @GetMapping("/{titleId}/{auId}")
    public String viewTitleAuthor(@PathVariable("titleId") String titleId, @PathVariable("auId") String auId, Model model) {
        TitleAuthorId id = new TitleAuthorId(auId, titleId);
        Optional<TitleAuthor> titleAuthor = titleAuthorRepository.findById(id);
        if (titleAuthor.isEmpty()) {
            return "redirect:/titleauthors";
        }
        model.addAttribute("titleAuthor", titleAuthor.get());
        return "titleauthors/detail";
    }

    @GetMapping("/{titleId}/{auId}/edit")
    public String showEditForm(@PathVariable("titleId") String titleId, @PathVariable("auId") String auId, Model model) {
        TitleAuthorId id = new TitleAuthorId(auId, titleId);
        Optional<TitleAuthor> titleAuthor = titleAuthorRepository.findById(id);
        if (titleAuthor.isEmpty()) {
            return "redirect:/titleauthors";
        }
        model.addAttribute("titleAuthor", titleAuthor.get());
        model.addAttribute("titles", titleRepository.findAll());
        model.addAttribute("authors", authorRepository.findAll());
        return "titleauthors/form";
    }

    @PostMapping("/{titleId}/{auId}")
    public String updateTitleAuthor(@PathVariable("titleId") String titleId, @PathVariable("auId") String auId, @Valid TitleAuthor titleAuthor, BindingResult result, Model model) {
        if (result.hasErrors()) {
            titleAuthor.setId(new TitleAuthorId(auId, titleId));
            model.addAttribute("titles", titleRepository.findAll());
            model.addAttribute("authors", authorRepository.findAll());
            return "titleauthors/form";
        }
        titleAuthorRepository.save(titleAuthor);
        return "redirect:/titleauthors";
    }

    @GetMapping("/{titleId}/{auId}/delete")
    public String deleteTitleAuthor(@PathVariable("titleId") String titleId, @PathVariable("auId") String auId) {
        TitleAuthorId id = new TitleAuthorId(auId, titleId);
        titleAuthorRepository.deleteById(id);
        return "redirect:/titleauthors";
    }
}
