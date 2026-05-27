package org.example.expensetracker.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.expensetracker.dto.TransactionForm;
import org.example.expensetracker.entity.Transaction;
import org.example.expensetracker.service.AccountService;
import org.example.expensetracker.service.CategoryService;
import org.example.expensetracker.service.TransactionService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/transactions")       // FIXED - removed templates/
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final AccountService accountService;
    private final CategoryService categoryService;

    private void populateFormModel(Model model) {
        model.addAttribute("accounts", accountService.findAll());       // FIXED
        model.addAttribute("categories", categoryService.findAll());    // FIXED
    }

    @GetMapping
    public String list(@RequestParam(required = false)
                       @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
                       @RequestParam(required = false)
                       @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end,
                       @RequestParam(required = false) Long categoryId,
                       Model model) {
        model.addAttribute("transactions",                              // FIXED
                transactionService.findFiltered(start, end, categoryId));
        model.addAttribute("categories", categoryService.findAll());    // FIXED
        model.addAttribute("start", start);
        model.addAttribute("end", end);
        model.addAttribute("selectedCategory", categoryId);
        return "transactions/list";                                     // FIXED
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("transactionForm", new TransactionForm());
        model.addAttribute("mode", "create");
        model.addAttribute("pageTitle", "New Transaction");
        populateFormModel(model);
        return "transactions/form";                                     // FIXED
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("transactionForm") TransactionForm form,
                         BindingResult result,
                         Model model,
                         RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("mode", "create");
            model.addAttribute("pageTitle", "New Transaction");
            populateFormModel(model);
            return "transactions/form";                                 // FIXED
        }
        transactionService.create(form);
        flash.addFlashAttribute("success", "Transaction created successfully.");
        return "redirect:/transactions";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Transaction transaction = transactionService.findById(id);
        TransactionForm form = new TransactionForm(
                transaction.getId(),
                transaction.getAmount(),
                transaction.getOccurredOn(),
                transaction.getNote(),
                transaction.getAccount().getId(),
                transaction.getCategory().getId()
        );
        model.addAttribute("transactionForm", form);
        model.addAttribute("mode", "edit");
        model.addAttribute("pageTitle", "Edit Transaction");
        populateFormModel(model);
        return "transactions/form";                                     // FIXED
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("transactionForm") TransactionForm form,
                         BindingResult result,
                         Model model,
                         RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("mode", "edit");
            model.addAttribute("pageTitle", "Edit Transaction");
            populateFormModel(model);
            return "transactions/form";                                 // FIXED
        }
        transactionService.update(id, form);
        flash.addFlashAttribute("success", "Transaction updated successfully.");
        return "redirect:/transactions";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes flash) {
        transactionService.delete(id);
        flash.addFlashAttribute("success", "Transaction deleted.");
        return "redirect:/transactions";
    }
}