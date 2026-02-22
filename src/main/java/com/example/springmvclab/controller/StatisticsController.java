package com.example.springmvclab.controller;

import com.example.springmvclab.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatisticsController {

    // Kita panggil ProductService biar bisa dapet data produk
    private final ProductService productService;

    // Constructor buat masukin ProductService (Dependency Injection)
    public StatisticsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/statistics")
    public String showStats(Model model) {
        // Kita siapin data-datanya buat dikirim ke halaman HTML (View)
        model.addAttribute("title", "Statistik Produk");
        model.addAttribute("totalProducts", productService.findAll().size());
        model.addAttribute("categoryStats", productService.getTotalPerCategory());
        model.addAttribute("mostExpensive", productService.getMostExpensive());
        model.addAttribute("cheapest", productService.getCheapest());
        model.addAttribute("avgPrice", productService.getAveragePrice());
        model.addAttribute("lowStockCount", productService.getLowStockCount());

        // Ini bakal nyari file bernama 'statistics.html' di folder templates
        return "statistics";
    }
}