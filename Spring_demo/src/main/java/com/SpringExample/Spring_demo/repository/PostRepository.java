package com.SpringExample.Spring_demo.repository;

import com.SpringExample.Spring_demo.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByRoleIn(List<String> roles);
}