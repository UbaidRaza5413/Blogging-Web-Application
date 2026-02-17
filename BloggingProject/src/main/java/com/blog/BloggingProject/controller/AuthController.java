package com.blog.BloggingProject.controller;

import com.blog.BloggingProject.model.User;
import com.blog.BloggingProject.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    // Show signup page
    @GetMapping("/signup")
    public String showSignupForm(HttpSession session, Model model){

        if (session.getAttribute("loggedUser") != null)
        {
            return "redirect:/index";
        }
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String processSignUp(@ModelAttribute("user") User user, RedirectAttributes redirectAttributes) {
        boolean status = authService.signUp(user);
        if (status) {
            redirectAttributes.addFlashAttribute("successMessage", "Signup successful! Please log in.");
            return "redirect:/login"; // go to login, not index
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Signup failed, please try again.");
            return "redirect:/signup";
        }
    }

    @GetMapping("/login")
    public String showLoginForm(HttpSession session, Model model){
        if (session.getAttribute("loggedUser") != null) {
            return "redirect:/index";
        }
        model.addAttribute("user", new User());
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(@ModelAttribute("user") User user, HttpSession session,RedirectAttributes redirectAttributes){

        User validUser = authService.loginUser(user.getEmail(),user.getPassword());

        if(validUser !=null)
        {
          session.setAttribute("loggedUser", validUser);
            return "redirect:/index";
        }
        else
        {
            redirectAttributes.addFlashAttribute("errorMessage", "Email and password did not match");
            return "redirect:/login";
        }
    }



}
