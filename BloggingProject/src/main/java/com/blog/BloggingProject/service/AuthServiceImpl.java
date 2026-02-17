package com.blog.BloggingProject.service;

import com.blog.BloggingProject.model.User;
import com.blog.BloggingProject.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public boolean signUp(User user) {
        if(userRepo.findByEmail(user.getEmail()) != null)
        {
            // User already exists
            return false;
           }
        userRepo.save(user);
            return true;
        }



    @Override
    public User loginUser(String email, String password) {
         User validuser=userRepo.findByEmail(email);
         if(validuser !=null && validuser.getPassword().equals(password))
         {
             return validuser;
         }
        return null;
    }
}
