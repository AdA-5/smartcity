package com.smartcity.controller;

import com.smartcity.model.User;
import com.smartcity.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerSubmit(@RequestParam String username,
                                 @RequestParam String email,
                                 @RequestParam String password,
                                 @RequestParam String confirmPassword,
                                 RedirectAttributes redirectAttrs) {

        // Validation
        if (!password.equals(confirmPassword)) {
            redirectAttrs.addFlashAttribute("error", "Passwords do not match.");
            return "redirect:/register";
        }
        if (password.length() < 6) {
            redirectAttrs.addFlashAttribute("error", "Password must be at least 6 characters.");
            return "redirect:/register";
        }
        if (userRepository.existsByUsername(username)) {
            redirectAttrs.addFlashAttribute("error", "Username already taken.");
            return "redirect:/register";
        }
        if (userRepository.existsByEmail(email)) {
            redirectAttrs.addFlashAttribute("error", "Email already registered.");
            return "redirect:/register";
        }

        // Save as regular user (role = user)
        User newUser = new User(username, email, passwordEncoder.encode(password), User.Role.user);
        userRepository.save(newUser);

        redirectAttrs.addFlashAttribute("success", "Account created! You can now log in.");
        return "redirect:/login";
    }
}
