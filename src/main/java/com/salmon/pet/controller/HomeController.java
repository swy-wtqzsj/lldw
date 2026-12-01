package com.salmon.pet.controller;

import com.github.pagehelper.PageHelper;
import com.salmon.pet.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private PetService petService;

    @GetMapping("/home")
    public String home(Model model) {
        PageHelper.startPage(1, 3);
        model.addAttribute("featuredPets", petService.getPetList(null, null, null, null, null, null));
        return "home/index";
    }
}
