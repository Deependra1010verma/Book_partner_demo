package com.example.bookpartner.controller;

import com.example.bookpartner.model.RoySched;
import com.example.bookpartner.model.Title;
import com.example.bookpartner.repository.RoySchedRepository;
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
@RequestMapping("/royscheds")
public class RoySchedController {

    private final RoySchedRepository roySchedRepository;
    private final TitleRepository titleRepository;

    @Autowired
    public RoySchedController(RoySchedRepository roySchedRepository, TitleRepository titleRepository) {
        this.roySchedRepository = roySchedRepository;
        this.titleRepository = titleRepository;
    }

    @GetMapping
    public String listRoyScheds(Model model) {
        List<RoySched> royscheds = roySchedRepository.findAll();
        model.addAttribute("royscheds", royscheds);
        return "royscheds/list";
    }

    @GetMapping("/new")
    public String showCreateForm(RoySched roySched, Model model) {
        model.addAttribute("titles", titleRepository.findAll());
        return "royscheds/form";
    }

    @PostMapping
    public String createRoySched(@Valid RoySched roySched, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("titles", titleRepository.findAll());
            return "royscheds/form";
        }
        roySchedRepository.save(roySched);
        return "redirect:/royscheds";
    }

    @GetMapping("/{id}")
    public String viewRoySched(@PathVariable("id") Long id, Model model) {
        Optional<RoySched> roySched = roySchedRepository.findById(id);
        if (roySched.isEmpty()) {
            return "redirect:/royscheds";
        }
        model.addAttribute("roysched", roySched.get());
        return "royscheds/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Optional<RoySched> roySched = roySchedRepository.findById(id);
        if (roySched.isEmpty()) {
            return "redirect:/royscheds";
        }
        model.addAttribute("roysched", roySched.get());
        model.addAttribute("titles", titleRepository.findAll());
        return "royscheds/form";
    }

    @PostMapping("/{id}")
    public String updateRoySched(@PathVariable("id") Long id, @Valid RoySched roySched, BindingResult result, Model model) {
        if (result.hasErrors()) {
            roySched.setId(id);
            model.addAttribute("titles", titleRepository.findAll());
            return "royscheds/form";
        }
        roySchedRepository.save(roySched);
        return "redirect:/royscheds";
    }

    @GetMapping("/{id}/delete")
    public String deleteRoySched(@PathVariable("id") Long id) {
        roySchedRepository.deleteById(id);
        return "redirect:/royscheds";
    }
}
