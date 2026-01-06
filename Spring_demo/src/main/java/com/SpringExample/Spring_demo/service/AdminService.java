package com.SpringExample.Spring_demo.service;

import com.SpringExample.Spring_demo.entity.Admin;

public interface AdminService {
    Admin login(String email, String password);
}
