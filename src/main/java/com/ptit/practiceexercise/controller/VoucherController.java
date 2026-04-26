package com.ptit.practiceexercise.controller;

import com.ptit.practiceexercise.model.Voucher;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/merchant/voucher/")
public class VoucherController {
    @ModelAttribute("voucher")
    public Voucher setUpVoucher() {
        return new Voucher();
    }

    @GetMapping("add")
    public String showVoucherForm() {
        return "voucher/voucher-add";
    }

    @PostMapping("save")
    public String addNewVoucher(@ModelAttribute("voucher") Voucher voucher, Model model) {
        System.out.println(voucher.toString());
        model.addAttribute("voucher", voucher);
        return "voucher/success";
    }
}
