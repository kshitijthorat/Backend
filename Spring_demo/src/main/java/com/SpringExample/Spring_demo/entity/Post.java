package com.SpringExample.Spring_demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type;
    private String role;
    private String city;
    private String pincode;
    private String posted;
    private String avatar;

    @Column(columnDefinition = "TEXT")
    private String description;
}
