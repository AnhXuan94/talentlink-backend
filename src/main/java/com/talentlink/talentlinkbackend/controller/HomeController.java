package com.talentlink.talentlinkbackend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "TalentLink - Ket noi tai nang");
        return "index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "Gioi thieu - TalentLink");
        return "about";
    }
    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("title", "Đăng nhập - TalentLink");
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("title", "Đăng ký - TalentLink");
        return "register";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("title", "Dashboard - TalentLink");
        return "dashboard";
    }
}