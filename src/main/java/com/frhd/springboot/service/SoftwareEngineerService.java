package com.frhd.springboot.service;

import com.frhd.springboot.model.SoftwareEngineer;

import java.util.List;
import java.util.Optional;

public interface SoftwareEngineerService {
    List<SoftwareEngineer> findAll();
    Optional<SoftwareEngineer> findById(Integer id);
    SoftwareEngineer save(SoftwareEngineer engineer);
    void deleteById(Integer id);
}
