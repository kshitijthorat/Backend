package com.SpringExample.Spring_demo.controller;

import com.SpringExample.Spring_demo.entity.Admin;
import com.SpringExample.Spring_demo.service.AdminService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/login")
    public String login(@RequestBody Admin adminRequest) {

        Admin admin = adminService.login(adminRequest.getEmail(), adminRequest.getPassword());

        if (admin == null) {
            return "INVALID";
        }

        return "SUCCESS";
    }
}
