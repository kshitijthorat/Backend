package com.SpringExample.Spring_demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fname;
    private String lname;
    private String phone;

    @Column(unique = true)
    private String email;

    private String password;

    private String role;      // user, worker, leader, ngo
    private String city;
    private String pincode;

    private String skill;     // only for workers
    private String groupName; // only for leaders
    private String ngoName;   // only for NGO
    private String experience;
}
