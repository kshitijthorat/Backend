package com.SpringExample.Spring_demo.service;
import com.SpringExample.Spring_demo.entity.Application;

import java.util.List;

public interface ApplicationService {
    Application create(Application app);
    List<Application> getAll();
    Application getById(Long id);
    List<Application> getByUserId(Long userId);
    void delete(Long id);
}