package com.fashionshop.controller;

import com.fashionshop.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping({"/","/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("totalProducts", dashboardService.totalProducts());
        model.addAttribute("totalOrders", 0);  // TODO: add OrderRepository later
        model.addAttribute("totalSales", "0.00"); // TODO: compute from paid orders
        return "pages/dashboard";
    }
}
