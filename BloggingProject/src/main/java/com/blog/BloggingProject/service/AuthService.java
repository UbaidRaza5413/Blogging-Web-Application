package com.blog.BloggingProject.service;

import com.blog.BloggingProject.model.User;

public interface AuthService {
    public boolean signUp(User user);
    public User loginUser(String email,String password);
}
