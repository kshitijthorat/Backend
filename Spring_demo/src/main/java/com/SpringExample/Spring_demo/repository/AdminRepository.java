package com.SpringExample.Spring_demo.repository;

import com.SpringExample.Spring_demo.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Admin findByEmail(String email);
}
