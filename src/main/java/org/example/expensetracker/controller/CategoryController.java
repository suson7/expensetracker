package org.example.expensetracker.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.expensetracker.dto.CategoryForm;
import org.example.expensetracker.entity.Category;
import org.example.expensetracker.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categories")         // FIXED
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", categoryService.findAll()); // FIXED
        return "categories/list";                                    // FIXED
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("categoryForm", new CategoryForm());
        model.addAttribute("mode", "create");
        model.addAttribute("pageTitle", "New Category");
        return "categories/form";                                    // FIXED
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("categoryForm") CategoryForm form,
                         BindingResult result,
                         Model model,
                         RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("mode", "create");
            model.addAttribute("pageTitle", "New Category");
            return "categories/form";                                // FIXED
        }
        categoryService.create(form);
        flash.addFlashAttribute("success", "Category created successfully.");
        return "redirect:/categories";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Category category = categoryService.findById(id);
        CategoryForm form = new CategoryForm(
                category.getId(),
                category.getName(),
                category.getType()
        );
        model.addAttribute("categoryForm", form);
        model.addAttribute("mode", "edit");
        model.addAttribute("pageTitle", "Edit Category");
        return "categories/form";                                    // FIXED
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("categoryForm") CategoryForm form,
                         BindingResult result,
                         Model model,
                         RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("mode", "edit");
            model.addAttribute("pageTitle", "Edit Category");
            return "categories/form";                                // FIXED
        }
        categoryService.update(id, form);
        flash.addFlashAttribute("success", "Category updated successfully.");
        return "redirect:/categories";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes flash) {
        try {
            categoryService.delete(id);
            flash.addFlashAttribute("success", "Category deleted.");
        } catch (IllegalStateException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/categories";
    }
}