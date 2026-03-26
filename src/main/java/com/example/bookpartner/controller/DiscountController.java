package com.example.bookpartner.controller;

import com.example.bookpartner.model.Discount;
import com.example.bookpartner.repository.DiscountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/discounts")
public class DiscountController {

    private final DiscountRepository discountRepository;

    @Autowired
    public DiscountController(DiscountRepository discountRepository) {
        this.discountRepository = discountRepository;
    }

    @GetMapping
    public String listDiscounts(Model model) {
        List<Discount> discounts = discountRepository.findAll();
        model.addAttribute("discounts", discounts);
        return "discounts/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Discount discount) {
        return "discounts/form";
    }

    @PostMapping
    public String createDiscount(@Valid Discount discount, BindingResult result) {
        if (result.hasErrors()) {
            return "discounts/form";
        }
        discountRepository.save(discount);
        return "redirect:/discounts";
    }

    @GetMapping("/{id}")
    public String viewDiscount(@PathVariable("id") String id, Model model) {
        Optional<Discount> discount = discountRepository.findById(id);
        if (discount.isEmpty()) {
            return "redirect:/discounts";
        }
        model.addAttribute("discount", discount.get());
        return "discounts/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Optional<Discount> discount = discountRepository.findById(id);
        if (discount.isEmpty()) {
            return "redirect:/discounts";
        }
        model.addAttribute("discount", discount.get());
        return "discounts/form";
    }

    @PostMapping("/{id}")
    public String updateDiscount(@PathVariable("id") String id, @Valid Discount discount, BindingResult result) {
        if (result.hasErrors()) {
            discount.setDiscountType(id);
            return "discounts/form";
        }
        discountRepository.save(discount);
        return "redirect:/discounts";
    }

    @GetMapping("/{id}/delete")
    public String deleteDiscount(@PathVariable("id") String id) {
        discountRepository.deleteById(id);
        return "redirect:/discounts";
    }
}
