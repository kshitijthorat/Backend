package com.SpringExample.Spring_demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;            // ID of logged in user
    private String userRole;        // worker/leader/ngo/user
    private String postedBy;        // full name
    private LocalDateTime postedAt;

    private String type;
    private String title;
    private String skill;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String city;
    private String pincode;
    private String contact;

    private Integer experience;
    private String availability;
    private Integer wage;

    private Integer groupCount;
    private String workerName;

    private Integer budget;

    @PrePersist
    public void onCreate() {
        this.postedAt = LocalDateTime.now();
    }
}
