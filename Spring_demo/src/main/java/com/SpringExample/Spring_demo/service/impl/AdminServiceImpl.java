package com.SpringExample.Spring_demo.service.impl;

import com.SpringExample.Spring_demo.entity.Admin;
import com.SpringExample.Spring_demo.repository.AdminRepository;
import com.SpringExample.Spring_demo.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public Admin login(String email, String password) {

        Admin admin = adminRepository.findByEmail(email);

        if (admin == null) {
            return null; // email not found
        }

        // Plain text password check
        if (admin.getPassword().equals(password)) {
            return admin;
        }

        return null; // wrong password
    }
}
