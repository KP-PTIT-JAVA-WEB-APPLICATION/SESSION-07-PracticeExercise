package com.ptit.practiceexercise.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.service.annotation.GetExchange;

@Controller
public class HomeController {
    @GetExchange("/")
    public String home() {
        return "redirect:/merchant/voucher/add";
    }
}
