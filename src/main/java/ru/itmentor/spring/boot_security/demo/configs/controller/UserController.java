package ru.itmentor.spring.boot_security.demo.configs.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.itmentor.spring.boot_security.demo.configs.service.UserService;

import java.security.Principal;


@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String myAccount(Principal principal, Model model){
        model.addAttribute("user", userService.findByUsername(principal.getName()));
        return "my";
    }


}
