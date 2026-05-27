package org.example.expensetracker.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.expensetracker.dto.AccountForm;
import org.example.expensetracker.entity.Account;
import org.example.expensetracker.service.AccountService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/accounts")       // FIXED - added leading slash
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("accounts", accountService.findAll());
        return "accounts/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("accountForm", new AccountForm());
        model.addAttribute("mode", "create");
        model.addAttribute("pageTitle", "New Account");
        return "accounts/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("accountForm") AccountForm form,
                         BindingResult result,
                         Model model,
                         RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("mode", "create");
            model.addAttribute("pageTitle", "New Account");
            return "accounts/form";
        }
        accountService.create(form);
        flash.addFlashAttribute("success", "Account created successfully.");
        return "redirect:/accounts";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Account account = accountService.findById(id);
        AccountForm form = new AccountForm(
                account.getId(),
                account.getName(),
                account.getType(),
                account.getOpeningBalance()
        );
        model.addAttribute("accountForm", form);
        model.addAttribute("mode", "edit");
        model.addAttribute("pageTitle", "Edit Account");
        return "accounts/form";        // FIXED - removed templates/
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("accountForm") AccountForm form,
                         BindingResult result,
                         Model model,
                         RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("mode", "edit");
            model.addAttribute("pageTitle", "Edit Account");
            return "accounts/form";    // FIXED - removed templates/
        }
        accountService.update(id, form);
        flash.addFlashAttribute("success", "Account updated successfully.");
        return "redirect:/accounts";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes flash) {
        accountService.delete(id);
        flash.addFlashAttribute("success", "Account deleted.");
        return "redirect:/accounts";
    }
}