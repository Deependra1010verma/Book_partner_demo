package com.example.bookpartner.controller;

import com.example.bookpartner.model.Store;
import com.example.bookpartner.repository.StoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/stores")
public class StoreController {

    private final StoreRepository storeRepository;

    @Autowired
    public StoreController(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    @GetMapping
    public String listStores(Model model) {
        List<Store> stores = storeRepository.findAll();
        model.addAttribute("stores", stores);
        return "stores/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Store store) {
        return "stores/form";
    }

    @PostMapping
    public String createStore(@Valid Store store, BindingResult result) {
        if (result.hasErrors()) {
            return "stores/form";
        }
        storeRepository.save(store);
        return "redirect:/stores";
    }

    @GetMapping("/{id}")
    public String viewStore(@PathVariable("id") String id, Model model) {
        Optional<Store> store = storeRepository.findById(id);
        if (store.isEmpty()) {
            return "redirect:/stores";
        }
        model.addAttribute("store", store.get());
        return "stores/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Optional<Store> store = storeRepository.findById(id);
        if (store.isEmpty()) {
            return "redirect:/stores";
        }
        model.addAttribute("store", store.get());
        return "stores/form";
    }

    @PostMapping("/{id}")
    public String updateStore(@PathVariable("id") String id, @Valid Store store, BindingResult result) {
        if (result.hasErrors()) {
            store.setStorId(id);
            return "stores/form";
        }
        storeRepository.save(store);
        return "redirect:/stores";
    }

    @GetMapping("/{id}/delete")
    public String deleteStore(@PathVariable("id") String id) {
        storeRepository.deleteById(id);
        return "redirect:/stores";
    }
}
