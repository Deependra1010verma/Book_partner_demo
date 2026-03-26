package com.example.bookpartner.controller;

import com.example.bookpartner.model.Sale;
import com.example.bookpartner.model.Store;
import com.example.bookpartner.model.Title;
import com.example.bookpartner.repository.SaleRepository;
import com.example.bookpartner.repository.StoreRepository;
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
@RequestMapping("/sales")
public class SaleController {

    private final SaleRepository saleRepository;
    private final StoreRepository storeRepository;
    private final TitleRepository titleRepository;

    @Autowired
    public SaleController(SaleRepository saleRepository, StoreRepository storeRepository, TitleRepository titleRepository) {
        this.saleRepository = saleRepository;
        this.storeRepository = storeRepository;
        this.titleRepository = titleRepository;
    }

    @GetMapping
    public String listSales(Model model) {
        List<Sale> sales = saleRepository.findAll();
        model.addAttribute("sales", sales);
        return "sales/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Sale sale, Model model) {
        model.addAttribute("stores", storeRepository.findAll());
        model.addAttribute("titles", titleRepository.findAll());
        return "sales/form";
    }

    @PostMapping
    public String createSale(@Valid Sale sale, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("stores", storeRepository.findAll());
            model.addAttribute("titles", titleRepository.findAll());
            return "sales/form";
        }
        saleRepository.save(sale);
        return "redirect:/sales";
    }

    @GetMapping("/{id}")
    public String viewSale(@PathVariable("id") Long id, Model model) {
        Optional<Sale> sale = saleRepository.findById(id);
        if (sale.isEmpty()) {
            return "redirect:/sales";
        }
        model.addAttribute("sale", sale.get());
        return "sales/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Optional<Sale> sale = saleRepository.findById(id);
        if (sale.isEmpty()) {
            return "redirect:/sales";
        }
        model.addAttribute("sale", sale.get());
        model.addAttribute("stores", storeRepository.findAll());
        model.addAttribute("titles", titleRepository.findAll());
        return "sales/form";
    }

    @PostMapping("/{id}")
    public String updateSale(@PathVariable("id") Long id, @Valid Sale sale, BindingResult result, Model model) {
        if (result.hasErrors()) {
            sale.setId(id);
            model.addAttribute("stores", storeRepository.findAll());
            model.addAttribute("titles", titleRepository.findAll());
            return "sales/form";
        }
        saleRepository.save(sale);
        return "redirect:/sales";
    }

    @GetMapping("/{id}/delete")
    public String deleteSale(@PathVariable("id") Long id) {
        saleRepository.deleteById(id);
        return "redirect:/sales";
    }
}
