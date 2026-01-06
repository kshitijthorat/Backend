package com.SpringExample.Spring_demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    private String fname;
    private String lname;
    private String phone;
    private String email;
    private String password;

    private String role;
    private String city;
    private String pincode;

    private String skill;
    private String groupName;
    private String ngoName;
    private String experience;
}
