package com.SpringExample.Spring_demo.service.impl;
import com.SpringExample.Spring_demo.entity.Application;
import com.SpringExample.Spring_demo.repository.ApplicationRepository;
import com.SpringExample.Spring_demo.service.ApplicationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository repo;

    public ApplicationServiceImpl(ApplicationRepository repo) {
        this.repo = repo;
    }

    @Override
    public Application create(Application app) {
        return repo.save(app);
    }

    @Override
    public List<Application> getAll() {
        return repo.findAll();
    }

    @Override
    public Application getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public List<Application> getByUserId(Long userId) {
        return repo.findByUserId(userId);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}