package com.SpringExample.Spring_demo.controller;
import com.SpringExample.Spring_demo.entity.Application;
import com.SpringExample.Spring_demo.service.ApplicationService ;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {

    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    // CREATE POST
    @PostMapping
    public Application create(@RequestBody Application app) {
        return service.create(app);
    }

    // GET ALL POSTS
    @GetMapping
    public List<Application> getAll() {
        return service.getAll();
    }

    // GET SINGLE POST
    @GetMapping("/{id}")
    public Application getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // GET POSTS BY USER
    @GetMapping("/user/{userId}")
    public List<Application> getByUserId(@PathVariable Long userId) {
        return service.getByUserId(userId);
    }

    // DELETE POST
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted Successfully";
    }
}
