package com.SpringExample.Spring_demo.repository;

import com.SpringExample.Spring_demo.entity.student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<student, Long> {
}
