package com.SpringExample.Spring_demo.controller;

import com.SpringExample.Spring_demo.entity.Post;
import com.SpringExample.Spring_demo.service.PostServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/post")
@CrossOrigin(origins = "*")
public class PostController {

    @Autowired
    private PostServices postService;

    @GetMapping
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }

    @GetMapping("/{id}")
    public Post getPostById(@PathVariable Long id) {
        return postService.getPostById(id);
    }
    @GetMapping("/worker")
    public ResponseEntity<?> getWorkerRelevantPosts() {
        return ResponseEntity.ok(postService.getPostsForWorkers());
    }
}