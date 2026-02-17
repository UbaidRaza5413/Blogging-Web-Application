package com.blog.BloggingProject.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
import com.blog.BloggingProject.model.Post_Entity;
import com.blog.BloggingProject.repository.PostRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PostController {

    @Autowired
    PostRepo repo;

    @GetMapping("/")
    public String startPage() {
        return "redirect:/signup";
    }


    @GetMapping("/index")
    public String ViewHomePage(HttpSession session, Model model) {
        if (session.getAttribute("loggedUser") == null) {
            return "redirect:/login"; // if not logged in, send to login
        }
        model.addAttribute("listPosts", repo.findAll());
        return "index";
    }

    @GetMapping("/new")
    public String newPost(Model model){
        model.addAttribute("post",new Post_Entity());
        return "new_post";
    }

    @PostMapping("/save")
    public String savepost(@ModelAttribute Post_Entity post){
        repo.save(post);
        return "redirect:/index";
    }

    @GetMapping("/edit/{id}")
    public String editPost(@PathVariable int id,Model model){
        model.addAttribute("post",repo.findById(id));
        return "edit_post";
    }

    @PostMapping("/update")
    public String updatePost(@ModelAttribute("post") Post_Entity post){
        repo.save(post);
        return "redirect:/index";
    }

    @GetMapping("delete/{id}")
    public String deletePost(@PathVariable int id){
        repo.deleteById(id);
        return "redirect:/index";
    }
}
