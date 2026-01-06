package com.SpringExample.Spring_demo.service;

import com.SpringExample.Spring_demo.entity.Post;
import com.SpringExample.Spring_demo.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServices {
    @Autowired
    private PostRepository postRepository;

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public Post getPostById(Long id) {
        return postRepository.findById(id).orElse(null);
    }
    public List<Post> getPostsForWorkers() {
        return postRepository.findByRoleIn(List.of("user", "leader", "ngo"));
    }
}
