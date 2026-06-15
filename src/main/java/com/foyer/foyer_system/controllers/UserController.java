package com.foyer.foyer_system.controllers;

import com.foyer.foyer_system.entities.Role;
import com.foyer.foyer_system.entities.User;
import com.foyer.foyer_system.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping
    public String users(Model model) {

        model.addAttribute("users",
                userService.getAllUsers());

        model.addAttribute("user",
                new User());

        model.addAttribute("roles",
                Role.values());

        return "users";
    }

    @PostMapping("/save")
    public String saveUser(
            @ModelAttribute User user) {

        userService.save(user);

        return "redirect:/users";
    }
}