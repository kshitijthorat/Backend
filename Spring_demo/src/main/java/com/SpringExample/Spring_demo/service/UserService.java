package com.SpringExample.Spring_demo.service;

import com.SpringExample.Spring_demo.dto.RegisterRequest;
import com.SpringExample.Spring_demo.entity.User;
import com.SpringExample.Spring_demo.repository.PostRepository;
import com.SpringExample.Spring_demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;
    private PostRepository postRepository;

    // REGISTER
    public User registerUser(RegisterRequest req) {

        User user = new User();
        user.setFname(req.getFname());
        user.setLname(req.getLname());
        user.setEmail(req.getEmail());
        user.setPhone(req.getPhone());
        user.setPassword(req.getPassword());
        user.setRole(req.getRole());
        user.setCity(req.getCity());
        user.setPincode(req.getPincode());
        user.setSkill(req.getSkill());
        user.setGroupName(req.getGroupName());
        user.setNgoName(req.getNgoName());
        user.setExperience(req.getExperience());

        return userRepo.save(user);
    }

    // LOGIN
    public User login(String email, String password) {
        User user = userRepo.findByEmail(email);

        if (user == null) return null;
        if (!user.getPassword().equals(password)) return null;

        return user;
    }


}
