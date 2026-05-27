package org.example.expensetracker.controller;


import lombok.RequiredArgsConstructor;
import org.example.expensetracker.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/dashboard")
    public String dashboard(Model model){
        model.addAttribute("data", dashboardService.currentMonth());
        return "dashboard";
    }
}