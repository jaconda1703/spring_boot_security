package ru.itmentor.spring.boot_security.demo.configs.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.itmentor.spring.boot_security.demo.configs.model.User;
import ru.itmentor.spring.boot_security.demo.configs.service.UserService;

import java.util.List;

@Controller
@RequestMapping("/admin/users")
public class AdminController {
    private final UserService userService;

    public AdminController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public String listUsers(Model model){
        model.addAttribute("users", userService.findAll());
        return "index";
    }

    @PostMapping("/delete")
    public String delete(User user){
        userService.delete(user.getId());
        return "redirect:/admin/users";
    }

    @GetMapping("/{id}")
    public String findById(@PathVariable Long id, Model model){
        model.addAttribute("user", userService.findById(id));
        return "user";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id,
                         User user,
                         @RequestParam(value="roleIds", required = false) List<Long> roleIds){
        user.setId(id);
        userService.updateWithRoles(user, roleIds);
        return "redirect:/admin/users";
    }

    @PostMapping
    public String saveUser(User user,
                           @RequestParam(value="roleIds", required = false) List<Long> roleIds){
        userService.saveWithRoles(user, roleIds);
        return "redirect:/admin/users";
    }

    @GetMapping("/new")
    public String newUser(Model model){
        model.addAttribute("user", new User());
        model.addAttribute("allRoles", userService.findAllRoles());
        return "user-form";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("user", userService.findById(id));
        model.addAttribute("allRoles", userService.findAllRoles());
        return "edit";
    }

}
