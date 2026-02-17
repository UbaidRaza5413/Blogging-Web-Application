package com.blog.BloggingProject.repository;

import com.blog.BloggingProject.model.Post_Entity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepo extends JpaRepository<Post_Entity,Integer> {
}
