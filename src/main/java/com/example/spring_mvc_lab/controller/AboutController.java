package com.example.spring_mvc_lab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("textHello", "Hello Frida from about page");
        model.addAttribute("tempatTanggalLahir", "Karimun, 27 Oktober 2006");
        model.addAttribute("alamat", "Bandung");
        model.addAttribute("email", "2481005@unai.edu");
        model.addAttribute("noTelepon", "082268347767");
        model.addAttribute("pendidikan", "S1 Teknik Informatika");
        model.addAttribute("hobi", "Menggambar, Nonton, Bernyani, Badminton");
        return "about";
    }
}
